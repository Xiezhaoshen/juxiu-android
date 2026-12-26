package com.benben.room.utils

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.NinePatch
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.Rect
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.NinePatchDrawable
import kotlin.math.max
import kotlin.math.min

/**
 * 网络气泡图 → 九宫格拉伸背景。
 *
 * 支持三类资源：
 * 1. 编译后带 `npTc` 的 NinePatch（少见，COS 直传一般没有）
 * 2. **带 1px 黑边标记的源 .9.png**（推荐上传）：解析上下左右黑边 → 裁掉黑边 → 按标记拉伸/padding
 * 3. 普通 PNG：回退固定 CapInsets（兔子气泡默认值）
 *
 * 固定回退（无黑边时）：
 * ```
 * stretch(px): left=54, top=32, right=56, bottom=16
 * padding(dp): left=16, top=14, right=22, bottom=14
 * ```
 */
object NinePatchDrawableFactory {

    /** 左边不拉伸宽度（原图像素）：避开左上兔子 */
    const val STRETCH_LEFT = 54
    /** 上边不拉伸高度：避开顶部趴兔与上圆角 */
    const val STRETCH_TOP = 32
    /** 右边不拉伸宽度：避开右下站兔与桃心饰 */
    const val STRETCH_RIGHT = 56
    /** 下边不拉伸高度：保留底圆角与兔脚 */
    const val STRETCH_BOTTOM = 16

    /** 文案相对气泡的内边距（dp）；无 .9 content 标记时使用 */
    const val PADDING_LEFT_DP = 16
    const val PADDING_TOP_DP = 14
    const val PADDING_RIGHT_DP = 22
    const val PADDING_BOTTOM_DP = 14

    /**
     * 公屏气泡：优先解析源 .9 黑边 / npTc，否则固定 stretch。
     */
    @JvmStatic
    fun create(resources: Resources, bitmap: Bitmap): Drawable {
        return createBubbleBackgroundMeta(resources, bitmap).drawable
    }

    @JvmStatic
    fun createBubbleBackground(resources: Resources, bitmap: Bitmap): Drawable {
        return createBubbleBackgroundMeta(resources, bitmap).drawable
    }

    /**
     * 创建背景，并给出亮暗（用于黑/白字）。亮度采样使用裁黑边后的内容区。
     */
    @JvmStatic
    fun createBubbleBackgroundMeta(resources: Resources, bitmap: Bitmap): BubbleBackgroundMeta {
        // 1) 已编译 NinePatch chunk
        val chunk = bitmap.ninePatchChunk
        if (chunk != null && NinePatch.isNinePatchChunk(chunk)) {
            val drawable = NinePatchDrawable(resources, bitmap, chunk, null, null)
            return BubbleBackgroundMeta(drawable, isLightRegion(bitmap, 0, 0, 0, 0))
        }

        // 2) 源 .9.png：四边 1px 黑线标记
        val sourceNine = parseSourceNinePatch(bitmap)
        if (sourceNine != null) {
            val drawable = CapInsetsDrawable(
                sourceNine.content,
                sourceNine.stretchLeft,
                sourceNine.stretchTop,
                sourceNine.stretchRight,
                sourceNine.stretchBottom,
                sourceNine.contentPadding
            )
            val light = isLightRegion(
                sourceNine.content,
                sourceNine.stretchLeft,
                sourceNine.stretchTop,
                sourceNine.stretchRight,
                sourceNine.stretchBottom
            )
            return BubbleBackgroundMeta(drawable, light)
        }

        // 3) 普通 PNG：固定 CapInsets
        val insets = clampStretch(
            bitmap.width,
            bitmap.height,
            STRETCH_LEFT,
            STRETCH_TOP,
            STRETCH_RIGHT,
            STRETCH_BOTTOM
        )
        val left = insets[0]
        val top = insets[1]
        val right = insets[2]
        val bottom = insets[3]
        val drawable = if (left + right >= bitmap.width || top + bottom >= bitmap.height) {
            BitmapDrawable(resources, bitmap)
        } else {
            CapInsetsDrawable(bitmap, left, top, right, bottom, Rect())
        }
        return BubbleBackgroundMeta(
            drawable,
            isLightRegion(bitmap, left, top, right, bottom)
        )
    }

    /**
     * 采样气泡文字区域平均亮度，亮底返回 true（宜用黑字）。
     * 若已走 [createBubbleBackgroundMeta]，优先用其 [BubbleBackgroundMeta.isLight]。
     */
    @JvmStatic
    fun isLightBubbleBitmap(bitmap: Bitmap): Boolean {
        val sourceNine = parseSourceNinePatch(bitmap)
        if (sourceNine != null) {
            return isLightRegion(
                sourceNine.content,
                sourceNine.stretchLeft,
                sourceNine.stretchTop,
                sourceNine.stretchRight,
                sourceNine.stretchBottom
            )
        }
        val insets = clampStretch(
            bitmap.width,
            bitmap.height,
            STRETCH_LEFT,
            STRETCH_TOP,
            STRETCH_RIGHT,
            STRETCH_BOTTOM
        )
        return isLightRegion(bitmap, insets[0], insets[1], insets[2], insets[3])
    }

    /**
     * 解析带 1px 黑边的源 .9.png。
     * top/left = 拉伸区；bottom/right = 内容 padding（可选）。
     */
    private fun parseSourceNinePatch(bitmap: Bitmap): SourceNinePatch? {
        val w = bitmap.width
        val h = bitmap.height
        if (w < 3 || h < 3) {
            return null
        }
        // 四角必须透明（标准 .9）
        if (!isTransparent(bitmap.getPixel(0, 0))
            || !isTransparent(bitmap.getPixel(w - 1, 0))
            || !isTransparent(bitmap.getPixel(0, h - 1))
            || !isTransparent(bitmap.getPixel(w - 1, h - 1))
        ) {
            return null
        }
        val topSpan = blackSpanOnRow(bitmap, 0, 1, w - 1)
        val leftSpan = blackSpanOnColumn(bitmap, 0, 1, h - 1)
        if (topSpan == null || leftSpan == null) {
            return null
        }

        val contentW = w - 2
        val contentH = h - 2
        val stretchLeft = (topSpan.first - 1).coerceAtLeast(0)
        val stretchRight = (contentW - 1 - (topSpan.second - 1)).coerceAtLeast(0)
        val stretchTop = (leftSpan.first - 1).coerceAtLeast(0)
        val stretchBottom = (contentH - 1 - (leftSpan.second - 1)).coerceAtLeast(0)
        if (stretchLeft + stretchRight >= contentW || stretchTop + stretchBottom >= contentH) {
            return null
        }

        val padding = Rect()
        val bottomSpan = blackSpanOnRow(bitmap, h - 1, 1, w - 1)
        if (bottomSpan != null) {
            padding.left = (bottomSpan.first - 1).coerceAtLeast(0)
            padding.right = (contentW - 1 - (bottomSpan.second - 1)).coerceAtLeast(0)
        }
        val rightSpan = blackSpanOnColumn(bitmap, w - 1, 1, h - 1)
        if (rightSpan != null) {
            padding.top = (rightSpan.first - 1).coerceAtLeast(0)
            padding.bottom = (contentH - 1 - (rightSpan.second - 1)).coerceAtLeast(0)
        }

        val content = Bitmap.createBitmap(bitmap, 1, 1, contentW, contentH)
        val clamped = clampStretch(
            contentW,
            contentH,
            stretchLeft,
            stretchTop,
            stretchRight,
            stretchBottom
        )
        return SourceNinePatch(
            content = content,
            stretchLeft = clamped[0],
            stretchTop = clamped[1],
            stretchRight = clamped[2],
            stretchBottom = clamped[3],
            contentPadding = padding
        )
    }

    private fun blackSpanOnRow(bitmap: Bitmap, y: Int, fromX: Int, toXExclusive: Int): Pair<Int, Int>? {
        var start = -1
        var end = -1
        for (x in fromX until toXExclusive) {
            if (isPatchMarker(bitmap.getPixel(x, y))) {
                if (start < 0) start = x
                end = x
            }
        }
        return if (start >= 0 && end >= start) start to end else null
    }

    private fun blackSpanOnColumn(bitmap: Bitmap, x: Int, fromY: Int, toYExclusive: Int): Pair<Int, Int>? {
        var start = -1
        var end = -1
        for (y in fromY until toYExclusive) {
            if (isPatchMarker(bitmap.getPixel(x, y))) {
                if (start < 0) start = y
                end = y
            }
        }
        return if (start >= 0 && end >= start) start to end else null
    }

    private fun isPatchMarker(color: Int): Boolean {
        return Color.alpha(color) > 200
                && Color.red(color) < 20
                && Color.green(color) < 20
                && Color.blue(color) < 20
    }

    private fun isTransparent(color: Int): Boolean = Color.alpha(color) < 16

    private fun isLightRegion(
        bitmap: Bitmap,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int
    ): Boolean {
        val width = bitmap.width
        val height = bitmap.height
        if (width <= 0 || height <= 0) {
            return false
        }
        val x0 = left.coerceIn(0, width - 1)
        val y0 = top.coerceIn(0, height - 1)
        val x1 = (width - right).coerceIn(x0 + 1, width)
        val y1 = (height - bottom).coerceIn(y0 + 1, height)
        val step = max(1, min(x1 - x0, y1 - y0) / 24)
        var sum = 0.0
        var count = 0
        var y = y0
        while (y < y1) {
            var x = x0
            while (x < x1) {
                val pixel = bitmap.getPixel(x, y)
                if (Color.alpha(pixel) >= 128) {
                    val r = Color.red(pixel) / 255.0
                    val g = Color.green(pixel) / 255.0
                    val b = Color.blue(pixel) / 255.0
                    sum += 0.2126 * r + 0.7152 * g + 0.0722 * b
                    count++
                }
                x += step
            }
            y += step
        }
        if (count == 0) {
            return false
        }
        return sum / count >= 0.55
    }

    /**
     * 图比保护边小时等比缩小 stretch，保证中间至少 1px 可拉。
     */
    private fun clampStretch(
        width: Int,
        height: Int,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int
    ): IntArray {
        if (width < 3 || height < 3) {
            return intArrayOf(0, 0, 0, 0)
        }
        var l = left.coerceAtLeast(0)
        var r = right.coerceAtLeast(0)
        var t = top.coerceAtLeast(0)
        var b = bottom.coerceAtLeast(0)
        if (l + r >= width) {
            val scale = (width - 1).toFloat() / (l + r).toFloat()
            l = (l * scale).toInt().coerceAtLeast(0)
            r = (width - 1 - l).coerceAtLeast(0)
        }
        if (t + b >= height) {
            val scale = (height - 1).toFloat() / (t + b).toFloat()
            t = (t * scale).toInt().coerceAtLeast(0)
            b = (height - 1 - t).coerceAtLeast(0)
        }
        return intArrayOf(l, t, r, b)
    }

    class BubbleBackgroundMeta(
        @JvmField val drawable: Drawable,
        @JvmField val isLight: Boolean
    )

    private class SourceNinePatch(
        val content: Bitmap,
        val stretchLeft: Int,
        val stretchTop: Int,
        val stretchRight: Int,
        val stretchBottom: Int,
        val contentPadding: Rect
    )

    /**
     * 按 capInsets 九宫格绘制：四角不缩放，四边单向拉，中心双向拉。
     */
    private class CapInsetsDrawable(
        private val bitmap: Bitmap,
        private val insetLeft: Int,
        private val insetTop: Int,
        private val insetRight: Int,
        private val insetBottom: Int,
        private val contentPadding: Rect
    ) : Drawable() {

        private val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        private val src = Rect()
        private val dst = Rect()

        override fun draw(canvas: Canvas) {
            val bounds = bounds
            val bw = bitmap.width
            val bh = bitmap.height
            val dw = bounds.width()
            val dh = bounds.height()
            if (bw <= 0 || bh <= 0 || dw <= 0 || dh <= 0) return

            val left = insetLeft.coerceAtMost(bw)
            val top = insetTop.coerceAtMost(bh)
            val right = insetRight.coerceAtMost(bw - left)
            val bottom = insetBottom.coerceAtMost(bh - top)
            val centerW = bw - left - right
            val centerH = bh - top - bottom
            if (centerW <= 0 || centerH <= 0) {
                src.set(0, 0, bw, bh)
                dst.set(bounds)
                canvas.drawBitmap(bitmap, src, dst, paint)
                return
            }

            val dstCenterW = (dw - left - right).coerceAtLeast(0)
            val dstCenterH = (dh - top - bottom).coerceAtLeast(0)
            val x0 = bounds.left
            val y0 = bounds.top
            val x1 = x0 + left
            val x2 = x1 + dstCenterW
            val y1 = y0 + top
            val y2 = y1 + dstCenterH

            blit(canvas, 0, 0, left, top, x0, y0, left, top)
            blit(canvas, left, 0, centerW, top, x1, y0, dstCenterW, top)
            blit(canvas, left + centerW, 0, right, top, x2, y0, right, top)
            blit(canvas, 0, top, left, centerH, x0, y1, left, dstCenterH)
            blit(canvas, left, top, centerW, centerH, x1, y1, dstCenterW, dstCenterH)
            blit(canvas, left + centerW, top, right, centerH, x2, y1, right, dstCenterH)
            blit(canvas, 0, top + centerH, left, bottom, x0, y2, left, bottom)
            blit(canvas, left, top + centerH, centerW, bottom, x1, y2, dstCenterW, bottom)
            blit(canvas, left + centerW, top + centerH, right, bottom, x2, y2, right, bottom)
        }

        private fun blit(
            canvas: Canvas,
            sx: Int, sy: Int, sw: Int, sh: Int,
            dx: Int, dy: Int, dw: Int, dh: Int
        ) {
            if (sw <= 0 || sh <= 0 || dw <= 0 || dh <= 0) return
            src.set(sx, sy, sx + sw, sy + sh)
            dst.set(dx, dy, dx + dw, dy + dh)
            canvas.drawBitmap(bitmap, src, dst, paint)
        }

        override fun getPadding(padding: Rect): Boolean {
            padding.set(contentPadding)
            return !contentPadding.isEmpty
        }

        override fun setAlpha(alpha: Int) {
            paint.alpha = alpha
        }

        override fun setColorFilter(colorFilter: ColorFilter?) {
            paint.colorFilter = colorFilter
        }

        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSLUCENT

        override fun getIntrinsicWidth(): Int = bitmap.width

        override fun getIntrinsicHeight(): Int = bitmap.height
    }
}
