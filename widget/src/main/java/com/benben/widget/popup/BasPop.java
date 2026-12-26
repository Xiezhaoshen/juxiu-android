package com.benben.widget.popup;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;


import com.benben.widget.R;
import com.blankj.utilcode.util.ToastUtils;


/**
 * @author ： I5
 * time    ： 2020/12/5
 * package_name : com.benben.internetexam.pop
 * usefuless    : MVP-Android
 */
public abstract class BasPop<T extends BasPop, D extends Object> extends BasePopup<T> implements PopOnClick {
    //点击事件集合
    protected OnClicks onClicks;
    private float dismissDimValue = 1f;
    private boolean isStartAimation = true;
    protected Bundle bundle = new Bundle();

    public BasPop(Activity activity) {
        if (isContentViewMatch()) {
            mWidth = ViewGroup.LayoutParams.MATCH_PARENT;
            mHeight = ViewGroup.LayoutParams.MATCH_PARENT;
        }

        if (isContentWidthViewMatch()) {
            mWidth = ViewGroup.LayoutParams.MATCH_PARENT;
        }

        if (isContentHeightViewMatch()) {
            mHeight = ViewGroup.LayoutParams.MATCH_PARENT;

        }

        setContext(activity);

        //是否拦截返回键
        if (isReturnKey()) {
            mPopupWindow.setFocusable(false);// 这个很重要
            mPopupWindow.setOutsideTouchable(false);
            mContentView.setOnKeyListener(new View.OnKeyListener() {
                @Override
                public boolean onKey(View v, int keyCode, KeyEvent event) {
                    if (keyCode == KeyEvent.KEYCODE_BACK) {
                        onKeyDown();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    protected void onKeyDown() {
    }

    /**
     * @return 是否拦截返回键
     */
    protected boolean isReturnKey() {
        return false;
    }


    protected boolean isContentViewMatch() {
        return false;
    }

    protected boolean isContentWidthViewMatch() {
        return false;
    }

    protected boolean isContentHeightViewMatch() {
        return false;
    }

    @Override
    protected void initViews(View view, T popup) {
        setAnchorView(mActivity.getWindow().getDecorView());
        initViewsAndEvents();

    }


    @Override
    protected void initAttributes() {
        setContentView(getContentViewLayoutID());
    }

    /**
     * @return 是否带有输入框
     */
    public boolean isInputManeger() {
        return true;
    }

    /**
     * 获取布局文件
     *
     * @return 布局文件ID
     */
    protected abstract int getContentViewLayoutID();

    /**
     * @return 是否开启动画
     */
    public boolean isStartAimation() {
        return isStartAimation;
    }

    protected void tost(String Messsage) {
        ToastUtils.showShort( Messsage);
    }

    /**
     * 视图构建完成
     */
    protected abstract void initViewsAndEvents();

    /**
     * @param layoutId 布局id
     * @return
     */
    @Override
    public T setContentView(int layoutId) {
        super.setContentView(layoutId);
        return self();
    }

    /**
     * @param context 上下文
     * @return
     */
    @Override
    public T setContext(Activity context) {
        super.setContext(context);
        apply();
        return self();
    }

    @Override
    public void dismiss() {
        super.dismiss();
    }

    /**
     * @param gravity 显示
     * @return
     */
    public T show(int gravity) {
        // 设置动画
        if (isStartAimation()) {
            setStartAimation(gravity);
        }
        setBackgroundDimEnable(false);
        // 设置背景透明
        WindowManager.LayoutParams lp = mActivity.getWindow().getAttributes();
        lp.alpha = mDimValue;
        if (mDimValue == 1) {
            mActivity.getWindow().clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);//不移除该Flag的话,在有视频的页面上的视频会出现黑屏的bug
        } else {
            mActivity.getWindow().addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);//此行代码主要是解决在华为手机上半透明效果无效的bug
        }
        mActivity.getWindow().setAttributes(lp);
        showAtLocation(mAnchorView, gravity, 0, 0);
        return (T) this;
    }

    protected void setStartAimation(int gravity) {
        if (gravity == Gravity.CENTER) {
            mPopupWindow.setAnimationStyle(R.style.popwindow_anim_center_style);
        } else if (gravity == Gravity.BOTTOM) {
            mPopupWindow.setAnimationStyle(R.style.popwindow_anim_style);
        } else if (gravity == Gravity.LEFT) {
            mPopupWindow.setAnimationStyle(R.style.popwindow_anim_left_style);
        } else if (gravity == Gravity.RIGHT) {
            mPopupWindow.setAnimationStyle(R.style.popwindow_anim_right_style);
        } else if (gravity == Gravity.TOP) {
            mPopupWindow.setAnimationStyle(R.style.popwindow_anim_right_style);
        }
    }

    public BasPop<T, D> toast(String messge) {
        ToastUtils.showShort( messge);
        return this;
    }

    /**
     * 生命周期，pop消失
     */
    @Override
    protected void onPopupWindowDismiss() {
//        bind.unbind();
        WindowManager.LayoutParams params = mActivity.getWindow().getAttributes();
        params.alpha = dismissDimValue;
        mActivity.getWindow().setAttributes(params);
    }

    public BasPop<T, D> setDismissDimValue(float dismissDimValue) {
        this.dismissDimValue = dismissDimValue;
        return this;
    }

    /**
     * @param startAimation 提供外界动态设置是否有加载动画
     * @return
     */
    public T isStartAimation(boolean startAimation) {
        isStartAimation = startAimation;
        return (T) this;
    }

    public T setOnClicks(OnClicks<D> onCLikes) {
        this.onClicks = onCLikes;
        return (T) this;
    }
}
