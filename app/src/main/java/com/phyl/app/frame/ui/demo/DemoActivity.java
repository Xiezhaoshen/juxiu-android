package com.phyl.app.frame.ui.demo;

import androidx.annotation.NonNull;
import com.benben.Base.BaseBindingActivity;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityDemoLayoutBinding;

/**
 * author : yzhg
 * 包名: com.benben.frame.ui
 * 时间: 2023-03-30 11:47
 * 描述：
 */
public class DemoActivity extends BaseBindingActivity<DemoPresenter, ActivityDemoLayoutBinding> {



    @NonNull
    @Override
    public DemoPresenter setPresenter() {
        return new DemoPresenter();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_demo_layout;
    }

    @Override
    protected void onInitView() {
        mBinding.butGet.setOnClickListener(v -> {
            mPresenter.requestGet();
        });
    }

    @Override
    protected void onEvent() {

    }
}
