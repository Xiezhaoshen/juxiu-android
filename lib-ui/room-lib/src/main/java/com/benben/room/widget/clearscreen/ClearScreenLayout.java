package com.benben.room.widget.clearscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.SizeUtils;

import java.util.ArrayList;

/**
 * 左滑 or 右滑清屏
 */
public class ClearScreenLayout extends FrameLayout {
    private int mDownX;     // 手指按下的x轴位置
    private int mDownY;     // 手指按下的y轴位置
    private int startX;     // 滑动开始时x轴偏移量
    private int translateX; // 当前x轴偏移量
    private int endX;       // 动画结束时x轴偏移量
    public boolean ifCleared; // 是否已清屏
    private VelocityTracker mVelocityTracker; // 计算滑动速度
    private ValueAnimator mAnimator; // 动画
    private int mEdgeWidthPx; // 边缘触发区域宽度
    private float mTouchSlop; // 系统默认滑动阈值
    private boolean mIsScrolling = false;

    private boolean leftSlide = false; // true-左滑清屏 false-右滑清屏
    private OnSlideClearListener slideClearListener; // 清屏监听器
    private ArrayList<View> listClearViews = new ArrayList<>(); // 需要清除的View

    public ClearScreenLayout(Context context) {
        this(context, null);
    }

    public ClearScreenLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ClearScreenLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init();
    }

    private void init() {
        ViewConfiguration vc = ViewConfiguration.get(getContext());
        mTouchSlop = vc.getScaledTouchSlop();
        mEdgeWidthPx = SizeUtils.dp2px(30); // 30dp边缘触发区域
        View view = new View(getContext());
        view.setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        view.setClickable(true);
        addView(view, 0);

        mVelocityTracker = VelocityTracker.obtain();
        mAnimator = ValueAnimator.ofFloat(0, 1.0f).setDuration(200);
        mAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float value = (float) valueAnimator.getAnimatedValue();
                translateChild((int) (translateX + value * (endX - translateX)));
            }
        });
        mAnimator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                if (ifCleared && translateX == 0) {
                    if (slideClearListener != null) {
                        slideClearListener.onRestored();
                    }
                    ifCleared = !ifCleared;
                } else if (!ifCleared && Math.abs(translateX) == getWidth()) {
                    if (slideClearListener != null) {
                        slideClearListener.onCleared();
                    }
                    ifCleared = !ifCleared;
                }
            }
        });
    }

    /**
     * 滑动监听
     */
    public void setOnSlideListener(OnSlideClearListener slideListener) {
        this.slideClearListener = slideListener;
    }

    /**
     * 滑动方向（左滑 or 右滑）
     */
    public void setSlideDirection(SlideDirection direction) {
        leftSlide = direction == SlideDirection.LEFT;
    }

    /**
     * 添加需要清屏的view
     */
    public void addClearViews(View... views) {
        for (View cell : views) {
            if (!listClearViews.contains(cell)) {
                listClearViews.add(cell);
            }
        }
    }

    public void addClearView(View view) {
        if (!listClearViews.contains(view)) {
            listClearViews.add(view);
        }
    }

    /**
     * 移除需要清屏的view
     */
    public void removeClearViews(View... views) {
        for (View cell : views) {
            listClearViews.remove(cell);
        }
    }

    public void clearViews() {
        listClearViews.clear();
    }

    /**
     * 移除所有需要清屏的view
     */
    public void removeAllClearViews() {
        listClearViews.clear();
    }

    /**
     * 清屏（有动画）
     */
    public void clearWithAnim() {
        if (ifCleared) {
            return;
        } else if (leftSlide) {
            endX = -getWidth();
        } else {
            endX = getWidth();
        }
        mAnimator.start();
    }

    /**
     * 清屏（无动画）
     */
    public void clearWithoutAnim() {
        if (ifCleared) {
            return;
        } else if (leftSlide) {
            endX = -getWidth();
        } else {
            endX = getWidth();
        }
        translateChild(endX);
        ifCleared = true;
    }

    /**
     * 还原（有动画）
     */
    public void restoreWithAnim() {
        if (!ifCleared) {
            return;
        }
        endX = 0;
        mAnimator.start();
    }

    /**
     * 还原（无动画）
     */
    public void restoreWithoutAnim() {
        if (!ifCleared) {
            return;
        }
        endX = 0;
        translateChild(endX);
        ifCleared = false;
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (isEnabled()) {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    mDownX = (int) event.getX();
                    mDownY = (int) event.getY();
                    getParent().requestDisallowInterceptTouchEvent(true);
                    break;
                case MotionEvent.ACTION_MOVE:
                    int endX = (int) event.getX();
                    int endY = (int) event.getY();
                    int distanceX = Math.abs(endX - mDownX);
                    int distanceY = Math.abs(endY - mDownY);
                    if (distanceX >= distanceY) {
                        if (endX - mDownX < 0) {//表示是左滑
                            if (!ifCleared) {//没有清屏的情况下
                                getParent().requestDisallowInterceptTouchEvent(false);
                            } else {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                        } else {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    break;
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    getParent().requestDisallowInterceptTouchEvent(false);
                    break;
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (isEnabled()) {
            final int x = (int) event.getX();
            final int y = (int) event.getY();
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    mDownX = x;
                    mDownY = y;
                    mIsScrolling = false;
                    break;
                case MotionEvent.ACTION_MOVE:
                    if (!mIsScrolling && !mAnimator.isRunning()) {
                        final int dx = Math.abs(x - mDownX);
                        final int dy = Math.abs(y - mDownY);

                        // 判断是否在可滑动子View区域
                        View scrollableChild = findScrollableChild(mDownX, mDownY);
                        boolean canChildScroll = scrollableChild != null &&
                                canChildScrollHorizontally(scrollableChild);

                        // 判断是否为边缘触发
                        boolean isEdgeArea = mDownX < mEdgeWidthPx ||
                                mDownX > getWidth() - mEdgeWidthPx;

                        // 满足以下条件才拦截事件：
                        // 1. 有效横向滑动（dx>阈值且横向主导）
                        // 2. (在边缘区域 或 子View不可滚动)
                        if (dx > mTouchSlop && dx > dy * 0.5f) {
                            if (isEdgeArea || !canChildScroll) {
                                mIsScrolling = true;
                                startX = translateX;
                                return true;
                            }
                        }
                    }
//                    if (!mAnimator.isRunning() && Math.abs(x - mDownX) > Math.abs(y - mDownY)) {
//                        startX = translateX;
//                        if (x - mDownX < -10) {
//                            if ((leftSlide && !ifCleared) || (!leftSlide && ifCleared)) {
//                                return true;
//                            }
//                        } else if (x - mDownX > 10) {
//                            if ((leftSlide && ifCleared) || (!leftSlide && !ifCleared)) {
//                                return true;
//                            }
//                        }
//                    }
                    break;
            }
        }
        return super.onInterceptTouchEvent(event);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (isEnabled()) {
            mVelocityTracker.addMovement(event);
            final int x = (int) event.getX();
            final int offsetX = x - mDownX;
            switch (event.getAction()) {
                case MotionEvent.ACTION_MOVE:
                    if (mIsScrolling) {
                        translateChild(startX + offsetX);
                        return true;
                    }
                    break;
                case MotionEvent.ACTION_UP:
                    if (mIsScrolling) {
                        handleActionUp();
                        return true;
                    }
                    break;
            }
        }
        return super.onTouchEvent(event);
    }

    private void handleActionUp() {
        mVelocityTracker.computeCurrentVelocity(1000);
        float xVelocity = mVelocityTracker.getXVelocity();
        boolean fastSwipe = Math.abs(xVelocity) > 2000; // 快速滑动阈值

        int swipeThreshold = getWidth() / 4;
        boolean overThreshold = Math.abs(translateX) > swipeThreshold;

        if (fastSwipe || overThreshold) {
            endX = ifCleared ? 0 : (leftSlide ? -getWidth() : getWidth());
        } else {
            endX = startX;
        }
        mAnimator.start();
        mIsScrolling = false;
    }

    private void translateChild(int translate) {
        if ((leftSlide && translate > 0) || ((!leftSlide && translate < 0))) {
            translate = 0;
        }
        translateX = translate;
        for (int i = 0; i < listClearViews.size(); i++) {
            listClearViews.get(i).setTranslationX(translate);
        }
    }

    // 查找可横向滚动的子View
    private View findScrollableChild(int x, int y) {
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            if (child.getVisibility() != VISIBLE) continue;
            if (child instanceof RecyclerView && isPointInView(child, x, y)) {
                return child;
            }
        }
        return null;
    }

    // 判断坐标是否在View范围内
    private boolean isPointInView(View view, int x, int y) {
        int[] location = new int[2];
        view.getLocationOnScreen(location);
        int left = location[0];
        int top = location[1];
        int right = left + view.getWidth();
        int bottom = top + view.getHeight();
        return x >= left && x <= right && y >= top && y <= bottom;
    }

    // 判断子View是否可以横向滚动
    private boolean canChildScrollHorizontally(View view) {
        if (view instanceof RecyclerView) {
            RecyclerView.LayoutManager lm = ((RecyclerView) view).getLayoutManager();
            return lm != null && lm.canScrollHorizontally();
        }
        return view.canScrollHorizontally(-1) || view.canScrollHorizontally(1);
    }

    public interface OnSlideClearListener {
        void onCleared();

        void onRestored();
    }
}