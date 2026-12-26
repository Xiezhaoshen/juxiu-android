package com.tencent.qgame.animplayer.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;

import com.tencent.qgame.animplayer.mix.Src;

/**
 * 覆盖开源 VAP 默认 BitmapUtil：融合文案由居中改为左对齐。
 * :lib-aars:vap 构建会剔除 aar 内同名 class，避免 Duplicate class。
 */
public final class BitmapUtil {
    public static final BitmapUtil INSTANCE = new BitmapUtil();

    private BitmapUtil() {
    }

    public final Bitmap createEmptyBitmap() {
        Bitmap bitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
        bitmap.eraseColor(Color.TRANSPARENT);
        return bitmap;
    }

    public final Bitmap createTxtBitmap(Src src) {
        int w = src.getW();
        int h = src.getH();
        Bitmap bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Rect rect = new Rect(0, 0, w, h);
        Rect bounds = new Rect();
        float sizeR = 0.8f;
        TextPaint paint = new TextPaint();
        paint.setTextSize(h * sizeR);
        // 开源默认 CENTER；业务要求左对齐
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        if (src.getStyle() == Src.Style.BOLD) {
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        }
        paint.setColor(src.getColor());
        String text = src.getTxt();
        if (text == null) {
            text = "";
        }
        while (sizeR > 0.1f) {
            paint.getTextBounds(text, 0, text.length(), bounds);
            if (bounds.width() <= rect.width()) {
                break;
            }
            sizeR -= 0.1f;
            paint.setTextSize(h * sizeR);
        }
        Paint.FontMetricsInt fontMetrics = paint.getFontMetricsInt();
        int top = fontMetrics.top;
        int bottom = fontMetrics.bottom;
        int baseline = rect.centerY() - top / 2 - bottom / 2;
        // 贴左绘制（略留 2% 边距，避免贴边裁切）
        float x = w * 0.02f;
        canvas.drawText(text, x, baseline, paint);
        return bitmap;
    }
}
