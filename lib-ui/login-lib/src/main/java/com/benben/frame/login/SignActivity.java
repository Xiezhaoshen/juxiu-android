package com.benben.frame.login;

import com.benben.frame.login.databinding.ActivitySignBinding;
import com.benben.mvp.BaseMVPActivity;

/**
 * 个性签名
 */
public class SignActivity extends BaseMVPActivity<ActivitySignBinding> {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_sign;
    }

    @Override
    protected void onInitView() {

    }

    @Override
    protected void onEvent() {
        mBinding.imgBack.setOnClickListener(v -> {
            finish();
        });
    }
}