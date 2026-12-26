package com.phyl.app.frame.ui.home.activity;

import com.phyl.app.R;
import com.phyl.app.databinding.ActivityReviewProgressBinding;
import com.benben.mvp.BaseMVPActivity;

public class ReviewProgressActivity extends BaseMVPActivity<ActivityReviewProgressBinding> {

    @Override
    protected int onLayoutId() {
        return R.layout.activity_review_progress;
    }

    @Override
    protected void onInitView() {
        mBinding.tvStep1.setSelected(true);
        mBinding.viewStep1.setSelected(true);
    }

    @Override
    protected void onEvent() {

    }
}