package com.benben.room.adapter

import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.View
import android.view.animation.AlphaAnimation
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.benben.room.R
import com.benben.room.bean.Seabed
import com.benben.utils.loadImage
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder

/**
 * 海洋开奖高亮。
 * 停靠：整段由快到慢填满时长，最后一步才落到中奖格并回调；
 * 禁止提前停在结果上再空等。
 */
class OceanGiftAdapter : BaseQuickAdapter<Seabed, BaseViewHolder>(R.layout.item_ocean_content) {

    companion object {
        const val DEFAULT_DRAW_DURATION_MS = 3000L

        /** 空转格间隔 */
        private const val SPIN_INTERVAL_MS = 80L

        /** 停靠开局（比空转更快，形成「开奖加速」） */
        private const val DECEL_START_MS = 48L

        /** 停靠末段（明显变慢，停稳在结果） */
        private const val DECEL_END_MS = 180L

        /** 落到结果后仅短暂停顿再弹窗，禁止用长 hold 填时间 */
        private const val RESULT_SETTLE_MS = 180L

        private const val DRAW_MIN_EXTRA_LAPS = 2

        private const val DECEL_POWER = 2.4f

        private const val MIN_STEP_GAP_MS = 32L
    }

    private enum class LotteryState {
        IDLE, SPINNING, STOPPING, FINISHED
    }

    private var lotteryState = LotteryState.IDLE
    private var currentHighlightPosition = -1
    private val highlightHandler = Handler(Looper.getMainLooper())
    private var blinkAnimation: AlphaAnimation? = null
    private var onFinishCallback: (() -> Unit)? = null
    private var stopGeneration = 0
    private var savedItemAnimator: RecyclerView.ItemAnimator? = null

    private var stopTargetPos = -1
    private var stopAnchorPos = 0
    private var stopTotalSteps = 0
    private var stopStepsDone = 0
    private var stopStepAt: LongArray = LongArray(0)
    private var stopStartAt = 0L
    private var stopSettleMs = RESULT_SETTLE_MS
    private var stopPlanGeneration = 0

    private val lotteryTick = Runnable { onLotteryTick() }

    init {
        addChildClickViewIds(R.id.iv_add, R.id.iv_sub, R.id.view_bg)
    }

    override fun convert(holder: BaseViewHolder, item: Seabed) {
        holder.getView<ImageView>(R.id.iv_cover)
            .loadImage(item.image, R.mipmap.banner_default, R.mipmap.banner_default)
        holder.getView<TextView>(R.id.tv_name).text = item.name
        holder.getView<TextView>(R.id.tv_count).text = "宝藏:${item.multiple}份"
        holder.getView<ImageView>(R.id.iv_selector).visibility =
            if (item.newBetBewNum > 0) View.VISIBLE else View.GONE
        holder.getView<TextView>(R.id.tv_count_num).text = "${item.newBetBewNum}"
        val tvGiftCount = holder.getView<TextView>(R.id.tv_gift_count)
        tvGiftCount.text = "x${item.userBetDewNum}"
        tvGiftCount.visibility = if (item.userBetDewNum > 0) View.VISIBLE else View.GONE
        applyHighlightVisibility(
            holder.getView(R.id.iv_lottery_highlight),
            holder.bindingAdapterPosition
        )
    }

    override fun convert(holder: BaseViewHolder, item: Seabed, payloads: List<Any>) {
        super.convert(holder, item, payloads)
        if (payloads.contains("add")) {
            holder.getView<ImageView>(R.id.iv_selector).visibility =
                if (item.newBetBewNum > 0) View.VISIBLE else View.GONE
            holder.getView<TextView>(R.id.tv_count_num).text = "${item.newBetBewNum}"
            val tvGiftCount = holder.getView<TextView>(R.id.tv_gift_count)
            tvGiftCount.text = "x${item.userBetDewNum}"
            tvGiftCount.visibility = if (item.userBetDewNum > 0) View.VISIBLE else View.GONE
        }
        if (payloads.contains("lottery_highlight")) {
            applyHighlightVisibility(
                holder.getView(R.id.iv_lottery_highlight),
                holder.bindingAdapterPosition
            )
        }
        if (payloads.contains("lottery_blink")) {
            val iv = holder.getView<ImageView>(R.id.iv_lottery_highlight)
            if (holder.bindingAdapterPosition == currentHighlightPosition) {
                iv.visibility = View.VISIBLE
                startBlinkOnView(iv)
            } else {
                iv.visibility = View.GONE
                iv.clearAnimation()
            }
        }
    }

    fun getSelect(): List<Seabed> = data.filter { it.newBetBewNum > 0 }

    fun startLottery() {
        if (lotteryState == LotteryState.SPINNING || lotteryState == LotteryState.STOPPING) return
        if (data.isEmpty()) return

        clearStopPlan()
        cancelPendingTicks()
        stopGeneration++
        blinkAnimation?.cancel()
        blinkAnimation = null
        onFinishCallback = null
        suppressItemAnimator()

        lotteryState = LotteryState.SPINNING
        moveHighlightTo(0)
        highlightHandler.postDelayed(lotteryTick, SPIN_INTERVAL_MS)
    }

    /**
     * 由快到慢滚动 [durationMs]，最后一步落到中奖格后短暂停顿再回调。
     * 滚动时间表填满（duration - 短 settle），禁止提前停住空等。
     */
    fun stopLottery(
        winSeabedId: String,
        durationMs: Long = DEFAULT_DRAW_DURATION_MS,
        onFinish: (() -> Unit)? = null
    ) {
        if (data.isEmpty()) return
        if (winSeabedId.isEmpty()) {
            cancelLottery()
            return
        }

        val targetPos = data.indexOfFirst {
            it.id == winSeabedId || it.id.toLongOrNull() == winSeabedId.toLongOrNull()
        }
        if (targetPos == -1) {
            cancelLottery()
            return
        }

        if (lotteryState == LotteryState.STOPPING) {
            onFinishCallback = onFinish
            return
        }

        onFinishCallback = onFinish
        suppressItemAnimator()

        // 结束空转，进入独立减速时间表（整段由快到慢，填满时长）
        highlightHandler.removeCallbacks(lotteryTick)

        if (currentHighlightPosition !in data.indices) {
            moveHighlightTo(0)
        }

        val currentPos = currentHighlightPosition.coerceIn(0, data.lastIndex)
        val size = data.size
        val stepsToTarget = ((targetPos - currentPos) % size + size) % size

        val totalDuration = durationMs.coerceAtLeast(400L)
        val settleMs = RESULT_SETTLE_MS.coerceAtMost(totalDuration / 5)
        val scrollDuration = (totalDuration - settleMs).coerceAtLeast(300L)

        val baseSteps = if (stepsToTarget == 0) size else stepsToTarget
        // 用「快→慢」平均步时估算步数，尽量铺满 scrollDuration
        val avgStep = (DECEL_START_MS + DECEL_END_MS) / 2
        val idealSteps = (scrollDuration / avgStep).toInt().coerceAtLeast(baseSteps)
        var totalSteps = baseSteps
        val preferMin = baseSteps + size * DRAW_MIN_EXTRA_LAPS
        while (totalSteps + size <= idealSteps) {
            totalSteps += size
        }
        if (totalSteps < preferMin && preferMin <= idealSteps + size) {
            totalSteps = preferMin
            while (totalSteps + size <= idealSteps) {
                totalSteps += size
            }
        }
        totalSteps = totalSteps.coerceAtLeast(baseSteps)

        val stepAt = buildFastToSlowTimeline(totalSteps, scrollDuration)

        stopTargetPos = targetPos
        stopAnchorPos = currentPos
        stopTotalSteps = totalSteps
        stopStepsDone = 0
        stopStepAt = stepAt
        stopStartAt = SystemClock.uptimeMillis()
        stopPlanGeneration = ++stopGeneration
        stopSettleMs = settleMs
        lotteryState = LotteryState.STOPPING

        highlightHandler.postAtTime(lotteryTick, stopStartAt + stepAt[1])
    }

    private fun onLotteryTick() {
        when (lotteryState) {
            LotteryState.SPINNING -> {
                if (data.isEmpty()) return
                moveHighlightTo((currentHighlightPosition.coerceAtLeast(0) + 1) % data.size)
                highlightHandler.postDelayed(lotteryTick, SPIN_INTERVAL_MS)
            }

            LotteryState.STOPPING -> {
                if (stopPlanGeneration != stopGeneration) return
                if (data.isEmpty()) return

                stopStepsDone++
                val nextPos = (stopAnchorPos + stopStepsDone) % data.size
                moveHighlightTo(nextPos)

                if (stopStepsDone >= stopTotalSteps) {
                    // 此刻才停在结果上，短 settle 后回调（不再长等）
                    scheduleSettleThenFinish(stopTargetPos, stopPlanGeneration, stopSettleMs)
                    return
                }

                val nextAt = stopStartAt + stopStepAt[stopStepsDone + 1]
                highlightHandler.postAtTime(lotteryTick, nextAt)
            }

            else -> Unit
        }
    }

    /**
     * ease-out 时间表：前快后慢，末步时刻 = scrollDuration。
     * stepAt[k] = 完成第 k 步的相对时刻；第 totalSteps 步必为中奖格。
     */
    private fun buildFastToSlowTimeline(totalSteps: Int, scrollDuration: Long): LongArray {
        val stepAt = LongArray(totalSteps + 1)
        if (totalSteps <= 0 || scrollDuration <= 0L) return stepAt

        // 先按权重生成间隔（开局快、收尾慢），再缩放到 scrollDuration
        val weights = FloatArray(totalSteps)
        var weightSum = 0f
        for (i in 0 until totalSteps) {
            val t = if (totalSteps == 1) 1f else i.toFloat() / (totalSteps - 1)
            // ease-in on interval：越往后间隔越大
            val eased = easeIn(t)
            val w = DECEL_START_MS + (DECEL_END_MS - DECEL_START_MS) * eased
            weights[i] = w
            weightSum += w
        }

        var acc = 0L
        for (k in 1..totalSteps) {
            val slice = (weights[k - 1] / weightSum * scrollDuration)
            var next = acc + slice.toLong().coerceAtLeast(MIN_STEP_GAP_MS)
            if (next <= acc) next = acc + MIN_STEP_GAP_MS
            stepAt[k] = next
            acc = next
        }

        // 压回 / 拉齐到 scrollDuration，差额摊到后半段多格（禁止全甩最后一格空等）
        val endAt = stepAt[totalSteps]
        if (endAt != scrollDuration && endAt > 0L) {
            val scale = scrollDuration.toDouble() / endAt
            for (k in 1..totalSteps) {
                stepAt[k] = (stepAt[k] * scale).toLong().coerceAtLeast(k * MIN_STEP_GAP_MS)
            }
            for (k in 2..totalSteps) {
                if (stepAt[k] <= stepAt[k - 1]) {
                    stepAt[k] = stepAt[k - 1] + MIN_STEP_GAP_MS
                }
            }
            // 后 1/3 微调贴齐终点
            val drift = scrollDuration - stepAt[totalSteps]
            if (drift != 0L && totalSteps >= 3) {
                val from = (totalSteps * 2 / 3).coerceAtLeast(1)
                val span = (totalSteps - from + 1).coerceAtLeast(1)
                for (k in from..totalSteps) {
                    stepAt[k] += drift * (k - from + 1) / span
                }
                for (k in 2..totalSteps) {
                    if (stepAt[k] <= stepAt[k - 1]) {
                        stepAt[k] = stepAt[k - 1] + 1L
                    }
                }
            }
            stepAt[totalSteps] = scrollDuration.coerceAtLeast(stepAt[totalSteps - 1] + 1L)
        }
        return stepAt
    }

    private fun easeIn(t: Float): Float {
        val x = t.coerceIn(0f, 1f)
        return Math.pow(x.toDouble(), DECEL_POWER.toDouble()).toFloat()
    }

    private fun scheduleSettleThenFinish(targetPos: Int, generation: Int, settleMs: Long) {
        if (lotteryState != LotteryState.STOPPING) return
        if (generation != stopGeneration) return
        if (currentHighlightPosition != targetPos && targetPos in data.indices) {
            moveHighlightTo(targetPos)
        }
        if (settleMs <= 0L) {
            finishStopAtTarget(targetPos)
            return
        }
        highlightHandler.postDelayed({
            if (generation != stopGeneration) return@postDelayed
            if (lotteryState != LotteryState.STOPPING) return@postDelayed
            finishStopAtTarget(targetPos)
        }, settleMs)
    }

    private fun finishStopAtTarget(targetPos: Int) {
        if (lotteryState != LotteryState.STOPPING) return
        clearStopPlan()
        val iv = highlightViewAt(targetPos)
        if (iv != null) {
            iv.visibility = View.VISIBLE
            startBlinkOnView(iv)
        } else if (targetPos in data.indices) {
            notifyItemChanged(targetPos, "lottery_blink")
        }
        lotteryState = LotteryState.FINISHED
        val callback = onFinishCallback
        onFinishCallback = null
        callback?.invoke()
    }

    private fun clearStopPlan() {
        stopTargetPos = -1
        stopAnchorPos = 0
        stopTotalSteps = 0
        stopStepsDone = 0
        stopStepAt = LongArray(0)
        stopStartAt = 0L
        stopSettleMs = RESULT_SETTLE_MS
    }

    private fun moveHighlightTo(newPos: Int) {
        if (newPos !in data.indices) return
        val oldPos = currentHighlightPosition
        if (oldPos == newPos) {
            setHighlightVisible(oldPos, true)
            return
        }
        currentHighlightPosition = newPos
        if (oldPos in data.indices) setHighlightVisible(oldPos, false)
        setHighlightVisible(newPos, true)
    }

    private fun setHighlightVisible(position: Int, visible: Boolean) {
        val iv = highlightViewAt(position)
        if (iv != null) {
            if (!visible) iv.clearAnimation()
            iv.visibility = if (visible) View.VISIBLE else View.GONE
            return
        }
        if (visible && position in data.indices) {
            notifyItemChanged(position, "lottery_highlight")
        }
    }

    private fun highlightViewAt(position: Int): ImageView? {
        if (position !in data.indices) return null
        val rv = recyclerView ?: return null
        val holder = rv.findViewHolderForAdapterPosition(position) as? BaseViewHolder
            ?: return null
        return holder.getView(R.id.iv_lottery_highlight)
    }

    private fun applyHighlightVisibility(iv: ImageView, adapterPosition: Int) {
        val show = adapterPosition == currentHighlightPosition && adapterPosition >= 0
        if (!show) iv.clearAnimation()
        iv.visibility = if (show) View.VISIBLE else View.GONE
    }

    private fun suppressItemAnimator() {
        val rv = recyclerView ?: return
        if (savedItemAnimator == null) {
            savedItemAnimator = rv.itemAnimator
            rv.itemAnimator = null
        }
    }

    private fun restoreItemAnimator() {
        val rv = recyclerView ?: return
        savedItemAnimator?.let { saved ->
            if (rv.itemAnimator == null) rv.itemAnimator = saved
            savedItemAnimator = null
        }
    }

    private fun cancelPendingTicks() {
        highlightHandler.removeCallbacks(lotteryTick)
        highlightHandler.removeCallbacksAndMessages(null)
    }

    fun isLotteryRunning(): Boolean =
        lotteryState == LotteryState.SPINNING || lotteryState == LotteryState.STOPPING

    fun cancelLottery() = release()

    fun release() {
        lotteryState = LotteryState.IDLE
        clearStopPlan()
        stopGeneration++
        cancelPendingTicks()
        onFinishCallback = null
        blinkAnimation?.cancel()
        blinkAnimation = null
        if (currentHighlightPosition != -1) {
            val oldPos = currentHighlightPosition
            currentHighlightPosition = -1
            setHighlightVisible(oldPos, false)
        }
        restoreItemAnimator()
    }

    private fun startBlinkOnView(view: ImageView) {
        blinkAnimation?.cancel()
        val anim = AlphaAnimation(1.0f, 0.3f).apply {
            duration = 300
            repeatMode = AlphaAnimation.REVERSE
            repeatCount = 5
        }
        anim.setAnimationListener(object : android.view.animation.Animation.AnimationListener {
            override fun onAnimationStart(animation: android.view.animation.Animation?) {}
            override fun onAnimationEnd(animation: android.view.animation.Animation?) {
                view.visibility = View.GONE
                lotteryState = LotteryState.IDLE
                currentHighlightPosition = -1
                restoreItemAnimator()
            }

            override fun onAnimationRepeat(animation: android.view.animation.Animation?) {}
        })
        blinkAnimation = anim
        view.startAnimation(anim)
    }
}
