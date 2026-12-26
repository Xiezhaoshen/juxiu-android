package com.benben.room.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;

import androidx.databinding.DataBindingUtil;

import com.benben.frame.base.app.BaseApplication;
import com.benben.room.R;
import com.benben.room.databinding.LayoutEnterSvgBinding;
import com.benben.room.utils.AnimationUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.LogUtils;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.tencent.qcloud.tuikit.tuicallkit.utils.ImageLoader;

import org.jetbrains.annotations.NotNull;

import java.net.URL;
import java.util.LinkedList;
import java.util.Queue;

public class GiftBulletLinearLayout extends LinearLayout {

    private Handler mHandler = new Handler(Looper.getMainLooper());
    private final Queue<LayoutEnterSvgBinding> views = new LinkedList<>(); // 存储视图的队列
    private boolean isSingle = true;//是否每次只显示一个特效
    //单例

    public GiftBulletLinearLayout(Context context) {
        this(context, null);
        init();
    }

    public GiftBulletLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        mHandler.postDelayed(runnable, 500);
    }

    private final Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (!views.isEmpty()) {
                // 如果队列不为空，发送消息
                LayoutEnterSvgBinding peek = views.poll();
                if (peek != null) {
                    startAnimationForMsg(peek);
                }
            }
            if (!isSingle) {
                mHandler.postDelayed(this, 500);
            }
        }
    };

    public void clearHandler() {
        views.clear();
        if (mHandler != null) {
            mHandler.removeCallbacksAndMessages(null);
            mHandler = null;
        }
    }

    /**
     * 动画开始时回调
     */
    private void initLayoutState() {
        this.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageLoader.clear(getContext().getApplicationContext());
    }

    private void startAnimationForMsg(LayoutEnterSvgBinding view) {
        addView(view.getRoot());
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        view.svgaPlayer.startAnimation();
        ObjectAnimator giftImageAnimator = AnimationUtils.createFadesInFromLtoR(
                view.getRoot(), screenWidth, 0, 800, new DecelerateInterpolator());
        giftImageAnimator.start();

        // 设置5秒后移除视图
        mHandler.postDelayed(() -> endAnimation(view), 5000);
    }

    public void addItem(String avatar, String nickName, String svgaUrl) {
        try {
            LayoutEnterSvgBinding itemBinding = DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.layout_enter_svg, null, false);
            SVGAParser mParser = new SVGAParser(BaseApplication.instance);
            mParser.decodeFromURL(new URL(svgaUrl), new SVGAParser.ParseCompletion() {
                @Override
                public void onComplete(@NotNull SVGAVideoEntity videoItem) {
                    SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                    TextPaint textPaint = new TextPaint();
                    textPaint.setColor(ColorUtils.getColor(R.color.color_FFFFFF));
                    textPaint.setTextSize(24);
                    textPaint.setTypeface(Typeface.DEFAULT_BOLD);
                    textPaint.setTextAlign(TextPaint.Align.RIGHT);
                    dynamicEntity.setDynamicText(nickName, textPaint, "name");
                    SVGADrawable drawable1 = new SVGADrawable(videoItem, dynamicEntity);
                    drawable1.setBounds(0, 0, 0, 0);
                    itemBinding.svgaPlayer.setImageDrawable(drawable1);
                    itemBinding.svgaPlayer.startAnimation();
                }

                @Override
                public void onError() {
                }
            }, list -> {
            });
            views.add(itemBinding);
            //如果是当前是只显示一个并且布局中没有子view，则发送消息进行添加view
            if (isSingle && views.size() == 1) {
                mHandler.postDelayed(runnable, 500);
            }
        } catch (Exception e) {
            LogUtils.e(e.getLocalizedMessage());
        }
    }

    public void endAnimation(LayoutEnterSvgBinding view) {
        ObjectAnimator fadeAnimator = AnimationUtils.createFadesOutAnimator(
                view.getRoot(), 0, -100, 500, 0);
        fadeAnimator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                removeView(view.getRoot());
                if (isSingle) {
                    mHandler.postDelayed(runnable, 200);
                }
            }
        });
        ObjectAnimator fadeAnimator2 = AnimationUtils.createFadesOutAnimator(
                view.getRoot(), 100, 0, 0, 0);
        AnimationUtils.startAnimation(fadeAnimator, fadeAnimator2);
    }

    public boolean isSingle() {
        return isSingle;
    }

    public void setSingle(boolean single) {
        isSingle = single;
    }
}
