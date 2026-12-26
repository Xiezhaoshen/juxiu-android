package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.databinding.PopPatStartBinding;
import com.lxj.xpopup.core.CenterPopupView;

public class PatStartPop extends CenterPopupView {
    public PatStartPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_pat_start;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        PopPatStartBinding mBinding = PopPatStartBinding.bind(getPopupImplView());
        mBinding.ivClose.postDelayed(this::dismiss, 2500);
        mBinding.ivClose.setOnClickListener(view -> dismiss());
    }
}
