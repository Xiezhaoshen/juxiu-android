package com.benben.widget.starfield;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 深空星轨 · 闪烁星空
 *
 * 性能设计：
 * - 星点坐标 / 半径在 onSizeChanged 时一次性算好，onDraw 只做 alpha 插值
 * - 分层绘制：微星 / 中星 / 亮星三层，不同基础亮度与闪烁周期
 * - 亮星额外画低 alpha 大圆做柔光，不用 BlurMaskFilter（省 GPU）
 * - postInvalidateOnAnimation 跟随屏幕刷新率，天然 60/90/120Hz 自适应
 * - 页面不可见或滑出屏幕时停止重绘，避免后台耗电
 *
 * 布局用法（放在内容层之下）：
 *   <com.benben.widget.starfield.StarfieldView
 *       android:id="@+id/starfield"
 *       android:layout_width="match_parent"
 *       android:layout_height="match_parent" />
 */
public class StarfieldView extends View {

    /** 每百万平方像素的星星基数 */
    private static final float DENSITY_BASE = 130f;

    /** 闪烁速度倍率，越大越快 */
    private static final float TWINKLE_SPEED = 1.0f;

    /** 流星：最大同时存在数量 */
    private static final int METEOR_MAX = 2;

    /** 流星：两次出现的最小 / 最大间隔（毫秒） */
    private static final long METEOR_GAP_MIN_MS = 1400L;
    private static final long METEOR_GAP_MAX_MS = 3800L;

    /** 是否允许缓慢漂移 */
    private boolean driftEnabled = true;

    /** 是否显示流星 */
    private boolean meteorEnabled = true;

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint meteorPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final List<Star> stars = new ArrayList<>();
    private final List<Meteor> meteors = new ArrayList<>();
    private final Random random = new Random(20261210L);

    private boolean animating = false;
    private long startNs = 0L;
    private long nextMeteorAtMs = 0L;

    public StarfieldView(Context context) {
        super(context);
        init();
    }

    public StarfieldView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public StarfieldView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.WHITE);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
        // 首次流星在 1.5~4 秒后出现，避免一进页面就扎堆
        nextMeteorAtMs = android.os.SystemClock.uptimeMillis() + 1500L + (long) (random.nextFloat() * 2500L);
    }

    /** 关闭缓慢漂移 */
    public void setDriftEnabled(boolean enabled) {
        this.driftEnabled = enabled;
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        buildStars(w, h);
    }

    private void buildStars(int w, int h) {
        stars.clear();
        if (w <= 0 || h <= 0) {
            return;
        }
        float areaMillion = (w * (float) h) / 1_000_000f;
        int total = Math.max(60, Math.round(DENSITY_BASE * areaMillion));

        int nTiny = Math.round(total * 0.68f);
        int nMid = Math.round(total * 0.22f);
        int nBright = Math.max(6, total - nTiny - nMid);

        for (int i = 0; i < nTiny; i++) {
            stars.add(newStar(w, h, 0, 0.50f + random.nextFloat() * 0.45f));
        }
        for (int i = 0; i < nMid; i++) {
            stars.add(newStar(w, h, 1, 0.72f + random.nextFloat() * 0.35f));
        }
        for (int i = 0; i < nBright; i++) {
            stars.add(newStar(w, h, 2, 0.88f + random.nextFloat() * 0.25f));
        }
        startNs = 0L;
    }

    private Star newStar(int w, int h, int layer, float peakAlpha) {
        Star s = new Star();
        s.x = random.nextFloat() * w;
        s.y = random.nextFloat() * h;
        s.layer = layer;

        if (layer == 0) {
            s.radius = 0.7f + random.nextFloat() * 0.5f;
            s.period = 2.6f + random.nextFloat() * 3.4f;
        } else if (layer == 1) {
            s.radius = 1.2f + random.nextFloat() * 0.7f;
            s.period = 3.2f + random.nextFloat() * 3.8f;
        } else {
            s.radius = 1.8f + random.nextFloat() * 1.0f;
            s.period = 4.0f + random.nextFloat() * 4.5f;
        }

        s.peakAlpha = peakAlpha;
        s.phase = random.nextFloat() * (float) (Math.PI * 2);

        // 星点配色：黄 / 黄绿 / 薄荷绿 三色随机，呼应底栏渐变
        float pick = random.nextFloat();
        if (pick < 0.30f) {
            // 高亮黄
            s.r = 250;
            s.g = 235;
            s.b = 41;
        } else if (pick < 0.62f) {
            // 黄绿
            s.r = 210;
            s.g = 240;
            s.b = 107;
        } else {
            // 薄荷绿
            s.r = 160;
            s.g = 255;
            s.b = 205;
        }

        if (driftEnabled) {
            s.driftX = (random.nextFloat() - 0.5f) * 1.5f;
            s.driftY = (random.nextFloat() - 0.5f) * 1.0f;
        }
        return s;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0 || stars.isEmpty()) {
            return;
        }

        long now = android.os.SystemClock.uptimeMillis();
        if (startNs == 0L) {
            startNs = now;
        }
        float t = (now - startNs) / 1000f;

        for (int i = 0, n = stars.size(); i < n; i++) {
            Star s = stars.get(i);

            float wave = (float) Math.sin(
                    t * TWINKLE_SPEED * (float) (Math.PI * 2) / s.period + s.phase);
            float factor = 0.38f + 0.62f * (wave * 0.5f + 0.5f);
            int alpha = (int) (255 * s.peakAlpha * factor);
            if (alpha <= 2) {
                continue;
            }

            float x = s.x;
            float y = s.y;
            if (driftEnabled) {
                x += s.driftX * t;
                y += s.driftY * t;
                if (x < -10) {
                    x += w + 20;
                } else if (x > w + 10) {
                    x -= w + 20;
                }
                if (y < -10) {
                    y += h + 20;
                } else if (y > h + 10) {
                    y -= h + 20;
                }
            }

            if (s.layer == 2) {
                paint.setColor(Color.rgb(s.r, s.g, s.b));
                paint.setAlpha(alpha / 7);
                canvas.drawCircle(x, y, s.radius * 3.4f, paint);
                paint.setAlpha(alpha / 4);
                canvas.drawCircle(x, y, s.radius * 2.0f, paint);
            }

            paint.setColor(Color.rgb(s.r, s.g, s.b));
            paint.setAlpha(alpha);
            canvas.drawCircle(x, y, s.radius, paint);
        }

        paint.setAlpha(255);

        // ── 流星 ──
        if (meteorEnabled) {
            updateMeteors(now, w, h, t);
            drawMeteors(canvas);
        }

        if (animating) {
            postInvalidateOnAnimation();
        }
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

    /** 页面恢复时调用 */
    public void resume() {
        if (animating) {
            return;
        }
        animating = true;
        startNs = 0L;
        nextMeteorAtMs = android.os.SystemClock.uptimeMillis() + 1200L;
        postInvalidateOnAnimation();
    }

    /** 页面暂停时调用（有 Fragment 的页面建议在 onPause 里调） */
    public void pause() {
        animating = false;
    }

    // ─────────────────────────── 流星 ───────────────────────────

    /** 生成 / 推进 / 回收流星 */
    private void updateMeteors(long nowMs, int w, int h, float t) {
        // 到期生成新流星
        if (nowMs >= nextMeteorAtMs) {
            if (meteors.size() < METEOR_MAX) {
                meteors.add(newMeteor(w, h, nowMs));
            }
            long gap = METEOR_GAP_MIN_MS
                    + (long) (random.nextFloat() * (METEOR_GAP_MAX_MS - METEOR_GAP_MIN_MS));
            nextMeteorAtMs = nowMs + gap;
        }

        // 回收已结束的
        for (int i = meteors.size() - 1; i >= 0; i--) {
            if (meteors.get(i).isFinished(nowMs)) {
                meteors.remove(i);
            }
        }
    }

    private Meteor newMeteor(int w, int h, long nowMs) {
        Meteor m = new Meteor();

        // 起点：覆盖整个屏幕（含屏幕外侧），保证上下半屏都有流星
        // x 从 10% 到 120%（允许从右边缘外进入）
        // y 从 -10% 到 95%（允许从顶部外进入，也能落在底部区域）
        m.startX = w * (0.10f + random.nextFloat() * 1.10f);
        m.startY = -h * 0.10f + random.nextFloat() * h * 1.05f;

        // 方向：从右上飘向左下（屏幕坐标 x 向右、y 向下）
        // 角度 130°~150° => dirX<0（向左）、dirY>0（向下）
        float angleDeg = 130f + random.nextFloat() * 20f;
        m.dirX = (float) Math.cos(Math.toRadians(angleDeg));
        m.dirY = (float) Math.sin(Math.toRadians(angleDeg));

        // 长度 260~480px，速度 380~640px/s，持续 1.5~2.6s
        m.length = 260f + random.nextFloat() * 220f;
        m.speed = 380f + random.nextFloat() * 260f;
        m.durationMs = 1500L + (long) (random.nextFloat() * 1100L);

        m.startMs = nowMs;
        m.endMs = nowMs + m.durationMs;

        // 纯线条，不画头部圆点
        m.headRadius = 0f;

        // 流星配色：黄 / 黄绿 / 绿 三色随机，与星点、底栏保持同一色系
        float pick = random.nextFloat();
        if (pick < 0.35f) {
            // 高亮黄
            m.r = 250;
            m.g = 235;
            m.b = 41;
        } else if (pick < 0.68f) {
            // 黄绿
            m.r = 210;
            m.g = 240;
            m.b = 107;
        } else {
            // 绿
            m.r = 87;
            m.g = 217;
            m.b = 117;
        }

        return m;
    }

    private void drawMeteors(Canvas canvas) {
        if (meteors.isEmpty()) {
            return;
        }
        long nowMs = android.os.SystemClock.uptimeMillis();

        for (int i = 0, n = meteors.size(); i < n; i++) {
            Meteor m = meteors.get(i);
            float progress = (nowMs - m.startMs) / (float) m.durationMs;
            if (progress < 0f || progress > 1f) {
                continue;
            }

            // 整体透明度：淡入 0~0.15，淡出 0.75~1
            float fade;
            if (progress < 0.15f) {
                fade = progress / 0.15f;
            } else if (progress > 0.75f) {
                fade = 1f - (progress - 0.75f) / 0.25f;
            } else {
                fade = 1f;
            }
            fade = Math.max(0f, Math.min(1f, fade));

            // 头部位置（前进端）
            float travel = m.speed * (progress * m.durationMs / 1000f);
            float headX = m.startX + m.dirX * travel;
            float headY = m.startY + m.dirY * travel;

            // 尾迹：分两段绘制，中段最亮、两端渐隐，避免"断棍"感
            // 段1：尾端 -> 中段（透明 -> 亮）
            float midX = headX - m.dirX * m.length * 0.45f;
            float midY = headY - m.dirY * m.length * 0.45f;
            float tailX = headX - m.dirX * m.length;
            float tailY = headY - m.dirY * m.length;

            meteorPaint.setStrokeCap(Paint.Cap.ROUND);
            meteorPaint.setStrokeWidth(2.4f);

            // 尾段（尾部 55%）：完全透明 -> 峰值
            meteorPaint.setShader(new android.graphics.LinearGradient(
                    tailX, tailY, midX, midY,
                    new int[]{Color.TRANSPARENT,
                            alphaOf(m.r, m.g, m.b, (int) (200 * fade))},
                    new float[]{0f, 1f},
                    android.graphics.Shader.TileMode.CLAMP));
            canvas.drawLine(tailX, tailY, midX, midY, meteorPaint);
            meteorPaint.setShader(null);

            // 头段（前 45%）：峰值 -> 半透明（头部不再最亮，避免"光点"感）
            meteorPaint.setShader(new android.graphics.LinearGradient(
                    midX, midY, headX, headY,
                    new int[]{alphaOf(m.r, m.g, m.b, (int) (200 * fade)),
                            alphaOf(m.r, m.g, m.b, (int) (70 * fade))},
                    new float[]{0f, 1f},
                    android.graphics.Shader.TileMode.CLAMP));
            canvas.drawLine(midX, midY, headX, headY, meteorPaint);
            meteorPaint.setShader(null);
        }
    }

    private static int alphaOf(int r, int g, int b, int a) {
        return Color.argb(Math.max(0, Math.min(255, a)), r, g, b);
    }

    /** 是否显示流星 */
    public void setMeteorEnabled(boolean enabled) {
        this.meteorEnabled = enabled;
        if (!enabled) {
            meteors.clear();
        }
    }

    private static class Meteor {
        float startX;
        float startY;
        float dirX;
        float dirY;
        float length;
        float speed;
        float headRadius;
        long startMs;
        long endMs;
        long durationMs;
        int r;
        int g;
        int b;

        boolean isFinished(long nowMs) {
            return nowMs > endMs + 400L;
        }
    }
    private static class Star {
        float x;
        float y;
        float radius;
        float period;
        float phase;
        float peakAlpha;
        float driftX;
        float driftY;
        int layer;
        int r;
        int g;
        int b;
    }
}
