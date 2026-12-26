package com.benben.dialog;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;

import com.benben.widget.R;
import com.benben.widget.databinding.DialogPermissionHintBinding;

public class PermissionHintDialog extends BindingBaseDialog<DialogPermissionHintBinding> {

    private String title;

    public PermissionHintDialog(Activity activity, String title) {
        super(activity, R.style.BottomAnimDialogStyle);
        setWindow(Gravity.TOP);
        this.title = title;
        initMyView();
    }

    public void setTitle(String title) {
        this.title = title;
        mBinding.dsTv.setText(title);
    }

    @Override
    protected int getLayoutId() {
        return R.layout.dialog_permission_hint;
    }

    @Override
    protected void initView() {

    }

    protected void initMyView() {
        mBinding.dsTv.setText(title);
        mBinding.fl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }


}
