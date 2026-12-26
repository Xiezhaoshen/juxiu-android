package com.benben.frame.base.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class PasswordDisplayView extends View {
    private Paint paint;
    private float boxWidth = 50f;
    private float boxHeight = 50f;
    private float boxMargin = 16f;
    private float boxStrokeWidth = 1f;
    private float cornerRadius = 8f;
    private float passwordDotRadius = 8f;

    private int passwordLength = 0;

    public PasswordDisplayView(Context context) {
        super(context);
        init();
    }

    public PasswordDisplayView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public PasswordDisplayView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(Color.parseColor("#CCCCCC"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(boxStrokeWidth);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float startX = (getWidth() - (boxWidth * 4 + boxMargin * 3)) / 2;

        // 绘制4个密码框
        for (int i = 0; i <= 3; i++) {
            float left = startX + i * (boxWidth + boxMargin);
            RectF rect = new RectF(left, 0f, left + boxWidth, boxHeight);

            // 绘制边框
            canvas.drawRoundRect(rect, cornerRadius, cornerRadius, paint);

            // 如果有输入密码，绘制圆点
            if (i < passwordLength) {
                paint.setStyle(Paint.Style.FILL);
                canvas.drawCircle(
                        left + boxWidth / 2,
                        boxHeight / 2,
                        passwordDotRadius,
                        paint
                );
                paint.setStyle(Paint.Style.STROKE);
            }
        }
    }

    public void setPasswordLength(int length) {
        this.passwordLength = length;
        invalidate();
    }
}