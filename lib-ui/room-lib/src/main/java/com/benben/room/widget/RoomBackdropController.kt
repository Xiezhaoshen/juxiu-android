package com.benben.room.widget

import android.os.Looper
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import com.benben.room.R
import com.benben.widget.PeerageVapHelper
import com.blankj.utilcode.util.ThreadUtils
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.tencent.qgame.animplayer.AnimConfig
import com.tencent.qgame.animplayer.AnimView
import com.tencent.qgame.animplayer.inter.IAnimListener
import com.tencent.qgame.animplayer.util.ScaleType
import java.io.File

/**
 * 房间背景加载：静图走 Glide；`.mp4` / `.vap` 走 AnimView 静音循环。
 *
 * ViewPager / 生命周期：不可见时 [setPlaybackEnabled](false) 停播保状态，可见再恢复，
 * 避免多路 AnimView 抢解码器。回调可能在渲染线程，改 View 须回主线程。
 *
 * 静图 ↔ 动效切换：
 * - 早退仅当动效 [AnimView.isRunning]；禁止 `drawable != null` 早退
 * - 先升 [bindToken] 再 stop；stop 前 [AnimView.setAnimListener](null)，避免旧 onFailed 误伤
 * - 每次重绑销毁 AnimView（解码器异步释放）；动效 startPlay 经 post / 失败延迟重试
 */
class RoomBackdropController(
    private val imageView: ImageView,
    private val animContainer: FrameLayout,
) : IAnimListener {

    private var animView: AnimView? = null
    private var boundUrl: String? = null
    private var bindToken: Int = 0
    /** 当前这一次 startPlay 对应的 token；主动 stop 前置 -1，供 onFailed 识别误回调 */
    private var playingToken: Int = -1
    private var downloadTask: ThreadUtils.SimpleTask<File>? = null
    private var pendingPlayFile: File? = null
    private var cachedPlayFile: File? = null
    private var playbackEnabled: Boolean = true
    private var defaultResId: Int = R.mipmap.ic_default_room_bg
    private var pendingStartRunnable: Runnable? = null
    /** onFailed / startPlay 异常后的单次重建重试，避免解码器未释放完永久回落 */
    private var playRetryUsed: Boolean = false

    fun setDefaultRes(resId: Int) {
        defaultResId = resId
    }

    /**
     * Activity/页可见性：不可见停播，可见恢复。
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

    /**
     * @param backdropImg 静图；旧协议下也可能直接是 mp4/vap
     * @param backdropEffects 动效 URL（优先），与爵位 resolveBadgeUrl 同序
     */
    @JvmOverloads
    fun load(backdropImg: String?, backdropEffects: String? = null) {
        val img = backdropImg?.trim().orEmpty()
        val effects = backdropEffects?.trim().orEmpty()
        val url = PeerageVapHelper.resolveBadgeUrl(effects, img)?.trim().orEmpty()
        if (url.isEmpty()) {
            clearToDefault()
            return
        }

        val isVap = PeerageVapHelper.isVapUrl(url)
        if (url == boundUrl) {
            if (isVap) {
                // 仅「正在播」可早退；切静图后再切回同 URL 时 anim 已停，必须重播
                if (animView?.isRunning() == true && playbackEnabled) {
                    return
                }
            } else if (imageView.drawable != null) {
                return
            }
        }

        // 先作废旧回调，再 stop；stop 前摘 listener，避免旧 onFailed 清掉新绑定
        cancelDownloadTask()
        cancelPendingStart()
        val urlChanged = url != boundUrl
        val token = ++bindToken
        playingToken = -1
        playRetryUsed = false
        destroyAnimView()
        boundUrl = url
        if (urlChanged) {
            // 换 URL 后旧缓存文件不可复用（否则 A→静图→B 可能误播 A 的文件）
            cachedPlayFile = null
            pendingPlayFile = null
        }

        if (isVap) {
            pendingPlayFile = null
            // 有独立静图时先铺海报，否则默认图；动效就绪后盖住
            imageView.visibility = View.VISIBLE
            if (img.isNotEmpty() && !PeerageVapHelper.isVapUrl(img)) {
                Glide.with(imageView.context)
                    .load(img)
                    .placeholder(defaultResId)
                    .error(defaultResId)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(imageView)
            } else {
                imageView.setImageResource(defaultResId)
            }
            startDownloadAndPlay(url, token)
        } else {
            pendingPlayFile = null
            cachedPlayFile = null
            animContainer.visibility = View.GONE
            imageView.visibility = View.VISIBLE
            Glide.with(imageView.context)
                .load(url)
                .placeholder(defaultResId)
                .error(defaultResId)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .transition(DrawableTransitionOptions.withCrossFade(300))
                .into(imageView)
        }
    }

    fun clearToDefault() {
        cancelPendingStart()
        bindToken++
        playingToken = -1
        boundUrl = null
        pendingPlayFile = null
        cachedPlayFile = null
        playRetryUsed = false
        cancelDownloadTask()
        destroyAnimView()
        animContainer.visibility = View.GONE
        imageView.visibility = View.VISIBLE
        imageView.setImageResource(defaultResId)
    }

    fun release() {
        cancelPendingStart()
        bindToken++
        playingToken = -1
        boundUrl = null
        pendingPlayFile = null
        cachedPlayFile = null
        playRetryUsed = false
        cancelDownloadTask()
        destroyAnimView()
    }

    private fun startDownloadAndPlay(url: String, token: Int) {
        val task = object : ThreadUtils.SimpleTask<File>() {
            override fun doInBackground(): File {
                return PeerageVapHelper.downloadOrCache(url)
                    ?: throw IllegalStateException("room backdrop vap download failed")
            }

            override fun onSuccess(result: File) {
                if (token != bindToken) {
                    return
                }
                if (!result.exists() || result.length() <= 0) {
                    runOnUiThread { showStaticFallbackIfCurrent(token) }
                    return
                }
                cachedPlayFile = result
                if (!animContainer.isAttachedToWindow || !playbackEnabled) {
                    pendingPlayFile = result
                    return
                }
                runOnUiThread { playFile(result, token) }
            }

            override fun onFail(t: Throwable) {
                if (token != bindToken) {
                    return
                }
                runOnUiThread { showStaticFallbackIfCurrent(token) }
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
        if (!animContainer.isAttachedToWindow || !playbackEnabled) {
            pendingPlayFile = result
            return
        }
        animContainer.visibility = View.VISIBLE
        // 容器刚从 GONE 恢复 / 旧解码器异步释放时，立刻 startPlay 易失败；post 后再建播
        cancelPendingStart()
        val start = Runnable {
            if (token != bindToken || !playbackEnabled) {
                return@Runnable
            }
            tryStartPlay(result, token)
        }
        pendingStartRunnable = start
        animContainer.post(start)
    }

    private fun tryStartPlay(result: File, token: Int) {
        if (token != bindToken || !playbackEnabled) {
            return
        }
        val player = try {
            ensureAnimView()
        } catch (_: Exception) {
            schedulePlayRetryOrFallback(result, token)
            return
        }
        player.visibility = View.VISIBLE
        try {
            if (player.isRunning()) {
                playingToken = token
                return
            }
            playingToken = token
            player.startPlay(result)
        } catch (_: Exception) {
            schedulePlayRetryOrFallback(result, token)
        }
    }

    private fun schedulePlayRetryOrFallback(result: File, token: Int) {
        if (token != bindToken || !playbackEnabled) {
            return
        }
        if (playRetryUsed) {
            showStaticFallbackIfCurrent(token)
            return
        }
        playRetryUsed = true
        playingToken = -1
        destroyAnimView()
        val retry = Runnable {
            if (token != bindToken || !playbackEnabled) {
                return@Runnable
            }
            tryStartPlay(result, token)
        }
        pendingStartRunnable = retry
        // HardDecoder.destroyInner 异步；静→动紧挨切换时给解码器一点释放时间
        animContainer.postDelayed(retry, 120L)
    }

    private fun showStaticFallbackIfCurrent(token: Int) {
        if (token != bindToken) {
            return
        }
        if (!playbackEnabled) {
            return
        }
        showStaticFallback()
    }

    private fun showStaticFallback() {
        cancelPendingStart()
        playingToken = -1
        destroyAnimView()
        animContainer.visibility = View.GONE
        imageView.visibility = View.VISIBLE
        imageView.setImageResource(defaultResId)
    }

    private fun ensureAnimView(): AnimView {
        animView?.let { return it }
        val av = AnimView(animContainer.context).apply {
            setLoop(Int.MAX_VALUE)
            setMute(true)
            setScaleType(ScaleType.CENTER_CROP)
            setAnimListener(this@RoomBackdropController)
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }
        animView = av
        animContainer.addView(av)
        animContainer.visibility = View.VISIBLE
        return av
    }

    private fun destroyAnimView() {
        cancelPendingStart()
        playingToken = -1
        animView?.let { av ->
            // 必须先摘 listener，再 stop：stop/destroy 异步回调时读到 null 才不会误伤新绑定
            try {
                av.setAnimListener(null)
            } catch (_: Exception) {
            }
            try {
                av.stopPlay()
            } catch (_: Exception) {
            }
            try {
                animContainer.removeView(av)
            } catch (_: Exception) {
            }
        }
        animView = null
    }

    private fun cancelDownloadTask() {
        downloadTask?.cancel()
        downloadTask = null
    }

    private fun cancelPendingStart() {
        pendingStartRunnable?.let { animContainer.removeCallbacks(it) }
        pendingStartRunnable = null
    }

    private fun pausePlaybackKeepState() {
        val cached = cachedPlayFile ?: pendingPlayFile
        destroyAnimView()
        animContainer.visibility = View.GONE
        if (cached != null && cached.exists()) {
            pendingPlayFile = cached
        }
    }

    private fun resumeIfNeeded() {
        if (!playbackEnabled) {
            return
        }
        val url = boundUrl ?: return
        if (!PeerageVapHelper.isVapUrl(url)) {
            return
        }

        val pending = pendingPlayFile
        if (pending != null && pending.exists()) {
            pendingPlayFile = null
            playRetryUsed = false
            playFile(pending, bindToken)
            return
        }

        val cached = cachedPlayFile
        if (cached != null && cached.exists()) {
            playRetryUsed = false
            playFile(cached, bindToken)
            return
        }

        if (animView?.isRunning() == true) {
            return
        }
        if (downloadTask != null) {
            return
        }
        playRetryUsed = false
        startDownloadAndPlay(url, bindToken)
    }

    private fun runOnUiThread(action: () -> Unit) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            action()
        } else {
            animContainer.post(action)
        }
    }

    override fun onFailed(errorType: Int, errorMsg: String?) {
        // 在回调线程先拍快照：主动 destroy 已把 playingToken 置 -1，旧回调直接丢弃
        val token = playingToken
        if (token < 0) {
            return
        }
        runOnUiThread {
            if (token != bindToken || token != playingToken) {
                return@runOnUiThread
            }
            val file = cachedPlayFile
            if (file != null && file.exists()) {
                schedulePlayRetryOrFallback(file, token)
            } else {
                showStaticFallbackIfCurrent(token)
            }
        }
    }

    override fun onVideoConfigReady(config: AnimConfig): Boolean = true

    override fun onVideoStart() {
        // 真正开播后允许下一次失败走重试/回落
        playRetryUsed = false
    }

    override fun onVideoRender(frameIndex: Int, config: AnimConfig?) {
    }

    override fun onVideoComplete() {
    }

    override fun onVideoDestroy() {
    }
}
