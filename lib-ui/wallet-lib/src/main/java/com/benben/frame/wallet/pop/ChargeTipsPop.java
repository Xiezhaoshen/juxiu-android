package com.benben.frame.wallet.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.frame.wallet.R;
import com.lxj.xpopup.core.CenterPopupView;

public class ChargeTipsPop extends CenterPopupView {
    public ChargeTipsPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_charge_tips;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        findViewById(R.id.tv_submit).setOnClickListener(v -> dismiss());
    }
}
