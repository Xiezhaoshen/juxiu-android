package com.phyl.app.frame.dialog;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.dialog.BaseBindingDialog;
import com.phyl.app.R;
import com.phyl.app.databinding.DialogPublishBinding;
import com.phyl.app.frame.ui.publish.PublishActivity;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/17
 * Time: 1:51 下午
 * 项目名称：base-demo
 * 类名称：PublishDialog
 */
public class PublishDialog extends BaseBindingDialog<DialogPublishBinding> {
    public PublishDialog(@NonNull Context context) {
        super(context);
    }

    @Override
    protected void initView() {
        binding.ivClose.setOnClickListener(v -> dismiss());
        binding.ivPicture.setOnClickListener(v -> {
            PublishActivity.toIntent(getContext(), 1);
            dismiss();
        });
        binding.tvPicture.setOnClickListener(v -> {
            PublishActivity.toIntent(getContext(), 1);
            dismiss();
        });
        binding.ivVideo.setOnClickListener(v -> {
            PublishActivity.toIntent(getContext(), 2);
            dismiss();
        });
        binding.tvVideo.setOnClickListener(v -> {
            PublishActivity.toIntent(getContext(), 2);
            dismiss();
        });
    }

    @Override
    protected int getLayoutId() {
        return R.layout.dialog_publish;
    }
}
