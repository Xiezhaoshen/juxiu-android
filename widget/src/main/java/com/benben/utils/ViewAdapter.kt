@file:JvmName("ImageBindingAdapters")

package com.benben.utils  // 请根据实际包名修改

import android.graphics.drawable.Drawable
import android.os.SystemClock
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.DrawableRes
import androidx.databinding.BindingAdapter
import com.bumptech.glide.Glide
import com.bumptech.glide.RequestBuilder
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

/**
 * DataBinding + Glide 图片加载工具类
 *
 * 核心设计：
 * - XML 端：通过 @BindingAdapter 提供声明式属性绑定
 * - 代码端：通过扩展函数 + 高阶函数 (RequestBuilder.() -> RequestBuilder) 实现灵活配置
 */

// ==================== 1. DataBinding XML 属性 ====================

/**
 * 基础 URL 绑定
 * 用法: app:imageUrl="@{viewModel.avatar}"
 */
@BindingAdapter("imageUrl")
fun ImageView.setImageUrl(url: String?) {
    loadImage(url)
}

/**
 * 带 Drawable 占位图
 * 用法: app:imageUrl="@{url}" app:placeholder="@{@drawable/ic_placeholder}"
 */
@BindingAdapter("imageUrl", "placeholder", requireAll = false)
fun ImageView.setImageUrl(url: String?, placeholder: Drawable?) {
    loadImage(url) {
        placeholder?.let { placeholder(it) }
        this
    }
}

/**
 * 带资源 ID 占位图
 * 用法: app:imageUrl="@{url}" app:placeholderRes="@{R.drawable.ic_placeholder}"
 */
@BindingAdapter("imageUrl", "placeholderRes", requireAll = false)
fun ImageView.setImageUrlRes(url: String?, @DrawableRes placeholderRes: Int) {
    loadImage(url) {
        if (placeholderRes != 0) placeholder(placeholderRes)
        this
    }
}

/**
 * 圆形裁剪
 * 用法: app:imageUrl="@{url}" app:isCircle="@{true}"
 */
@BindingAdapter("imageUrl", "isCircle", requireAll = true)
fun ImageView.setCircleImage(url: String?, isCircle: Boolean) {
    loadImage(url) {
        if (isCircle) circleCrop()
        this
    }
}

/**
 * 圆角裁剪
 * 用法: app:imageUrl="@{url}" app:cornerRadius="@{8}"
 */
@BindingAdapter("imageUrl", "cornerRadius", requireAll = true)
fun ImageView.setRoundedImage(url: String?, cornerRadius: Float) {
    loadImage(url) {
        if (cornerRadius > 0) transform(RoundedCorners(cornerRadius.toInt()))
        this
    }
}

// ==================== 2. Kotlin 高级函数扩展 ====================

/**
 * 核心加载函数
 *
 * @param url 图片地址
 * @param config 高阶函数，在 [RequestBuilder] 作用域内自由配置 Glide 参数
 *
 * 使用示例：
 * imageView.loadImage(url) {
 *     placeholder(R.drawable.placeholder)
 *     error(R.drawable.error)
 *     circleCrop()
 * }
 */
inline fun ImageView.loadImage(
    url: String?,
    crossinline config: RequestBuilder<Drawable>.() -> RequestBuilder<Drawable> = { this }
) {
    if (url.isNullOrBlank()) return

    Glide.with(this)
        .load(url)
        .config()
        .into(this)
}

/**
 * 带占位图/错误图的快捷加载
 *
 * @param url 图片地址
 * @param placeholder 占位图资源 ID
 * @param error 错误图资源 ID
 * @param config 额外配置（圆角、动画等）
 *
 * 使用示例：
 * imageView.loadImage(url, R.drawable.placeholder, R.drawable.error) {
 *     transform(RoundedCorners(12))
 * }
 */
inline fun ImageView.loadImage(
    url: String?,
    @DrawableRes placeholder: Int = 0,
    @DrawableRes error: Int = 0,
    crossinline config: RequestBuilder<Drawable>.() -> RequestBuilder<Drawable> = { this }
) {
    if (url.isNullOrBlank()) {
        if (placeholder != 0) setImageResource(placeholder)
        return
    }

    var builder = Glide.with(this).load(url)
    if (placeholder != 0) builder = builder.placeholder(placeholder)
    if (error != 0) builder = builder.error(error)

    builder.config().into(this)
}

/**
 * 加载圆形图片（代码端快捷方式）
 */
fun ImageView.loadCircleImage(
    url: String?,
    @DrawableRes placeholder: Int = 0,
    @DrawableRes error: Int = 0
) {
    loadImage(url, placeholder, error) {
        circleCrop()
    }
}

/**
 * 加载圆角图片（代码端快捷方式）
 */
fun ImageView.loadRoundedImage(
    url: String?,
    radius: Int,
    @DrawableRes placeholder: Int = 0,
    @DrawableRes error: Int = 0
) {
    loadImage(url, placeholder, error) {
        transform(RoundedCorners(radius))
    }
}

// ==================== 3. TextView 倒计时扩展 ====================

/**
 * TextView 倒计时扩展函数
 *
 * @param totalSeconds 总倒计时秒数
 * @param onTick 每秒回调 (剩余秒数, 格式化的时间字符串)
 * @param onFinish 倒计时结束回调
 * @param format 时间格式化方式，默认 "HH:mm:ss"
 *               支持格式："HH:mm:ss"、"mm:ss"、"ss"
 *
 * 使用示例：
 * textView.startCountDown(3600) { seconds, formatted ->
 *     textView.text = "剩余时间：$formatted"
 * } {
 *     textView.text = "倒计时结束"
 * }
 */
fun TextView.startCountDown(
    totalSeconds: Int,
    format: String = "HH:mm:ss",
    onTick: (remainingSeconds: Int, formattedTime: String) -> Unit,
    onFinish: () -> Unit
) {
    // 取消之前的倒计时
    this.tag?.let {
        if (it is Job) it.cancel()
    }

    // 以绝对截止时间驱动，避免 delay(1000) 逐秒累积漂移
    val endAtMs = SystemClock.elapsedRealtime() + totalSeconds * 1000L
    val job = CoroutineScope(Dispatchers.Main).launch {
        while (isActive) {
            val remainMs = endAtMs - SystemClock.elapsedRealtime()
            val remaining = ((remainMs + 999) / 1000).toInt().coerceAtLeast(0)
            val formatted = formatTime(remaining, format)
            onTick(remaining, formatted)
            if (remaining <= 0) break
            delay(remainMs.coerceIn(1L, 1000L))
        }
        // 被 cancel 时不回调 onFinish，避免阶段切换误触发「倒计时结束」
        if (isActive) {
            onFinish()
        }
    }

    // 保存 Job 以便取消
    this.tag = job
}

/**
 * 取消 TextView 的倒计时
 */
fun TextView.cancelCountDown() {
    this.tag?.let {
        if (it is Job) it.cancel()
    }
    this.tag = null
}

/**
 * 格式化时间
 */
private fun formatTime(seconds: Int, format: String): String {
    val hours = seconds / 3600
    val minutes = (seconds % 3600) / 60
    val secs = seconds % 60

    return when (format) {
        "HH:mm:ss" -> String.format("%02d:%02d:%02d", hours, minutes, secs)
        "mm:ss" -> String.format("%02d:%02d", minutes, secs)
        "ss" -> seconds.toString()
        else -> String.format("%02d:%02d:%02d", hours, minutes, secs)
    }
}

/**
 * 倒计时高级函数版本（支持更多配置）
 *
 * @param totalSeconds 总倒计时秒数
 * @param interval 倒计时间隔（毫秒），默认 1000ms
 * @param format 时间格式化方式
 * @param onStart 倒计时开始回调
 * @param onTick 每秒回调
 * @param onFinish 倒计时结束回调
 * @param onCancel 倒计时取消回调
 *
 * 使用示例：
 * textView.countDown(3600) {
 *     onStart { textView.isEnabled = false }
 *     onTick { seconds, formatted ->
 *         textView.text = formatted
 *     }
 *     onFinish {
 *         textView.text = "重新获取"
 *         textView.isEnabled = true
 *     }
 * }
 */
fun TextView.countDown(
    totalSeconds: Int,
    interval: Long = 1000L,
    format: String = "HH:mm:ss",
    config: CountDownConfig.() -> Unit
) {
    // 取消之前的倒计时
    this.tag?.let {
        if (it is Job) it.cancel()
    }

    val configObj = CountDownConfig().apply(config)

    configObj.onStart?.invoke()

    val job = CoroutineScope(Dispatchers.Main).launch {
        var remaining = totalSeconds
        while (remaining >= 0) {
            val formatted = formatTime(remaining, format)
            configObj.onTick?.invoke(remaining, formatted)
            if (remaining == 0) break
            delay(interval)
            remaining--
        }
        configObj.onFinish?.invoke()
    }

    // 保存 Job 以便取消
    this.tag = job

    // 监听取消
    job.invokeOnCompletion { throwable ->
        if (throwable is CancellationException) {
            configObj.onCancel?.invoke()
        }
    }
}

/**
 * 倒计时配置类（高阶函数配置类）
 */
class CountDownConfig {
    var onStart: (() -> Unit)? = null
    var onTick: ((remainingSeconds: Int, formattedTime: String) -> Unit)? = null
    var onFinish: (() -> Unit)? = null
    var onCancel: (() -> Unit)? = null
}
private fun String.isUrl(): Boolean {
    return this.startsWith("http")
}
