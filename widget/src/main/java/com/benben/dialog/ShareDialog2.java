package com.benben.dialog;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.benben.widget.databinding.DialogShare2Binding;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/23
 * Time: 15:57
 * 项目名称：base-demo
 * 类名称：ShareDialog2
 */
public class ShareDialog2 extends BaseBindingDialog<DialogShare2Binding>{
    ShareListener shareListener;

    public void setShareListener(ShareListener shareListener) {
        this.shareListener = shareListener;
    }

    public ShareDialog2(@NonNull Context context) {
        super(context);
    }

    @Override
    public boolean isShowBackground() {
        return true;
    }

    @Override
    protected void initView() {
        setOpenBackgroundClick(true);
        binding.llWx.setOnClickListener(v -> {
            if (shareListener != null) shareListener.wx();
        });
        binding.llWxC.setOnClickListener(v -> {
            if (shareListener != null) shareListener.wxCircle();
        });
        binding.llClose.setOnClickListener(v -> dismiss());
    }

    @Override
    protected int getLayoutId() {
        return R.layout.dialog_share2;
    }

    public interface  ShareListener{

        void wx();

        void wxCircle();

    }
}
