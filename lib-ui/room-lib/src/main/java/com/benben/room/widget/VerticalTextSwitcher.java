package com.benben.room.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * 垂直方向自动轮播组件，支持自定义布局
 * 最多100条数据，3秒一切换，平滑上下滑入滑出
 *
 * @param <T> 数据类型
 */
public class VerticalTextSwitcher<T> extends FrameLayout {

    private static final int MSG_SWITCH = 1;
    private static final long SWITCH_INTERVAL = 3000L; // 默认3秒切换
    private static final long ANIM_DURATION = 500L;    // 动画时长500ms

    private final List<T> dataList = new ArrayList<>();

    @LayoutRes
    private int layoutRes;
    private BindViewCallback<T> bindViewCallback;

    private View currentView;
    private View nextView;

    private int currentIndex = 0;
    private boolean isStarted = false;
    private boolean isAnimating = false;
    private long switchInterval = SWITCH_INTERVAL;
    private long animDuration = ANIM_DURATION;
    private AnimatorSet currentAnimatorSet;

    private final Handler handler = new Handler(Looper.getMainLooper(), msg -> {
        if (msg.what == MSG_SWITCH) {
            switchToNext();
            return true;
        }
        return false;
    });

    public VerticalTextSwitcher(@NonNull Context context) {
        this(context, null);
    }

    public VerticalTextSwitcher(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public VerticalTextSwitcher(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setClipChildren(true);
    }

    /**
     * 设置自定义布局和绑定回调（必须在 setData 之前调用）
     *
     * @param layoutRes        自定义布局资源ID
     * @param bindViewCallback 数据绑定回调
     */
    public void setAdapter(@LayoutRes int layoutRes, @NonNull BindViewCallback<T> bindViewCallback) {
        this.layoutRes = layoutRes;
        this.bindViewCallback = bindViewCallback;
    }

    /**
     * 设置数据，最多100条
     */
    public void setData(@Nullable List<T> list) {
        stop();
        cancelAnimation();
        dataList.clear();
        if (list != null) {
            int size = Math.min(list.size(), 100);
            dataList.addAll(list.subList(0, size));
        }
        currentIndex = 0;
        initViews();
    }

    private void cancelAnimation() {
        if (currentAnimatorSet != null && currentAnimatorSet.isRunning()) {
            currentAnimatorSet.cancel();
        }
        isAnimating = false;
        currentAnimatorSet = null;
        if (currentView != null) {
            currentView.setTranslationY(0);
        }
        if (nextView != null) {
            nextView.setTranslationY(getHeight());
            nextView.setVisibility(INVISIBLE);
        }
    }

    private void initViews() {
        removeAllViews();

        if (layoutRes == 0 || bindViewCallback == null) {
            throw new IllegalStateException("必须先调用 setAdapter() 设置布局和绑定回调");
        }

        LayoutInflater inflater = LayoutInflater.from(getContext());

        currentView = inflater.inflate(layoutRes, this, false);
        nextView = inflater.inflate(layoutRes, this, false);

        LayoutParams params = new LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.MATCH_PARENT
        );
        currentView.setLayoutParams(params);
        nextView.setLayoutParams(params);

        addView(currentView);
        addView(nextView);

        nextView.setVisibility(INVISIBLE);

        // 初始状态
        if (!dataList.isEmpty()) {
            bindViewCallback.onBindView(currentView, dataList.get(0), 0);
            bindViewCallback.onBindView(nextView, dataList.get(0), 0);
        }

        nextView.setTranslationY(getHeight());
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (nextView != null && h > 0) {
            nextView.setTranslationY(h);
        }
    }

    public void start() {
        if (isStarted || dataList.size() <= 1) return;
        isStarted = true;
        handler.sendEmptyMessageDelayed(MSG_SWITCH, switchInterval);
    }

    public void stop() {
        isStarted = false;
        handler.removeMessages(MSG_SWITCH);
    }

    public boolean isStarted() {
        return isStarted;
    }

    /**
     * 设置切换间隔（毫秒）
     */
    public void setSwitchInterval(long interval) {
        this.switchInterval = interval;
    }

    /**
     * 设置动画时长（毫秒）
     */
    public void setAnimDuration(long duration) {
        this.animDuration = duration;
    }

    private void switchToNext() {
        if (isAnimating || dataList.isEmpty() || getHeight() == 0) return;

        int nextIndex = (currentIndex + 1) % dataList.size();
        T nextData = dataList.get(nextIndex);

        bindViewCallback.onBindView(nextView, nextData, nextIndex);

        nextView.setTranslationY(getHeight());
        nextView.setAlpha(1f);
        nextView.setVisibility(VISIBLE);

        isAnimating = true;

        // 当前View向上滑出
        ObjectAnimator outAnim = ObjectAnimator.ofFloat(currentView, "translationY", 0, -getHeight());
        outAnim.setDuration(animDuration);

        // 下一个View从下方滑入
        ObjectAnimator inAnim = ObjectAnimator.ofFloat(nextView, "translationY", getHeight(), 0);
        inAnim.setDuration(animDuration);

        currentAnimatorSet = new AnimatorSet();
        currentAnimatorSet.playTogether(outAnim, inAnim);
        currentAnimatorSet.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                // 交换View引用
                View temp = currentView;
                currentView = nextView;
                nextView = temp;

                // 重置位置
                nextView.setTranslationY(getHeight());
                nextView.setVisibility(INVISIBLE);

                currentIndex = nextIndex;
                isAnimating = false;
                currentAnimatorSet = null;

                if (isStarted) {
                    handler.sendEmptyMessageDelayed(MSG_SWITCH, switchInterval);
                }
            }

            @Override
            public void onAnimationCancel(Animator animation) {
                isAnimating = false;
                currentAnimatorSet = null;
            }
        });
        currentAnimatorSet.start();
    }

    /**
     * 动态添加一条数据
     */
    public void addItem(T item) {
        if (item == null) return;
        if (dataList.size() >= 100) {
            dataList.remove(0);
            // 如果移除的是当前正在显示的，需要调整索引
            if (currentIndex > 0) {
                currentIndex--;
            } else if (currentView != null && bindViewCallback != null && !dataList.isEmpty()) {
                // 当前显示的数据被移除，立即刷新 currentView
                bindViewCallback.onBindView(currentView, dataList.get(0), 0);
            }
        }
        dataList.add(item);
        if (!isStarted && dataList.size() > 1) {
            start();
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stop();
        cancelAnimation();
        handler.removeCallbacksAndMessages(null);
    }

    /**
     * 数据绑定回调接口
     */
    public interface BindViewCallback<T> {
        /**
         * 绑定数据到View
         *
         * @param itemView  当前项的View
         * @param item      数据对象
         * @param position  当前索引
         */
        void onBindView(@NonNull View itemView, @NonNull T item, int position);
    }
}
