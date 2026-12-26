package com.benben.dialog;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.widget.R;
import com.benben.widget.databinding.PopSuccessBinding;
import com.lxj.xpopup.core.CenterPopupView;

public class SuccessPop extends CenterPopupView {

    private PopSuccessBinding mBinding;

    public SuccessPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_success;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopSuccessBinding.bind(getPopupImplView());
        mBinding.tvSubmit.setOnClickListener(view -> dismiss());
    }
}
