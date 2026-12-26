package com.benben.room.pop;

import android.content.Context;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.databinding.PopPatFailBinding;
import com.lxj.xpopup.core.CenterPopupView;

public class PatFailPop extends CenterPopupView {
    public PatFailPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_pat_fail;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        PopPatFailBinding mBinding = PopPatFailBinding.bind(getPopupImplView());
        mBinding.tvSub.setOnClickListener(view -> dismiss());
    }
}
