package com.benben.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

/**
 * 渐变色圆环
 */
public class GradientRingView extends View {
    private Paint ringPaint;
    private Shader gradientShader;
    private float strokeWidth = 1f; // 圆环宽度

    public GradientRingView(Context context) {
        super(context);
        init(null);
    }

    public GradientRingView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(attrs);
    }

    public GradientRingView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        ringPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        ringPaint.setStyle(Paint.Style.STROKE);  // 设置为描边模式
        ringPaint.setStrokeWidth(strokeWidth);   // 设置圆环宽度
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);

        float centerX = w / 2f;
        float centerY = h / 2f;
        float radius = Math.min(w, h) / 2f;

        // 创建渐变
        gradientShader = new SweepGradient(
                centerX,
                centerY,
                new int[]{
                        Color.parseColor("#FF8484"),
                        Color.parseColor("#FF8484"),
                        Color.parseColor("#FF8484"),
                        Color.parseColor("#FF8484"),
                        Color.parseColor("#FF8484"),
                        Color.parseColor("#FF8484")   // 回到起始颜色，使渐变更平滑
                },
                new float[]{0f, 0.3f, 0.5F, 0.7f, 0.9F, 1f}
        );

        ringPaint.setShader(gradientShader);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;
        // 半径需要考虑描边宽度，否则可能会被裁切
        float radius = Math.min(getWidth(), getHeight()) / 2f - (strokeWidth / 2f);

        // 绘制渐变圆环
        canvas.drawCircle(centerX, centerY, radius, ringPaint);
    }

    // 设置圆环宽度
    public void setStrokeWidth(float width) {
        this.strokeWidth = width;
        ringPaint.setStrokeWidth(width);
        invalidate();
    }

    // 设置自定义渐变颜色
    public void setGradientColors(int... colors) {
        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;

        gradientShader = new SweepGradient(
                centerX,
                centerY,
                colors,
                null
        );

        ringPaint.setShader(gradientShader);
        invalidate();
    }
} 