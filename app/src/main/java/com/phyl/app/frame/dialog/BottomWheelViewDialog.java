package com.phyl.app.frame.dialog;

import android.content.Context;
import android.text.TextUtils;

import com.phyl.app.R;
import com.phyl.app.databinding.DialogWheelviewBinding;
import com.benben.dialog.BaseCommonBottomDialog;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/29
 * Time: 16:33
 * 项目名称：base-demo
 * 类名称：BottomWhellViewDialog
 */
public class BottomWheelViewDialog extends BaseCommonBottomDialog<DialogWheelviewBinding> {
   private String title;


    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public BottomWheelViewDialog(Context context) {
        super(context);
    }

    @Override
    protected void initView() {
        if(TextUtils.isEmpty(title))
            binding.tvTitle.setText(title);
        binding.tvCancel.setOnClickListener(v -> dismiss());
        binding.tvSure.setOnClickListener(v -> {

        });

    }

    @Override
    protected int getLayoutId() {
        return R.layout.dialog_wheelview;
    }
}
