package com.benben.widget

import android.content.Context
import android.os.Looper
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import com.benben.basecommon.imageload.ImageLoader
import com.blankj.utilcode.util.SizeUtils
import com.blankj.utilcode.util.ThreadUtils
import com.tencent.qgame.animplayer.AnimConfig
import com.tencent.qgame.animplayer.AnimView
import com.tencent.qgame.animplayer.inter.IAnimListener
import com.tencent.qgame.animplayer.util.ScaleType
import java.io.File

/**
 * 爵位小徽章：
 * - 动效字段（imageEffects / peerageImageEffects）有值 → 强制 VAP，失败回落静图
 * - 仅静图字段 → ImageView
 *
 * ViewPager：多页同时 attach 时须 [setPlaybackEnabled]，仅当前页播，避免多路 AnimView 抢解码器。
 * detach 只停播，attach / 重新可见再恢复；勿在 detach 里 clear 绑定。
 * VAP 回调可能在 anim_render_thread，改 View 必须回主线程。
 */
class PeerageBadgeView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr), IAnimListener {

    private val imageView: ImageView = ImageView(context).apply {
        scaleType = ImageView.ScaleType.FIT_CENTER
        layoutParams = LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
    }

    private var animView: AnimView? = null
    private var boundUrl: String? = null
    private var fallbackImageUrl: String? = null
    /** 动效字段非空时为 true：不依赖后缀，一律尝试 VAP */
    private var forceVap: Boolean = false
    private var bindToken: Int = 0
    private var downloadTask: ThreadUtils.SimpleTask<File>? = null
    private var pendingPlayFile: File? = null
    private var cachedPlayFile: File? = null
    private var badgeMode: Boolean = false
    /**
     * ViewPager 多页常驻时，仅当前可见页为 true。
     * 列表单例场景保持默认 true 即可。
     */
    private var playbackEnabled: Boolean = true

    init {
        addView(imageView)
    }

    /**
     * 单 URL：按后缀判断 VAP / 静图（公屏 LabelItem 等）。
     */
    @JvmOverloads
    fun bind(url: String?, asBadge: Boolean = true) {
        bindInternal(
            playUrl = url?.trim().orEmpty().ifEmpty { null },
            fallbackImage = null,
            forceVapPlay = PeerageVapHelper.shouldPlayVap(url),
            asBadge = asBadge
        )
    }

    /**
     * 开通爵位 / 我的页：动效字段 + 静图兜底。
     * [effects] 非空则强制播 VAP，失败再用 [image]。
     */
    @JvmOverloads
    fun bindEffects(effects: String?, image: String?, asBadge: Boolean = true) {
        val effectUrl = effects?.trim().orEmpty()
        val imageUrl = image?.trim().orEmpty()
        if (effectUrl.isNotEmpty()) {
            bindInternal(
                playUrl = effectUrl,
                fallbackImage = imageUrl.ifEmpty { null },
                forceVapPlay = true,
                asBadge = asBadge
            )
        } else {
            bindInternal(
                playUrl = imageUrl.ifEmpty { null },
                fallbackImage = null,
                forceVapPlay = false,
                asBadge = asBadge
            )
        }
    }

    /**
     * ViewPager 当前页开关：不可见时停播，可见时再播（可多页预下载缓存）。
     */
    fun setPlaybackEnabled(enabled: Boolean) {
        if (playbackEnabled == enabled) {
            if (enabled) {
                resumeIfNeeded()
            }
            return
        }
        playbackEnabled = enabled
        if (enabled) {
            resumeIfNeeded()
        } else {
            pausePlaybackKeepState()
        }
    }

    private fun bindInternal(
        playUrl: String?,
        fallbackImage: String?,
        forceVapPlay: Boolean,
        asBadge: Boolean
    ) {
        badgeMode = asBadge
        fallbackImageUrl = fallbackImage
        forceVap = forceVapPlay
        pendingPlayFile = null
        cachedPlayFile = null

        if (playUrl.isNullOrEmpty()) {
            clear()
            return
        }
        if (playUrl == boundUrl && forceVap == forceVapPlay
            && (animView?.isRunning() == true || imageView.drawable != null)
        ) {
            return
        }

        cancelDownloadTask()
        stopAnimInternal()
        boundUrl = playUrl
        val token = ++bindToken

        if (forceVapPlay || PeerageVapHelper.shouldPlayVap(playUrl)) {
            imageView.visibility = View.GONE
            imageView.setImageDrawable(null)
            // 不可见时只预下载，不创建 AnimView，避免 ViewPager 多页抢解码器
            if (playbackEnabled && isAttachedToWindow) {
                ensureAnimView()
            }
            startDownloadAndPlay(playUrl, token)
        } else {
            ensureNoAnimView()
            imageView.visibility = View.VISIBLE
            ImageLoader.loadNetImage(context.applicationContext, playUrl, imageView)
        }
    }

    private fun startDownloadAndPlay(url: String, token: Int) {
        val task = object : ThreadUtils.SimpleTask<File>() {
            override fun doInBackground(): File {
                return PeerageVapHelper.downloadOrCache(url)
                    ?: throw IllegalStateException("peerage vap download failed")
            }

            override fun onSuccess(result: File) {
                if (token != bindToken) {
                    return
                }
                if (!result.exists() || result.length() <= 0) {
                    runOnUiThread { showFallbackOrEmptyIfCurrent(token) }
                    return
                }
                cachedPlayFile = result
                if (!isAttachedToWindow || !playbackEnabled) {
                    pendingPlayFile = result
                    return
                }
                runOnUiThread { playFile(result, token) }
            }

            override fun onFail(t: Throwable) {
                if (token != bindToken) {
                    return
                }
                runOnUiThread { showFallbackOrEmptyIfCurrent(token) }
            }
        }
        downloadTask = task
        ThreadUtils.executeByIo(task)
    }

    private fun playFile(result: File, token: Int) {
        if (token != bindToken) {
            return
        }
        cachedPlayFile = result
        if (!isAttachedToWindow || !playbackEnabled) {
            pendingPlayFile = result
            return
        }
        val player = try {
            ensureAnimView()
        } catch (_: Exception) {
            showFallbackOrEmpty()
            return
        }
        try {
            player.visibility = View.VISIBLE
            imageView.visibility = View.GONE
            player.startPlay(result)
        } catch (_: Exception) {
            showFallbackOrEmpty()
        }
    }

    fun clear() {
        bindToken++
        boundUrl = null
        fallbackImageUrl = null
        forceVap = false
        pendingPlayFile = null
        cachedPlayFile = null
        cancelDownloadTask()
        stopAnimInternal()
        imageView.setImageDrawable(null)
        imageView.visibility = View.VISIBLE
    }

    private fun cancelDownloadTask() {
        downloadTask?.cancel()
        downloadTask = null
    }

    private fun pausePlaybackKeepState() {
        val cached = cachedPlayFile ?: pendingPlayFile
        stopAnimInternal()
        if (cached != null && cached.exists()) {
            pendingPlayFile = cached
        }
    }

    private fun showFallbackOrEmptyIfCurrent(token: Int) {
        if (token != bindToken) {
            return
        }
        // 不可见时失败不落静图，等可见再重试（避免多页抢解码器后永久卡住）
        if (!playbackEnabled) {
            return
        }
        showFallbackOrEmpty()
    }

    private fun showFallbackOrEmpty() {
        if (!isAttachedToWindow) {
            return
        }
        ensureNoAnimView()
        val fallback = fallbackImageUrl
        if (!fallback.isNullOrEmpty()) {
            imageView.visibility = View.VISIBLE
            ImageLoader.loadNetImage(context.applicationContext, fallback, imageView)
        } else {
            imageView.setImageDrawable(null)
            imageView.visibility = View.VISIBLE
        }
    }

    private fun ensureAnimView(): AnimView {
        animView?.let { return it }
        val av = AnimView(context).apply {
            setLoop(Int.MAX_VALUE)
            setMute(true)
            setScaleType(ScaleType.FIT_CENTER)
            setAnimListener(this@PeerageBadgeView)
            layoutParams = LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }
        animView = av
        addView(av)
        return av
    }

    private fun ensureNoAnimView() {
        stopAnimInternal()
    }

    private fun stopAnimInternal() {
        animView?.let { av ->
            try {
                av.stopPlay()
            } catch (_: Exception) {
            }
            try {
                av.setAnimListener(null)
            } catch (_: Exception) {
            }
            try {
                removeView(av)
            } catch (_: Exception) {
            }
        }
        animView = null
    }

    private fun runOnUiThread(action: () -> Unit) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            action()
        } else {
            post(action)
        }
    }

    private fun resumeIfNeeded() {
        if (!playbackEnabled) {
            return
        }
        val url = boundUrl ?: return

        val pending = pendingPlayFile
        if (pending != null && pending.exists()) {
            pendingPlayFile = null
            playFile(pending, bindToken)
            return
        }

        val cached = cachedPlayFile
        if (cached != null && cached.exists()) {
            playFile(cached, bindToken)
            return
        }

        if (!(forceVap || PeerageVapHelper.shouldPlayVap(url))) {
            return
        }
        if (animView?.isRunning() == true) {
            return
        }
        // bind 已发起下载时不要取消重开，等 onSuccess（不可见会进 pending）
        if (downloadTask != null) {
            return
        }

        // 无缓存：补下播
        ensureAnimView()
        imageView.visibility = View.GONE
        val token = ++bindToken
        startDownloadAndPlay(url, token)
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        resumeIfNeeded()
    }

    override fun onDetachedFromWindow() {
        // 只停播，保留 boundUrl / forceVap / fallback / pendingPlayFile
        cancelDownloadTask()
        pausePlaybackKeepState()
        super.onDetachedFromWindow()
    }

    override fun onVideoConfigReady(config: AnimConfig): Boolean {
        if (!badgeMode) {
            return true
        }
        val token = bindToken
        val heightPx = SizeUtils.dp2px(BADGE_HEIGHT_DP)
        val widthPx = if (config.height > 0) {
            (heightPx * config.width / config.height.toFloat()).toInt().coerceAtLeast(heightPx)
        } else {
            SizeUtils.dp2px(BADGE_DEFAULT_WIDTH_DP)
        }
        runOnUiThread {
            if (!isAttachedToWindow || !badgeMode || token != bindToken) {
                return@runOnUiThread
            }
            val lp = layoutParams ?: return@runOnUiThread
            if (lp.width != widthPx || lp.height != heightPx) {
                lp.width = widthPx
                lp.height = heightPx
                layoutParams = lp
            }
        }
        return true
    }

    override fun onFailed(errorType: Int, errorMsg: String?) {
        val token = bindToken
        runOnUiThread {
            showFallbackOrEmptyIfCurrent(token)
        }
    }

    override fun onVideoStart() {}

    override fun onVideoRender(frameIndex: Int, config: AnimConfig?) {}

    override fun onVideoComplete() {}

    override fun onVideoDestroy() {}

    companion object {
        private const val BADGE_HEIGHT_DP = 20f
        private const val BADGE_DEFAULT_WIDTH_DP = 40f
    }
}
