package com.benben.frame.wallet.activity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.ActivitySubmitReviewBinding;
import com.benben.mvp.BaseMVPActivity;


/**
 * @Author : mi
 * @Time : On 2021/8/2 14:35
 * @Description : 提现申请成功
 */
@Route(path = RoutePathCommon.ACTIVITY_SUBMIT_REVIEW)
public class SubmitReviewActivity extends BaseMVPActivity<ActivitySubmitReviewBinding> {

    @Override
    protected int onLayoutId() {
        return R.layout.activity_submit_review;
    }

    @Override
    protected void onInitView() {
        String type = getIntent().getStringExtra("type");
        String money = getIntent().getStringExtra("money");

        mBinding.tvType.setText(type);
        mBinding.tvAmount.setText(money);
    }

    @Override
    protected void onEvent() {
        mBinding.sure.setOnClickListener(view -> {
            routeActivity(RoutePathCommon.ACTIVITY_MAIN);
        });
    }
}
