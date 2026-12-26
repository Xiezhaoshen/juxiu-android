package com.phyl.app.frame.ui.home.activity;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityCoalitionBinding;
import com.benben.mvp.BaseMVPActivity;


/**
 * 大学生创业联盟
 */
public class CoalitionActivity  extends BaseMVPActivity<ActivityCoalitionBinding> {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_coalition;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("大学生创业联盟");
    }

    @Override
    protected void onEvent() {
        mBinding.tvConfirm.setOnClickListener(v -> {
            finish();
        });
    }
}