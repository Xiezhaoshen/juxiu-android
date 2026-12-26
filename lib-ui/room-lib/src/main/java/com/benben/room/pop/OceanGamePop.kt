package com.benben.room.pop

import android.content.Context
import android.os.Bundle
import android.os.SystemClock
import android.view.View
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import com.benben.basecommon.bean.MessageEvent
import com.benben.frame.base.app.BaseRequestApi
import com.benben.frame.base.app.BaseRequestApi.URL_GAME_STATUS
import com.benben.frame.base.commonRequest.AgreementUtils
import com.benben.network.ProRequest
import com.benben.network.noHttp.core.ICallback
import com.benben.room.R
import com.benben.room.adapter.GameAddDewNumAdapter
import com.benben.room.adapter.OceanGiftAdapter
import com.benben.room.bean.GameAddDewNumBean
import com.benben.room.bean.GameBuyResultBean
import com.benben.room.bean.GameInfoBean
import com.benben.room.bean.GameResultBean
import com.benben.room.bean.GameStatusBean
import com.benben.room.bean.GameWinListItem
import com.benben.room.bean.Seabed
import com.benben.room.databinding.PopOceanGameBinding
import com.benben.room.utils.IMUtils
import com.benben.room.widget.VerticalTextSwitcher
import com.benben.room.widget.room.RoomDataManager
import com.benben.room.widget.room.RoomGameDataManager
import com.benben.utils.cancelCountDown
import com.benben.utils.startCountDown
import com.benben.widget.effect.RoomCustomMessage.HZYY_GAME_SEABED
import com.blankj.utilcode.util.ActivityUtils
import com.blankj.utilcode.util.GsonUtils
import com.blankj.utilcode.util.ToastUtils
import com.lxj.xpopup.XPopup
import com.lxj.xpopup.core.BottomPopupView
import org.greenrobot.eventbus.EventBus
import org.json.JSONObject

/**
 * 海洋游戏弹窗
 *
 * ## 整轮流程（严格五阶段，本地 50+10 倒计时）
 * 1. **50s 下注**（mm:ss，可下注）
 * 2. **10s 探险中**（转盘空转，不可下注）
 * 3. **探险中 5** → 匀速停靠开奖（时长绑到「探险中 1」）→ 弹结果窗（**不改写倒计时**）
 * 4. **探险倒计时继续**（弹窗后剩余 ~1s 显示「探险中 1」）
 * 5. **到 0** → 拉 status → 下一轮 ①
 *
 * 服务端 countdownTime = 整轮剩余（60→0），**仅进房/切轮时**用来对齐阶段。
 * sync_seabed_rewards（约每分钟 :55）**只在探险段写入 pending**；到「探险中 5」再统一触发停靠，
 * 停靠总时长 = 探险截止前 1s − 此刻，保证弹窗永远落在「探险中 1」。
 * 进下注段清空 pending，禁止上轮结果串到本轮弹窗。
 */
class OceanGamePop(context: Context) : BottomPopupView(context),
    RoomGameDataManager.GameMessageListener {

    companion object {
        private const val BET_SECONDS = 50
        private const val EXPLORE_SECONDS = 10

        /** 尾进房 / 服务端尚未切轮时重试拉 status */
        private const val STATUS_RETRY_MS = 800L
        private const val MAX_STATUS_RETRY = 8

        /** 统一开奖门闩：探险剩余秒数 ≤ 此值时触发（对齐服务端每分钟 :55 → 探险中 5） */
        private const val DRAW_TRIGGER_REMAIN = 5

        /** 结果弹窗对齐：永远在「探险中 1」弹出（探险截止前 1s） */
        private const val POPUP_AT_REMAIN_SEC = 1

        /** 开奖动画最短总时长（含停留）；过晚开滚时用此兜底尽快弹窗 */
        private const val MIN_DRAW_DURATION_MS = 600L
    }

    private enum class Phase { IDLE, BET, EXPLORE }

    private val mBinding: PopOceanGameBinding by lazy {
        PopOceanGameBinding.bind(popupImplView)
    }

    private var canBet = false
    private var timeCanBet = true
    private val mAdapter by lazy { OceanGiftAdapter() }
    private val mCountAdapter by lazy { GameAddDewNumAdapter() }

    private var dewNum = 1

    /** 当前可用海洋露珠；-1=尚未拉取。确认消耗前与本次合计比对，不足则弹兑换 */
    private var currentDewNum = -1
    private var phase = Phase.IDLE
    private var roundToken = 0

    /** 下注世代：仅 enterBet 递增，用于丢弃跨轮的买卖回包回写/回滚 */
    private var betGeneration = 0

    private var pendingResult: GameResultBean? = null
    private var exploreRemainSec = -1

    /**
     * 本轮探险倒计时绝对截止（elapsedRealtime），与 [startCountDown] 的 endAt 对齐。
     * 用于把停靠总时长绑到「探险中 1」弹窗时刻。
     */
    private var exploreEndAtElapsedMs = 0L

    private var hasShownResult = false

    /** 开奖匀速停靠进行中（不改变 phase，探险倒计时继续） */
    private var isDrawing = false

    /** 探险 10s 倒计时是否已走到 0 */
    private var exploreCountdownFinished = false
    private var statusRetryCount = 0
    private var exploreResultPolled = false

    /** 弹窗关闭后阻断倒计时、网络回调与 IM 触发的后续逻辑 */
    private var popupActive = true

    /**
     * 本轮已确认下注（seabedId → 露珠数）。
     * 独立于 Adapter 列表：避免 getUserInfo 晚到 setList 把 userBetDewNum 冲成 0，导致中奖却弹「未中奖」。
     */
    private val confirmedBets = mutableMapOf<String, Int>()

    /** 最近一次 IM 开奖带回的露珠→星币汇率；status 补开奖无此字段时回退使用 */
    private var cachedDewdropToDiamond: Long = 0L

    private val statusRetryRunnable = Runnable {
        if (!isPopupActive()) return@Runnable
        if (phase == Phase.IDLE) requestGameStatus()
    }

    private fun isPopupActive(): Boolean = popupActive

    override fun getImplLayoutId(): Int = R.layout.pop_ocean_game

    override fun onCreate() {
        super.onCreate()
        // listener 必须先于 joinGroup，避免入群前后到的 sync 丢失
        RoomGameDataManager.getInstance().setGameMessageListener(this)
        IMUtils.getInstance().joinGroup(HZYY_GAME_SEABED)
        initAdapter()
        initClick()
        requestGameStatus()
        getWinList()
        getUserInfo()
    }

    // ── 初始化 ──────────────────────────────────────────────

    private fun initClick() {
        mBinding.root.setOnClickListener { dismiss() }
        mBinding.tvSubmit.setOnClickListener {
            if (canBet && timeCanBet) batchBet() else ToastUtils.showLong("暂不能下注")
        }
        mBinding.tvSendGift.setOnClickListener { showExchangePop() }
        mBinding.llRule.setOnClickListener {
            resolveFragmentActivity()?.let {
                AgreementUtils.getConfigByGroup(it, "活动规则", "seabedMessage", "protocol")
            }
        }
        mBinding.tvExplorationRecord.setOnClickListener { showGameRecord(1) }
        mBinding.tvConsumptionRecord.setOnClickListener { showGameRecord(0) }
    }

    private fun showGameRecord(type: Int) {
        val fragmentActivity = resolveFragmentActivity() ?: run {
            ToastUtils.showShort("页面状态异常，请稍后重试")
            return
        }
        GameRecordPop().apply {
            arguments = Bundle().apply { putInt("type", type) }
            setSize(0, 0)
            setShowBottom(true)
            showDialog(fragmentActivity.supportFragmentManager)
        }
    }

    private fun resolveFragmentActivity(): FragmentActivity? {
        (activity as? FragmentActivity)?.let { return it }
        var ctx = context
        while (ctx is android.content.ContextWrapper) {
            if (ctx is FragmentActivity) return ctx
            ctx = ctx.baseContext
        }
        return ActivityUtils.getTopActivity() as? FragmentActivity
    }

    private fun initAdapter() {
        mBinding.tvNotice.setAdapter(
            R.layout.item_notice_banner,
            object : VerticalTextSwitcher.BindViewCallback<GameWinListItem> {
                override fun onBindView(itemView: View, item: GameWinListItem, position: Int) {
                    itemView.findViewById<TextView>(R.id.tv_nickname).text = item.nickname
                    itemView.findViewById<TextView>(R.id.tv_gift).text =
                        "${item.goodsName}x${item.goodsNum}"
                }
            })
        mBinding.recyclerView.adapter = mAdapter
        mAdapter.setOnItemChildClickListener { _, view, i ->
            val item = mAdapter.data[i]
            when (view.id) {
                R.id.view_bg, R.id.iv_add -> {
                    if (!canBet || !timeCanBet) {
                        ToastUtils.showLong("暂不能下注")
                        return@setOnItemChildClickListener
                    }
                    item.newBetBewNum += dewNum
                    mAdapter.notifyItemChanged(i, "add")
                }

                R.id.iv_sub -> {
                    if (!canBet || !timeCanBet) return@setOnItemChildClickListener
                    if (item.newBetBewNum <= 0) return@setOnItemChildClickListener
                    item.newBetBewNum = (item.newBetBewNum - dewNum).coerceAtLeast(0)
                    mAdapter.notifyItemChanged(i, "add")
                }
            }
        }
        mBinding.rvCount.adapter = mCountAdapter
        mCountAdapter.setList(
            listOf(
                GameAddDewNumBean(1, true),
                GameAddDewNumBean(10, false),
                GameAddDewNumBean(100, false)
            )
        )
        mCountAdapter.setOnItemClickListener { _, _, i ->
            dewNum = mCountAdapter.setSelect(i).dewNum
        }
    }

    private fun getUserInfo() {
        ProRequest.get(activity)
            .setUrl(BaseRequestApi.URL_GAME_USER_INFO)
            .build()
            .getAsync(object : ICallback<GameInfoBean>() {
                override fun onSuccess(response: GameInfoBean?) {
                    if (!isPopupActive()) return
                    response?.let {
                        updateDewNum(it.oceanDewNum)
                        applySeabedList(it.seabedList)
                        tryFlushPendingDraw()
                    }
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {}
            })
    }

    /** setList 时合并本轮已确认/未提交下注，防止异步配置接口冲掉本地 bet */
    private fun applySeabedList(list: List<Seabed>) {
        // 开奖停靠中禁止换列表，避免停位格子与结果弹窗生物错位
        if (isDrawing) {
            list.forEach { remote ->
                val key = normalizeSeabedId(remote.id)
                if (key.isEmpty()) return@forEach
                val confirmed = confirmedBets.entries
                    .firstOrNull { normalizeSeabedId(it.key) == key }
                    ?.value
                    ?: 0
                val mergedBet = maxOf(remote.userBetDewNum, confirmed)
                if (mergedBet > 0) confirmedBets[key] = mergedBet
            }
            return
        }
        val pendingNew = mAdapter.data.associateBy(
            { normalizeSeabedId(it.id) },
            { it.newBetBewNum }
        )
        val merged = list.map { remote ->
            val key = normalizeSeabedId(remote.id)
            val confirmed = confirmedBets.entries
                .firstOrNull { normalizeSeabedId(it.key) == key }
                ?.value
                ?: 0
            // 服务端已带本轮下注时写入 confirmedBets，避免后续二次 setList 冲掉
            val mergedBet = maxOf(remote.userBetDewNum, confirmed)
            if (mergedBet > 0) {
                confirmedBets[key] = mergedBet
            }
            val localNew = pendingNew[key] ?: 0
            remote.copy(
                userBetDewNum = mergedBet,
                newBetBewNum = localNew
            )
        }
        mAdapter.setList(merged)
    }

    private fun getWinList() {
        ProRequest.get(activity)
            .setUrl(BaseRequestApi.URL_GAME_WIN_LIST)
            .build()
            .getAsync(object : ICallback<List<GameWinListItem>>() {
                override fun onSuccess(response: List<GameWinListItem>?) {
                    response?.let {
                        mBinding.tvNotice.setData(it)
                        mBinding.tvNotice.start()
                    }
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {}
            })
    }

    // ── status：仅 IDLE 时切入阶段 ───────────────────────────

    private fun requestGameStatus() {
        if (!isPopupActive()) return
        ProRequest.get(activity)
            .setUrl(URL_GAME_STATUS)
            .build()
            .getAsync(object : ICallback<GameStatusBean>(false) {
                override fun onSuccess(response: GameStatusBean?) {
                    if (!isPopupActive()) return
                    response?.let { applyInitialStatus(it) }
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                    if (!isPopupActive()) return
                    if (phase == Phase.IDLE) scheduleStatusRetry()
                }
            })
    }

    private fun applyInitialStatus(status: GameStatusBean) {
        if (!isPopupActive()) return
        if (phase != Phase.IDLE) return
        if (isDrawing || mAdapter.isLotteryRunning()) return

        canBet = status.canBet == 1
        mBinding.tvSubmit.isEnabled = canBet

        when (val remain = status.countdownTime.coerceAtLeast(0)) {
            in (EXPLORE_SECONDS + 1)..Int.MAX_VALUE -> {
                statusRetryCount = 0
                val betSec = (remain - EXPLORE_SECONDS).coerceIn(1, BET_SECONDS)
                enterBetPhase(betSec)
            }

            in 1..EXPLORE_SECONDS -> {
                statusRetryCount = 0
                enterExplorePhase(remain)
                if (remain <= DRAW_TRIGGER_REMAIN) {
                    // 已过开奖点：status.seabedId 应为本轮，覆盖 IDLE 可能重放的上轮缓存
                    tryApplyStatusDrawResult(status)
                } else {
                    // 开奖点未到（remain>5）：status/重放的 seabedId 都可能是上轮，丢掉等本轮 IM
                    pendingResult = null
                }
            }

            else -> scheduleStatusRetry()
        }
    }

    /** 服务端尚未切到下一轮时短间隔重试 */
    private fun scheduleStatusRetry() {
        if (!isPopupActive()) return
        resetRoundState()
        mBinding.tvDownTime.cancelCountDown()
        mBinding.tvDownTime.removeCallbacks(statusRetryRunnable)
        if (statusRetryCount >= MAX_STATUS_RETRY) return
        statusRetryCount++
        mBinding.tvDownTime.postDelayed(statusRetryRunnable, STATUS_RETRY_MS)
    }

    // ── 阶段切换（①50s 下注 → ②10s 探险，本地两段倒计时）──────

    /** ① 50s 下注：mm:ss，可下注 */
    private fun enterBetPhase(seconds: Int) {
        if (!isPopupActive()) return
        clearRoundArtifacts()
        phase = Phase.BET
        roundToken++
        betGeneration++
        val token = roundToken

        // 下注阶段时间窗内始终允许操作；canBet 由服务端 status 控制是否开放
        timeCanBet = true
        mBinding.tvSubmit.isEnabled = canBet
        mBinding.tvDownTime.cancelCountDown()
        mBinding.tvDownTime.startCountDown(
            totalSeconds = seconds.coerceAtLeast(1),
            format = "mm:ss",
            onTick = { _, formatted ->
                if (token != roundToken || phase != Phase.BET) return@startCountDown
                timeCanBet = true
                mBinding.tvDownTime.text = formatted
            },
            onFinish = {
                if (token != roundToken || phase != Phase.BET) return@startCountDown
                // ② 固定进入 10s 探险（不受 sync / secondNum 影响）
                enterExplorePhase(EXPLORE_SECONDS)
            }
        )
    }

    /** ② 10s 探险：空转；③ sync 后匀速停靠至「探险中 1」弹窗；④ 倒计时全程不中断 */
    private fun enterExplorePhase(seconds: Int) {
        if (!isPopupActive()) return
        if (phase == Phase.EXPLORE) return

        hasShownResult = false
        isDrawing = false
        exploreCountdownFinished = false
        exploreResultPolled = false
        mAdapter.cancelLottery()
        mBinding.tvDownTime.cancelCountDown()

        phase = Phase.EXPLORE
        roundToken++
        val token = roundToken
        exploreRemainSec = seconds.coerceAtLeast(1)
        // 与 startCountDown 的 endAt 同源，供开奖时长对齐「探险中 1」
        exploreEndAtElapsedMs =
            SystemClock.elapsedRealtime() + exploreRemainSec * 1000L

        timeCanBet = false
        canBet = false
        mBinding.tvSubmit.isEnabled = false
        mAdapter.startLottery()

        mBinding.tvDownTime.startCountDown(
            totalSeconds = exploreRemainSec,
            format = "mm:ss",
            onTick = { remain, _ ->
                if (token != roundToken || phase != Phase.EXPLORE) return@startCountDown
                exploreRemainSec = remain
                mBinding.tvDownTime.text = "探险中 $remain"
                pollExploreResultIfNeeded(remain)
            },
            onFinish = {
                if (token != roundToken) return@startCountDown
                onExploreCountdownFinished()
            }
        )
        mBinding.tvDownTime.text = "探险中 $exploreRemainSec"
        tryFlushPendingDraw()
    }

    /** 是否到达统一开奖时刻（探险中 5；尾进房 remain 已 <5 时立即触发） */
    private fun isDrawTriggerReached(): Boolean {
        return exploreRemainSec in 0..DRAW_TRIGGER_REMAIN
    }

    /** IM 已到但 seabed 列表未回时，等列表就绪且在开奖门闩后再开滚停靠 */
    private fun tryFlushPendingDraw() {
        if (phase != Phase.EXPLORE || hasShownResult || isDrawing) return
        if (!isDrawTriggerReached()) return
        val result = pendingResult ?: return
        startDrawOnSync(result)
    }

    /**
     * 探险剩余 ≤5：有 IM 缓存则立刻开奖。
     * 无缓存时延后到 remain≤2 再用 status.seabedId，避免服务端尚未切轮时沿用上轮生物。
     */
    private fun pollExploreResultIfNeeded(remain: Int) {
        if (hasShownResult || isDrawing) return
        if (remain > DRAW_TRIGGER_REMAIN) return
        if (pendingResult != null) {
            tryFlushPendingDraw()
            return
        }
        if (remain > 2 || exploreResultPolled) return
        exploreResultPolled = true
        requestExploreResultFromStatus()
    }

    private fun requestExploreResultFromStatus(onComplete: ((found: Boolean) -> Unit)? = null) {
        if (!isPopupActive()) {
            onComplete?.invoke(false)
            return
        }
        if (phase != Phase.EXPLORE || hasShownResult || isDrawing) {
            onComplete?.invoke(false)
            return
        }
        ProRequest.get(activity)
            .setUrl(URL_GAME_STATUS)
            .build()
            .getAsync(object : ICallback<GameStatusBean>(false) {
                override fun onSuccess(response: GameStatusBean?) {
                    if (!isPopupActive()) {
                        onComplete?.invoke(false)
                        return
                    }
                    if (response == null) {
                        onComplete?.invoke(false)
                        return
                    }
                    if (phase != Phase.EXPLORE || hasShownResult || isDrawing) {
                        onComplete?.invoke(false)
                        return
                    }
                    val winId = response.seabedId.takeIf { it.isNotEmpty() && it != "null" }
                    if (winId == null) {
                        onComplete?.invoke(false)
                        return
                    }
                    if (pendingResult == null) {
                        pendingResult = GameResultBean(
                            seabedId = winId,
                            dewdropToDiamond = cachedDewdropToDiamond
                        )
                    }
                    tryFlushPendingDraw()
                    onComplete?.invoke(true)
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                    onComplete?.invoke(false)
                }
            })
    }

    /**
     * @param overwrite 进房切探险时为 true：用本轮 status 覆盖 IDLE 重放的上轮缓存
     */
    private fun applyExploreStatusResult(status: GameStatusBean, overwrite: Boolean = false) {
        if (phase != Phase.EXPLORE || hasShownResult || isDrawing) return
        val winId = status.seabedId.takeIf { it.isNotEmpty() && it != "null" } ?: return
        if (pendingResult == null || overwrite) {
            pendingResult = GameResultBean(
                seabedId = winId,
                dewdropToDiamond = maxOf(
                    pendingResult?.dewdropToDiamond ?: 0L,
                    cachedDewdropToDiamond
                )
            )
        }
        tryFlushPendingDraw()
    }

    private fun onExploreCountdownFinished() {
        if (!isPopupActive()) return
        exploreRemainSec = 0
        exploreCountdownFinished = true
        if (isDrawing || mAdapter.isLotteryRunning()) return
        if (!hasShownResult) {
            tryFlushPendingDraw()
            if (isDrawing || mAdapter.isLotteryRunning()) return
            if (!hasShownResult) {
                requestExploreResultFromStatus { found ->
                    if (!isPopupActive()) return@requestExploreResultFromStatus
                    if (found || isDrawing || mAdapter.isLotteryRunning()) return@requestExploreResultFromStatus
                    if (!hasShownResult) finishRoundAndResync()
                }
                return
            }
        }
        finishRoundAndResync()
    }

    private fun finishRoundAndResync() {
        if (!isPopupActive()) return
        if (isDrawing || mAdapter.isLotteryRunning()) return
        resetRoundState()
        statusRetryCount = 0
        // ⑤ 探险倒计时到 0 → 立即拉 status 进入下一轮下注
        requestGameStatus()
    }

    /** 开奖动画结束后若探险倒计时已结束，补一次切轮（避免仅依赖 onExploreCountdownFinished 竞态） */
    private fun tryFinishRoundAfterDraw() {
        if (!isPopupActive() || !exploreCountdownFinished) return
        if (isDrawing || mAdapter.isLotteryRunning()) return
        finishRoundAndResync()
    }

    /** 进房切探险时 IM 已发过 sync，用 status.seabedId 覆盖可能过期的重放缓存 */
    private fun tryApplyStatusDrawResult(status: GameStatusBean) {
        applyExploreStatusResult(status, overwrite = true)
    }

    private fun resetRoundState() {
        phase = Phase.IDLE
        roundToken++
        exploreRemainSec = -1
        exploreEndAtElapsedMs = 0L
        pendingResult = null
        hasShownResult = false
        isDrawing = false
        exploreCountdownFinished = false
        exploreResultPolled = false
        timeCanBet = false
        mBinding.tvSubmit.isEnabled = false
        mAdapter.cancelLottery()
        mBinding.tvDownTime.cancelCountDown()
        RoomGameDataManager.getInstance().clearPendingSeabedSync()
        // 切轮前不清 confirmedBets：可能仍在展示本轮结果；进下注段再清
    }

    private fun clearRoundArtifacts() {
        // 进下注段必须丢弃 pending：否则上轮 sync/status 会在本轮探险被误消费（弹窗珊瑚、记录海藻）
        pendingResult = null
        hasShownResult = false
        isDrawing = false
        exploreCountdownFinished = false
        exploreResultPolled = false
        exploreRemainSec = -1
        exploreEndAtElapsedMs = 0L
        confirmedBets.clear()
        mAdapter.cancelLottery()
        mBinding.tvDownTime.cancelCountDown()
    }

    // ── IM sync：探险中收到消息 → 匀速停靠至「探险中 1」→ 弹窗（倒计时继续）──

    override fun syncSeabedRewards(data: String?) {
        if (!isPopupActive()) return
        val raw = data ?: return
        val result = parseGameResult(raw) ?: return
        if (result.seabedId.isNullOrEmpty()) return

        when (phase) {
            Phase.BET -> {
                // 下注段 sync 多为上轮迟包，禁止写入 pending，仅刷新汇率缓存
                return
            }

            Phase.IDLE -> {
                // 弹窗刚开、status 尚未切阶段：允许暂存，若随后进 BET 会被 clearRoundArtifacts 清掉
                pendingResult = result
            }

            Phase.EXPLORE -> {
                if (hasShownResult) return
                val prevId = pendingResult?.seabedId
                pendingResult = result
                timeCanBet = false
                canBet = false
                mBinding.tvSubmit.isEnabled = false
                // 停靠已开始但 IM 纠正了开奖生物：取消后重启停靠（须先清 isDrawing，否则 startDraw 会被拦）
                if (isDrawing && !sameSeabedId(prevId, result.seabedId)) {
                    mAdapter.cancelLottery()
                    isDrawing = false
                    startDrawOnSync(result)
                    return
                }
                tryFlushPendingDraw()
            }
        }
    }

    /** 收到结果消息：匀速停靠，总时长对齐「探险中 1」弹窗，不停止探险倒计时 */
    private fun startDrawOnSync(result: GameResultBean) {
        if (!isPopupActive()) return
        if (phase != Phase.EXPLORE || hasShownResult || isDrawing) return

        val winSeabedId = result.seabedId.orEmpty()
        if (winSeabedId.isEmpty()) return

        pendingResult = result

        // 列表未就绪时不走 stopLottery 空回调，避免弹窗被误触发到 0 秒
        if (mAdapter.data.isEmpty()) return

        isDrawing = true

        if (!mAdapter.isLotteryRunning()) {
            mAdapter.startLottery()
        }

        // 开奖瞬间快照仅用于启动停靠；弹窗以结束时 pendingResult 为准
        val winSeabed = findSeabedForResult(winSeabedId)
        if (winSeabed == null) {
            isDrawing = false
            return
        }

        mAdapter.stopLottery(winSeabed.id, resolveDrawDurationMs()) {
            if (!isPopupActive()) return@stopLottery
            // 先置 hasShownResult，再清 isDrawing，避免中间插入的 IM 又开一轮停靠导致双弹窗
            if (hasShownResult) {
                isDrawing = false
                return@stopLottery
            }
            hasShownResult = true
            isDrawing = false
            showResultPopup(result, winSeabed)
            // 不 cancel 探险倒计时；若 10s 已走完则进下一轮
            tryFinishRoundAfterDraw()
        }
    }

    /**
     * 开奖动画总时长：从此刻到「探险截止 − 1s」，保证回调落在「探险中 1」。
     * 开滚过晚（已过该时刻）则用最短时长尽快弹窗。
     */
    private fun resolveDrawDurationMs(): Long {
        if (exploreEndAtElapsedMs <= 0L) {
            return OceanGiftAdapter.DEFAULT_DRAW_DURATION_MS
        }
        val popupAt =
            exploreEndAtElapsedMs - POPUP_AT_REMAIN_SEC * 1000L
        val raw = popupAt - SystemClock.elapsedRealtime()
        return raw.coerceAtLeast(MIN_DRAW_DURATION_MS)
    }

    private fun showResultPopup(fallback: GameResultBean, fallbackSeabed: Seabed?) {
        // 动画期间 pending 可能被 IM 纠正；生物 + 汇率都以最新 pending 为准
        val latest = pendingResult ?: fallback
        val latestId = latest.seabedId.orEmpty()
        val seabed = if (latestId.isNotEmpty()) {
            findSeabedForResult(latestId) ?: fallbackSeabed
        } else {
            fallbackSeabed
        }
        val rate = resolveDewdropToDiamond(
            maxOf(fallback.dewdropToDiamond, latest.dewdropToDiamond),
            null
        )
        XPopup.Builder(context).asCustom(
            OceanResultPop(context, seabed, rate)
        ).show()
        pendingResult = null
        // 通知消费记录页：只刷新第一页第一条（等待揭晓 → 中奖/未中奖）
        EventBus.getDefault().post(MessageEvent<Any>(MessageEvent.REFRESH_OCEAN_CONSUME_RECORD))
        confirmedBets.clear()
        mAdapter.data.forEachIndexed { index, bean ->
            bean.newBetBewNum = 0
            if (bean.userBetDewNum > 0) bean.userBetDewNum = 0
            mAdapter.notifyItemChanged(index, "add")
        }
    }


    // ── 工具 ────────────────────────────────────────────────

    private fun normalizeSeabedId(id: String?): String {
        if (id.isNullOrEmpty() || id == "null") return ""
        return id.toLongOrNull()?.toString() ?: id.trim()
    }

    private fun sameSeabedId(a: String?, b: String?): Boolean {
        val na = normalizeSeabedId(a)
        val nb = normalizeSeabedId(b)
        if (na.isEmpty() || nb.isEmpty()) return false
        return na == nb
    }

    private fun confirmedBetFor(seabedId: String): Int {
        val key = normalizeSeabedId(seabedId)
        if (key.isEmpty()) return 0
        confirmedBets.entries.firstOrNull { normalizeSeabedId(it.key) == key }?.value?.let {
            return it
        }
        return mAdapter.data.find { sameSeabedId(it.id, seabedId) }?.userBetDewNum ?: 0
    }

    /** 开奖用：列表项 + confirmedBets 合并后的中奖生物快照 */
    private fun findSeabedForResult(winSeabedId: String): Seabed? {
        val base = mAdapter.data.find { sameSeabedId(it.id, winSeabedId) }?.copy() ?: return null
        val bet = confirmedBetFor(winSeabedId).coerceAtLeast(base.userBetDewNum)
        return if (bet != base.userBetDewNum) base.copy(userBetDewNum = bet) else base
    }

    private fun parseGameResult(data: String): GameResultBean? {
        val fromGson = runCatching {
            GsonUtils.fromJson(data, GameResultBean::class.java)
        }.getOrNull()

        val json = runCatching { JSONObject(data) }.getOrNull()
        val id = fromGson?.seabedId?.takeIf { it.isNotEmpty() && it != "null" }
            ?: json?.opt("seabedId")?.toString()?.takeIf { it.isNotEmpty() && it != "null" }
            ?: return null

        val secondNum = when {
            fromGson != null && fromGson.secondNum != 0 -> fromGson.secondNum
            json != null -> json.optInt("secondNum", json.optInt("second_num", 0))
            else -> 0
        }
        val rate = resolveDewdropToDiamond(fromGson?.dewdropToDiamond ?: 0L, json)
        if (rate > 0L) {
            cachedDewdropToDiamond = rate
        }
        return GameResultBean(
            message_type = fromGson?.message_type
                ?: json?.optString("message_type")?.ifEmpty { null },
            seabedId = id,
            secondNum = secondNum,
            dewdropToDiamond = rate
        )
    }

    /** 兼容 dewdropToDiamond / dewDropToDiamond / 字符串数字；IM 无汇率时用缓存 */
    private fun resolveDewdropToDiamond(fromBean: Long, json: JSONObject?): Long {
        if (fromBean > 0L) return fromBean
        if (json != null) {
            for (key in arrayOf("dewdropToDiamond", "dewDropToDiamond", "dewdrop_to_diamond")) {
                if (!json.has(key) || json.isNull(key)) continue
                val raw = json.opt(key) ?: continue
                val parsed = when (raw) {
                    is Number -> raw.toLong()
                    else -> raw.toString().toLongOrNull() ?: 0L
                }
                if (parsed > 0L) return parsed
            }
        }
        return cachedDewdropToDiamond
    }


    private fun showExchangePop() {
        if (!isPopupActive()) return
        val pop = OceanExchangePop(context, object : OceanExchangePop.OnGetDewListener {
            override fun onGetDew(dewNum: String) {
                val parsed = dewNum.toIntOrNull()
                    ?: dewNum.toDoubleOrNull()?.toInt()
                    ?: return
                updateDewNum(parsed)
            }
        })
        XPopup.Builder(context).asCustom(pop).show()
    }

    private fun updateDewNum(num: Int) {
        currentDewNum = num.coerceAtLeast(0)
        mBinding.tvWaterTips.text = "海洋露珠数：$currentDewNum"
    }

    private fun isDewInsufficient(errorMsg: String?): Boolean {
        val msg = errorMsg.orEmpty()
        return msg.contains("露珠") && (msg.contains("不足") || msg.contains("不够"))
    }

    private fun batchBet() {
        val select = mAdapter.getSelect()
        if (select.isEmpty()) {
            ToastUtils.showLong("请选择海洋生物")
            return
        }
        val needDew = select.sumOf { it.newBetBewNum }
        // currentDewNum>=0 才做本地门闩，避免 userInfo 未回时误弹兑换
        if (currentDewNum >= 0 && needDew > currentDewNum) {
            showExchangePop()
            return
        }
        val submitGeneration = betGeneration
        // 提交快照：接口回包 betRecord 对不上 id 时仍能回写本轮下注
        val submitSnapshot = select.map { it.id to it.newBetBewNum }
        val betList = submitSnapshot.map { (id, dew) -> mapOf("seabedId" to id, "dewNum" to dew) }
        // 乐观写入 confirmedBets：下注请求飞行中若已开奖，仍能按已下注明中奖
        submitSnapshot.forEach { (id, dew) ->
            if (dew <= 0) return@forEach
            val key = normalizeSeabedId(id)
            if (key.isEmpty()) return@forEach
            val base = confirmedBets[key]
                ?: mAdapter.data.find { sameSeabedId(it.id, id) }?.userBetDewNum
                ?: 0
            confirmedBets[key] = base + dew
        }
        val roomDetails = RoomDataManager.getInstance().roomDetails
        val roomId = roomDetails?.id
        if (roomId.isNullOrEmpty()) {
            ToastUtils.showShort("房间信息异常")
            return
        }
        ProRequest.get(activity)
            .setUrl(BaseRequestApi.URL_GAME_BUY)
            .addParams(
                mapOf(
                    "betList" to betList,
                    "directId" to roomId
                )
            )
            .build()
            .postBodyAsync(object : ICallback<GameBuyResultBean>() {
                override fun onSuccess(response: GameBuyResultBean?) {
                    if (!isPopupActive()) return
                    if (response == null) {
                        if (submitGeneration == betGeneration && !hasShownResult) {
                            rollbackOptimisticBets(submitSnapshot)
                        }
                        return
                    }
                    updateDewNum(response.remainingDewNum)
                    // 已开奖或已进入下一轮下注：禁止用旧回包污染 confirmedBets
                    if (submitGeneration != betGeneration || hasShownResult) return
                    applyBetSuccess(response, submitSnapshot)
                    ToastUtils.showShort("消耗成功")
                }

                override fun onFail(errorCode: String?, errorMsg: String?) {
                    if (!isPopupActive()) return
                    if (submitGeneration != betGeneration || hasShownResult) return
                    rollbackOptimisticBets(submitSnapshot)
                    // 本地余额滞后时：服务端判定露珠不足同样拉起兑换
                    if (isDewInsufficient(errorMsg)) {
                        showExchangePop()
                    }
                }
            })
    }

    private fun rollbackOptimisticBets(submitSnapshot: List<Pair<String, Int>>) {
        submitSnapshot.forEach { (id, dew) ->
            if (dew <= 0) return@forEach
            val key = normalizeSeabedId(id)
            if (key.isEmpty()) return@forEach
            val next = (confirmedBets[key] ?: 0) - dew
            if (next > 0) confirmedBets[key] = next else confirmedBets.remove(key)
        }
    }

    private fun applyBetSuccess(
        result: GameBuyResultBean,
        submitSnapshot: List<Pair<String, Int>>
    ) {
        val recordById = result.betRecordList.associateBy { normalizeSeabedId(it.seabedId) }
        mAdapter.data.forEachIndexed { index, seabed ->
            val key = normalizeSeabedId(seabed.id)
            val fromRecord = recordById[key]
            val fromSubmit = submitSnapshot
                .firstOrNull { sameSeabedId(it.first, seabed.id) }
                ?.second
                ?: 0
            when {
                fromRecord != null -> {
                    seabed.userBetDewNum = fromRecord.dewNum
                    confirmedBets[key] = fromRecord.dewNum
                    seabed.newBetBewNum = 0
                    mAdapter.notifyItemChanged(index, "add")
                }

                fromSubmit > 0 -> {
                    // 回包未带回 record：以乐观写入的 confirmedBets 为准，避免与 applySeabedList 合并后重复累加
                    val absolute = confirmedBets[key] ?: (seabed.userBetDewNum + fromSubmit)
                    seabed.userBetDewNum = absolute
                    confirmedBets[key] = absolute
                    seabed.newBetBewNum = 0
                    mAdapter.notifyItemChanged(index, "add")
                }
            }
        }
    }

    override fun onDismiss() {
        popupActive = false
        roundToken++
        mBinding.tvDownTime.removeCallbacks(statusRetryRunnable)
        mBinding.tvDownTime.cancelCountDown()
        mAdapter.release()
        mBinding.tvNotice.stop()
        phase = Phase.IDLE
        pendingResult = null
        hasShownResult = false
        isDrawing = false
        exploreCountdownFinished = false
        exploreResultPolled = false
        exploreRemainSec = -1
        exploreEndAtElapsedMs = 0L
        statusRetryCount = 0
        confirmedBets.clear()
        RoomGameDataManager.getInstance().clearPendingSeabedSync()
        IMUtils.getInstance().exitGroup(HZYY_GAME_SEABED)
        RoomGameDataManager.getInstance().setGameMessageListener(null)
        super.onDismiss()
    }
}
