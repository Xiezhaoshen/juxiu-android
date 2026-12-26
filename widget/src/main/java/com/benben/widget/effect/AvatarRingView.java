package com.benben.widget.effect;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

/**
 * 头像光环 · 单圈透明呼吸
 *
 * 只有一圈细环，透明度按 sin 波缓慢明暗变化。
 * 不扩张半径（避免出现多圈重影），不画旋转光弧。
 *
 * 性能：
 * - 只在 onDraw 里做三角函数与 drawArc，无对象分配
 * - postInvalidateOnAnimation 跟随屏幕刷新率
 * - 不可见 / detach 时停止重绘
 *
 * 用法：放在头像 ImageView 之下的同尺寸容器里即可。
 */
public class AvatarRingView extends View {

    /** 主色（薄荷） */
    private int accent = Color.parseColor("#5EE7AE");

    /** 呼吸周期（秒） */
    private float breathPeriodSec = 3.2f;

    private final Paint ringPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF oval = new RectF();

    private boolean animating = false;
    private long startMs = 0L;

    public AvatarRingView(Context context) {
        super(context);
        init();
    }

    public AvatarRingView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public AvatarRingView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        ringPaint.setStyle(Paint.Style.STROKE);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
    }

    /** 设置主色，默认薄荷 */
    public void setAccentColor(int color) {
        this.accent = color;
        invalidate();
    }

    /** 调整呼吸快慢，周期单位秒 */
    public void setBreathPeriod(float sec) {
        this.breathPeriodSec = Math.max(0.6f, sec);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) {
            return;
        }

        long now = android.os.SystemClock.uptimeMillis();
        if (startMs == 0L) {
            startMs = now;
        }
        float t = (now - startMs) / 1000f;

        float cx = w / 2f;
        float cy = h / 2f;

        // 基准半径：留出描边与光晕的空间
        float baseRadius = Math.min(w, h) / 2f - dp(6f);
        if (baseRadius <= 0) {
            return;
        }

        // ── 单圈光环：只做透明度呼吸，半径固定 ──
        float breathPhase = (float) (t * Math.PI * 2 / breathPeriodSec);
        float breath = 0.5f + 0.5f * (float) Math.sin(breathPhase);  // 0~1

        oval.set(cx - baseRadius, cy - baseRadius, cx + baseRadius, cy + baseRadius);
        ringPaint.setStrokeWidth(dp(1.6f));
        // 呼吸幅度 55 ~ 235，明暗对比明显
        ringPaint.setColor(withAlpha(accent, (int) (55 + breath * 180)));
        canvas.drawArc(oval, 0f, 360f, false, ringPaint);

        if (animating) {
            postInvalidateOnAnimation();
        }
    }

    private static int withAlpha(int color, int alpha) {
        return Color.argb(
                Math.max(0, Math.min(255, alpha)),
                Color.red(color),
                Color.green(color),
                Color.blue(color));
    }

    private float dp(float v) {
        return v * getResources().getDisplayMetrics().density;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        resume();
    }

    @Override
    protected void onDetachedFromWindow() {
        pause();
        super.onDetachedFromWindow();
    }

    @Override
    protected void onVisibilityChanged(View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == VISIBLE) {
            resume();
        } else {
            pause();
        }
    }

    public void resume() {
        if (animating) {
            return;
        }
        animating = true;
        startMs = 0L;
        postInvalidateOnAnimation();
    }

    public void pause() {
        animating = false;
    }
}
