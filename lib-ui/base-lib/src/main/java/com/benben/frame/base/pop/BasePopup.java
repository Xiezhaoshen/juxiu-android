package com.benben.frame.base.pop;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import com.alibaba.android.arouter.launcher.ARouter;
import com.blankj.utilcode.util.ToastUtils;

import razerdp.basepopup.BasePopupWindow;


/**
 * 功能:  弹窗
 *
 * @author zjn
 * @date 2020/9/14 0014
 * @email:168455992@qq.com
 */

public abstract class BasePopup extends BasePopupWindow {

    public BasePopup(Context context) {
        super(context);
    }


    /**
     * 路由跳转回传至
     *
     * @param path
     */
    public void routeActivity(String path, int code, Activity activity) {
        ARouter.getInstance().build(path)
                .navigation(activity, code);
    }


    /**
     * 路由跳转
     *
     * @param path
     */
    public void routeActivity(String path) {
        ARouter.getInstance().build(path)
                .navigation();
    }

    /**
     * 路由跳转带参数
     *
     * @param path
     * @param bundle
     */
    public void routeActivity(String path, Bundle bundle) {
        ARouter.getInstance().build(path)
                .with(bundle)
                .navigation();
    }
    /**
     * @param msg
     */
    public void showToast(String msg) {
        ToastUtils.showShort(msg);
    }

    /**
     * 显示键盘
     * @param context
     * @param view
     */
    public static void showInputMethod(Context context, View view) {
        InputMethodManager im = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
        im.showSoftInput(view, 0);
    }
    //隐藏虚拟键盘
    public static void HideKeyboard(View v){
        InputMethodManager imm = ( InputMethodManager) v.getContext( ).getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm.isActive()) {
            imm.hideSoftInputFromWindow( v.getApplicationWindowToken() , 0 );
        }
    }


}
