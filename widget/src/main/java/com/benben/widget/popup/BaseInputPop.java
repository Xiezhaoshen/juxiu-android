package com.benben.widget.popup;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.PopupWindow;

/**
 * @author ： I5
 * time    ： 2021/11/4
 * package_name : com.example.framwork.popup
 * usefuless    : EasyLoseWeight
 */
public abstract class BaseInputPop<T extends BasPop, D extends Object> extends BasPop<T, D> {

    public BaseInputPop(Activity activity) {
        super(activity);
    }

    @Override
    protected void initViews(View view, T popup) {
        //带有输入框的
        if (getPopupWindow() != null) {
            getPopupWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        } else {
            setSoftInputMode(PopupWindow.INPUT_METHOD_NEEDED);
            setInputMethodMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        }
        super.initViews(view, popup);
    }

    @Override
    public void onDismiss() {
        hideKeyboard();
        super.onDismiss();
    }

    /**
     * 延迟一段时间执行
     */
    protected void postDelayed(Runnable runnable, long delayMillis) {
        if (mContentView != null) {
            mContentView.postDelayed(runnable, delayMillis);
        }
    }

    /**
     * 打开软键盘
     */
    protected void showSoftInput(final EditText view) {
        postDelayed(() -> {
            InputMethodManager mInputMethodManager = (InputMethodManager) mActivity.getSystemService(mActivity.INPUT_METHOD_SERVICE);
            mInputMethodManager
                    .showSoftInput(view, InputMethodManager.SHOW_FORCED);
        }, 2000);

    }

    /**
     * 隐藏软键盘
     */
    public void hideKeyboard() {
        View view = mActivity.getCurrentFocus();
        if (view == null) {
            return;
        }
        InputMethodManager manager = (InputMethodManager) view.getContext()
                .getSystemService(Context.INPUT_METHOD_SERVICE);
        if (manager == null) {
            return;
        }
        manager.hideSoftInputFromWindow(view.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
    }
}
