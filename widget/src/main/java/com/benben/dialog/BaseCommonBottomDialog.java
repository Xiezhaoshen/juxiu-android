package com.benben.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Window;
import android.view.WindowManager;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.benben.widget.R;
import com.blankj.utilcode.util.ScreenUtils;


public abstract class BaseCommonBottomDialog<T extends ViewDataBinding> extends Dialog {
    protected T binding;
    public Context context;
    public BaseCommonBottomDialog(Context context) {
        super(context, R.style.BottomDialog);
        this.context = context;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.inflate(LayoutInflater.from(getContext()), getLayoutId(), null, false);
        setContentView(binding.getRoot());
        setWidth();
        this.getWindow().setGravity(getGravity());
        this.getWindow().setWindowAnimations(getAnimations());
        initView();
    }

    public void setWidth() {
        Window o = getWindow();
        WindowManager.LayoutParams lp = o.getAttributes();
        if(!isShowBackground()) {
            lp.dimAmount = 0.0f;
        }
        else lp.dimAmount = 0.6f;
        // x/y坐标
        // lp.x = 100;
        // lp.y = 100;
        lp.width = ScreenUtils.getScreenWidth();
        o.setAttributes(lp);
    }

    public boolean isShowBackground(){
        return true;
    }
    protected int getAnimations() {
        return R.style.BottomDialog_Animation;
    }

    protected int getGravity() {
        return Gravity.BOTTOM;
    }

    protected abstract void initView();


    protected abstract int getLayoutId();





}
