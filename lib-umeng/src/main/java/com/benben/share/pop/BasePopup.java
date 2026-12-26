package com.benben.share.pop;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

import com.benben.share.R;

/**
 * 功能:  弹窗
 *
 * @author zjn
 * @date 2020/9/14 0014
 * @email:168455992@qq.com
 */
public abstract class BasePopup extends PopupWindow {

    public Activity mActivity;
    protected  View view;
    private int fillType = 0; // 0 (宽高MATCH) / 1 (宽度MATCH,高度自适应) / 2 (宽度0.8 高度自适应)  / 3 (宽度0.8 高度0.7)

    public BasePopup(Activity activity, int fillType) {
        mActivity = activity;
        this.fillType = fillType;
        initView();
        view = LayoutInflater.from(mActivity).inflate(getLayoutId(), null);
        setContentView(view);
    }

    protected abstract int getLayoutId();

    private void initView(){
        // 设置动画
        setAnimationStyle(R.style.popwindow_anim_style);
        //防止事件穿透，但是会点击外部消失
        setFocusable(true);
        // 设置宽高自适应
        switch (fillType){
            case 0:
                setWidth(WindowManager.LayoutParams.MATCH_PARENT);
                setHeight(WindowManager.LayoutParams.MATCH_PARENT);
                break;
            case 1:
                setWidth(WindowManager.LayoutParams.MATCH_PARENT);
                setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
                break;
            case 2:
                setWidth(mActivity.getWindowManager().getDefaultDisplay().getWidth() * 8 / 10);
                setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
                break;
            case 3:
                setWidth(mActivity.getWindowManager().getDefaultDisplay().getWidth() * 8 / 10);
                setHeight(mActivity.getWindowManager().getDefaultDisplay().getHeight() * 7 / 10);
                break;
            case 4:
                setWidth(WindowManager.LayoutParams.WRAP_CONTENT);
                setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
                break;
            default:
                setWidth(WindowManager.LayoutParams.MATCH_PARENT);
                setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
                break;
        }
        //默认不可点击外部
        this.setOutsideTouchable(false);
    }

    @Override
    public void showAtLocation(View parent, int gravity, int x, int y) {
        super.showAtLocation(parent, gravity, x, y);
        // 设置背景透明
        WindowManager.LayoutParams params = mActivity.getWindow().getAttributes();
        params.alpha = 0.7f;
        mActivity.getWindow().setAttributes(params);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        WindowManager.LayoutParams params = mActivity.getWindow().getAttributes();
        params.alpha = 1f;
        mActivity.getWindow().setAttributes(params);
    }


}
