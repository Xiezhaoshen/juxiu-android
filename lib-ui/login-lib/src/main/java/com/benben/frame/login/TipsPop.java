package com.benben.frame.login;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

import androidx.databinding.DataBindingUtil;

import com.benben.frame.login.databinding.PopTipsBinding;

public class TipsPop extends PopupWindow {
    private Activity mContext;

    private PopTipsBinding mBinding;

    private String bili;
    public TipsPop(Activity context,String bili) {
        this.mContext = context;
        this.bili = bili;
        initView();
    }


    public void initView() {
        View view = LayoutInflater.from(mContext).inflate(R.layout.pop_tips, null);
        mBinding = DataBindingUtil.bind(view);
        // 导入布局
        this.setContentView(view);
        //防止事件穿透，但是会点击外部消失
        setFocusable(true);
        // 设置宽高自适应
        this.setWidth(WindowManager.LayoutParams.MATCH_PARENT);
        this.setHeight(WindowManager.LayoutParams.MATCH_PARENT);
        //默认不可点击外部
        this.setOutsideTouchable(false);
        final ColorDrawable dw = new ColorDrawable(0x0000000);
        setBackgroundDrawable(dw);

    }


    public void show() {
        if (!isShowing()) {
            setBackground(0.7f);
            showAtLocation(mContext.getWindow().getDecorView(), Gravity.CENTER, 0, 0);
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        setBackground(1);
    }

    private void setBackground(float alpha) {
        WindowManager.LayoutParams lp1 = mContext.getWindow().getAttributes();
        lp1.alpha = alpha;
        mContext.getWindow().setAttributes(lp1);
    }



}
