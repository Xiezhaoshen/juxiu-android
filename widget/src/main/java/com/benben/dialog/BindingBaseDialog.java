package com.benben.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.benben.widget.R;


/**
 * @Author : Ben
 * @Time : On 2021/8/5 17:22
 * @Description : dialog基类
 */
public abstract class BindingBaseDialog<T extends ViewDataBinding> extends Dialog {
    public Activity mActivity;
    protected T mBinding;
    protected View view;

    public BindingBaseDialog(Activity activity) {
        super(activity, R.style.NormalDialogStyle);
        mActivity = activity;
        view = LayoutInflater.from(mActivity).inflate(getLayoutId(), null);
        
        mBinding = DataBindingUtil.bind(view);
        setContentView(view);
        initView();
        setWindow(Gravity.CENTER);
    }

    public BindingBaseDialog(Activity activity, int style) {
        super(activity, style);
        mActivity = activity;
        view = LayoutInflater.from(mActivity).inflate(getLayoutId(), null);

        mBinding = DataBindingUtil.bind(view);
        setContentView(view);
        initView();
        setWindow(Gravity.CENTER);
    }

    /**
     *
     */
    public void setWindow(int gravity) {
        Window window = this.getWindow();
        if (window != null) {
            window.setGravity(gravity);
            WindowManager.LayoutParams lp = window.getAttributes();
            lp.width = WindowManager.LayoutParams.MATCH_PARENT;
            window.setAttributes(lp);
        }
    }

    protected abstract int getLayoutId();

    protected abstract void initView();
}
