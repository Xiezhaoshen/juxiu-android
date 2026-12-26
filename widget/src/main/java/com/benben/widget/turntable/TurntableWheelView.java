package com.benben.widget.turntable;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import androidx.annotation.Nullable;

import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.bumptech.glide.Glide;
import com.yanzhenjie.nohttp.Logger;

import java.util.List;

/**
 * 大富翁
 */

public class TurntableWheelView<T extends TurntableWheelData> extends View {

    private int mCount = 8; // 始终保持8个扇形位置
    private int mDataCount = 0; // 实际数据数量
    private float[] angles;
    private List<T> data;
    private final int[] sectorColor = new int[]{Color.parseColor("#FE3F85"), Color.parseColor("#FFAB00")};

    //绘制扇形
    private Paint mArcPaint;

    //绘制文字
    private Paint mTextPaint;

    //半径
    private int mRadius;

    //圆心坐标
    private int mCenter;

    private final float mTextSize = SizeUtils.sp2px(12f);
    private RectF sectorRectF;
    private RectF subBgRectF;

    //弧形划过的角度
    private float sweepAngle;
    //弧形的起始角度
    private float startAngle;

    //下标
    private int position;
    private ObjectAnimator animator;
    private RotateListener listener;
    private int targetPosition; // 目标位置
    private Handler handler = new Handler(Looper.getMainLooper()) {
        @Override
        public void handleMessage(Message msg) {
            invalidate();
        }
    };
    private RectF oval;

    public TurntableWheelView(Context context, List<T> data) {
        super(context);
        this.data = data;
        mDataCount = data != null ? data.size() : 0; // 记录实际数据数量
        angles = new float[mCount]; // 始终创建8个角度数组
        init();
    }

    public TurntableWheelView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
        init();
    }

    public TurntableWheelView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        Logger.e("init==初始化");
        init();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int w = MeasureSpec.getSize(widthMeasureSpec);
        int h = MeasureSpec.getSize(heightMeasureSpec);
        int width = Math.min(w, h);
        mCenter = width / 2;
        //半径
        mRadius = (width) / 2;
        //设置框高都一样
        setMeasuredDimension(width, width);
        reRectF();
    }

    /**
     * 根据center重新绘制布局
     */
    private void reRectF() {
        //设置扇形绘制的范围，顶到控件边缘
        sectorRectF.left = 0;
        sectorRectF.top = 0;
        sectorRectF.right = mCenter * 2;
        sectorRectF.bottom = mCenter * 2;

        //二级背景也顶到边缘
        subBgRectF.left = 0;
        subBgRectF.top = 0;
        subBgRectF.right = mCenter * 2;
        subBgRectF.bottom = mCenter * 2;
    }

    /**
     * 初始化
     */
    private void init() {
        mArcPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

        mTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        mTextPaint.setFakeBoldText(true);
        mTextPaint.setTextSize(mTextSize);

        sectorRectF = new RectF(0, 0, 0, 0);
        subBgRectF = new RectF(0, 0, 0, 0);
        oval = new RectF(0, 0, 0, 0);
        ThreadUtils.executeByIo(new ThreadUtils.SimpleTask<Object>() {
            @Override
            public Object doInBackground() throws Throwable {
                getBitmap();
                return null;
            }

            @Override
            public void onSuccess(Object result) {
                handler.sendEmptyMessage(0);
            }
        });
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            float x = (event.getX() - mCenter);
            float y = (event.getY() - mCenter);
            float touchAngle = 0;
            int touchRadius = 0;

            // 使用 atan2 计算角度，更准确
            touchAngle = (float) Math.toDegrees(Math.atan2(y, x));

            // 转换坐标系：从数学坐标系（右为0度，逆时针）转换为UI坐标系（上为0度，顺时针）
            touchAngle = 90 - touchAngle;
            if (touchAngle < 0) {
                touchAngle += 360;
            }

            touchRadius = (int) Math.sqrt(x * x + y * y);
            if (touchRadius < mRadius) {
                // 精确查找点击的扇形
                for (int i = 0; i < mCount; i++) {
                    float currentAngle = angles[i];
                    float nextAngle = (i == mCount - 1) ? angles[0] + 360 : angles[i + 1];

                    // 处理跨越0度的情况
                    if (currentAngle > nextAngle) {
                        if (touchAngle >= currentAngle || touchAngle <= nextAngle) {
                            position = i;
                            break;
                        }
                    } else {
                        if (touchAngle >= currentAngle && touchAngle <= nextAngle) {
                            position = i;
                            break;
                        }
                    }
                }
            }
            return true;
        }
        return super.onTouchEvent(event);
    }

    public void drawWheel(Canvas canvas) {
        //绘制扇形
        sweepAngle = 360f / mCount;
        // 从-90度开始（正上方），顺时针方向绘制
        startAngle = -90;
        LogUtils.e("设置每一个扇形的角度==" + startAngle);
        LogUtils.e("设置每一个扇形的角度==" + sweepAngle);

        // 始终绘制8个扇形，顺时针方向
        for (int i = 0; i < mCount; i++) {
            mArcPaint.setColor(Color.TRANSPARENT);
            // 移除了背景绘制

            // 只有在有数据时才绘制文字和图片
            if (i < mDataCount && data.get(i) != null) {
                // 绘制文字和图标组合（文字在外围，图标在内侧）
                drawTextAndIconRadially(canvas, data.get(i).getLotteryName(), data.get(i).getImageBitmap(), i);
            }

            angles[i] = startAngle;
            startAngle += sweepAngle;
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        drawWheel(canvas);
        super.onDraw(canvas);
    }

    /**
     * 沿半径方向垂直排列文字和图标（文字在外围，图标在内侧）
     */
    private void drawTextAndIconRadially(Canvas canvas, String text, Bitmap bitmap, int index) {
        // 计算扇形中心角度
        float centerAngle = angles[index] + sweepAngle / 2;
        float angleRad = (float) Math.toRadians(centerAngle);

        // 调整起始和结束半径
        float startRadius = mRadius * 0.70f; // 起始位置（靠近中心）- 调整为更靠近中心
        float endRadius = mRadius * 0.95f;    // 结束位置（靠近边缘）

        // 计算可用的径向空间
        float availableSpace = endRadius - startRadius;

        // 图标和文字的尺寸 - 增大图标尺寸
        int maxIconSize = Math.min(mRadius / 2, 180); // 图标最大尺寸
        float textHeight = Math.abs(mTextPaint.ascent()) + Math.abs(mTextPaint.descent());

        // 垂直间距
        float verticalSpacing = mRadius / 20f; // 减小间距

        // 计算总高度
        float totalHeight = 0;
        boolean hasText = text != null && !text.isEmpty();
        boolean hasIcon = bitmap != null;

        if (hasText) {
            totalHeight += textHeight;
        }
        if (hasIcon) {
            totalHeight += maxIconSize; // 使用最大图标尺寸计算高度
        }
        if (hasText && hasIcon) {
            totalHeight += verticalSpacing;
        }

        // 如果内容高度超过可用空间，则调整尺寸
        float scaleFactor = 1.0f;
        if (totalHeight > availableSpace && totalHeight > 0) {
            scaleFactor = availableSpace / totalHeight;
        }

        // 应用缩放因子
        int scaledMaxIconSize = (int) (maxIconSize * scaleFactor);
        float scaledTextHeight = textHeight * scaleFactor;
        float scaledVerticalSpacing = verticalSpacing * scaleFactor;
        float scaledTotalHeight = totalHeight * scaleFactor;

        // 计算起始半径，使内容在可用空间内居中
        float currentRadius = startRadius + (availableSpace - scaledTotalHeight) / 2;

        // 先绘制图标（靠近中心）
        if (hasIcon) {
            // 计算图标位置
            float iconX = mCenter + currentRadius * (float) Math.cos(angleRad);
            float iconY = mCenter + currentRadius * (float) Math.sin(angleRad);

            // 根据图标宽高比调整尺寸，保持图标完整显示
            int originalWidth = bitmap.getWidth();
            int originalHeight = bitmap.getHeight();

            // 计算图标实际绘制尺寸，保持宽高比
            int iconDrawWidth, iconDrawHeight;
            float scale = Math.min((float) scaledMaxIconSize / Math.max(originalWidth, originalHeight), 1.0f);
            iconDrawWidth = (int) (originalWidth * scale);
            iconDrawHeight = (int) (originalHeight * scale);

            // 确保图标不会超过最大尺寸
            iconDrawWidth = Math.min(iconDrawWidth, scaledMaxIconSize);
            iconDrawHeight = Math.min(iconDrawHeight, scaledMaxIconSize);

            // 计算源矩形和目标矩形
            Rect srcRect = new Rect(0, 0, originalWidth, originalHeight);
            Rect dstRect = new Rect(
                    (int) (iconX - iconDrawWidth / 2),
                    (int) (iconY - iconDrawHeight / 2),
                    (int) (iconX + iconDrawWidth / 2),
                    (int) (iconY + iconDrawHeight / 2)
            );

            // 保存当前画布状态
            canvas.save();

            // 计算图标旋转角度，使其与半径方向对齐
            float iconRotation = centerAngle + 90; // 加90度使图标与半径垂直
            canvas.rotate(iconRotation, iconX, iconY);

            // 绘制图标
            canvas.drawBitmap(bitmap, srcRect, dstRect, null);

            // 恢复画布状态
            canvas.restore();

            currentRadius += Math.max(iconDrawWidth, iconDrawHeight) + scaledVerticalSpacing;
        }

        // 然后绘制文字（靠近边缘）
        if (hasText) {
            // 计算文字位置 - 调整这里来控制文字距离边缘的距离
            float textDistanceFromEdge = 60f; // 文字距离边缘的距离，可以调整这个值
            float textRadius = mRadius - textDistanceFromEdge; // 文字半径
            float textX = mCenter + textRadius * (float) Math.cos(angleRad);
            float textY = mCenter + textRadius * (float) Math.sin(angleRad);

            // 保存当前画布状态
            canvas.save();

            // 计算文字旋转角度，使其与图标方向一致
            float textRotation = centerAngle + 90; // 加90度使文字与半径垂直
            canvas.rotate(textRotation, textX, textY);

            // 直接在指定位置绘制文字，水平居中
            float textWidth = mTextPaint.measureText(text);
            mTextPaint.setColor(Color.parseColor("#DC2224"));
            mTextPaint.setFakeBoldText(true);

            canvas.drawText(text, textX - textWidth / 2, textY + scaledTextHeight / 3, mTextPaint);

            // 恢复画布状态
            canvas.restore();
        }
    }

    /**
     * 单独绘制图标（备用方法）
     */
    private void drawIcons(Canvas canvas, Bitmap mBitmap, int index) {
        if (mBitmap == null) return;

        // 计算扇形中心角度
        float centerAngle = angles[index] + sweepAngle / 2;
        float angleRad = (float) Math.toRadians(centerAngle);

        // 使用靠近顶部的半径
        float iconRadius = mRadius * 0.7f;
        float centerX = mCenter + iconRadius * (float) Math.cos(angleRad);
        float centerY = mCenter + iconRadius * (float) Math.sin(angleRad);

        int maxIconSize = Math.min(mRadius / 4, 80); // 图标最大尺寸

        // 根据图标宽高比调整尺寸
        int originalWidth = mBitmap.getWidth();
        int originalHeight = mBitmap.getHeight();

        // 计算图标实际绘制尺寸，保持宽高比
        int iconDrawWidth, iconDrawHeight;
        float scale = Math.min((float) maxIconSize / Math.max(originalWidth, originalHeight), 1.0f);
        iconDrawWidth = (int) (originalWidth * scale);
        iconDrawHeight = (int) (originalHeight * scale);

        Rect srcRect = new Rect(0, 0, originalWidth, originalHeight);
        Rect dstRect = new Rect(
                (int) (centerX - iconDrawWidth / 2),
                (int) (centerY - iconDrawHeight / 2),
                (int) (centerX + iconDrawWidth / 2),
                (int) (centerY + iconDrawHeight / 2)
        );

        // 计算旋转角度
        float rotation = centerAngle + 90;

        // 保存当前画布状态
        canvas.save();
        canvas.rotate(rotation, centerX, centerY);

        // 绘制图标
        canvas.drawBitmap(mBitmap, srcRect, dstRect, null);

        // 恢复画布状态
        canvas.restore();
    }

    /**
     * 单独绘制文字（备用方法）
     */
    private void drawTexts(int index, Canvas canvas, String text) {
        if (text == null || text.isEmpty()) return;

        // 计算扇形中心角度
        float centerAngle = angles[index] + sweepAngle / 2;
        float angleRad = (float) Math.toRadians(centerAngle);

        // 使用靠近顶部的半径 - 调整这里来控制文字距离边缘的距离
        float textDistanceFromEdge = 20f; // 文字距离边缘的距离，可以调整这个值
        float textRadius = mRadius - textDistanceFromEdge; // 文字半径
        float centerX = mCenter + textRadius * (float) Math.cos(angleRad);
        float centerY = mCenter + textRadius * (float) Math.sin(angleRad);

        // 计算旋转角度
        float rotation = centerAngle + 90;

        // 保存当前画布状态
        canvas.save();
        canvas.rotate(rotation, centerX, centerY);

        // 绘制文字
        float textWidth = mTextPaint.measureText(text);
        mTextPaint.setColor(Color.parseColor("#DC2224"));
        mTextPaint.setFakeBoldText(true);
        canvas.drawText(text, centerX - textWidth / 2, centerY, mTextPaint);

        // 恢复画布状态
        canvas.restore();
    }

    public void rotate(final int position) {
        this.targetPosition = position % mCount;

        float anglePerItem = 360f / mCount;
        float targetCenterAngle = -90f;
        float itemCenterAngle = angles[targetPosition] + sweepAngle / 2;
        float rotationAngle = targetCenterAngle - itemCenterAngle;
        float toDegree = 3 * 360f;

        animator = ObjectAnimator.ofFloat(this, "rotation", 0, toDegree);
        animator.setDuration(2500);
        animator.setRepeatCount(0);
        animator.setInterpolator(new DecelerateInterpolator());
        animator.setAutoCancel(true);
        animator.addListener(new Animator.AnimatorListener() {

            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                if (listener != null) {
                    int actualPosition = targetPosition % mDataCount;
                    if (actualPosition >= 0 && actualPosition < mDataCount && data.get(actualPosition) != null) {
                        listener.value(data.get(actualPosition));
                    }
                }

                if (listener != null) {
                    listener.endRotate();
                }
            }

            @Override
            public void onAnimationCancel(Animator animation) {
            }

            @Override
            public void onAnimationRepeat(Animator animation) {
            }
        });
        animator.start();
    }

    public void setListener(RotateListener listener) {
        this.listener = listener;
    }

    public interface RotateListener<T> {
        void value(T data);

        void endRotate();
    }

    private void getBitmap() {
        if (data != null) {
            for (int i = 0; i < mDataCount; i++) {
                T datum = data.get(i);
                try {
                    String imagePath = datum.getImagePath();
                    if (ObjectUtils.isNotEmpty(imagePath)) {
                        Bitmap myBitmap = Glide.with(getContext())
                                .asBitmap()
                                .load(imagePath).submit().get();
                        // 创建适应的图标尺寸，保持原始宽高比
                        Bitmap bitmap = createAdaptiveBitmap(myBitmap);
                        datum.setImageBitmap(bitmap);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

    }

    /**
     * 创建适应的图标位图，保持原始宽高比
     */
    private Bitmap createAdaptiveBitmap(Bitmap originalBitmap) {
        if (originalBitmap == null) return null;

        int originalWidth = originalBitmap.getWidth();
        int originalHeight = originalBitmap.getHeight();

        // 目标尺寸 - 增大目标尺寸
        int targetWidth = 200; // 从 108 增大到 160
        int targetHeight = 200; // 从 18 增大到 160

        // 根据原始图片的宽高比调整目标尺寸
        if (originalWidth > originalHeight) {
            // 宽图，保持宽度为主
            targetHeight = (int) (targetWidth * (float) originalHeight / originalWidth);
        } else if (originalHeight > originalWidth) {
            // 长图，保持高度为主
            targetWidth = (int) (targetHeight * (float) originalWidth / originalHeight);
        }

        // 确保尺寸不为0
        targetWidth = Math.max(1, targetWidth);
        targetHeight = Math.max(1, targetHeight);

        return Bitmap.createScaledBitmap(originalBitmap, targetWidth, targetHeight, true);
    }
}






