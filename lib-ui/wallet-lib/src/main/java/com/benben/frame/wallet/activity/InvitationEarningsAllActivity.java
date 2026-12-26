package com.benben.frame.wallet.activity;

import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.MyWalletDetailBean;
import com.benben.frame.wallet.databinding.ActivityInvitationEarningsAllBinding;
import com.benben.mvp.BaseMVPActivity;

/**
 * 邀请收益汇总
 */
public class InvitationEarningsAllActivity extends BaseMVPActivity<ActivityInvitationEarningsAllBinding> {

    private MyWalletDetailBean item;
    @Override
    protected int onLayoutId() {
        return R.layout.activity_invitation_earnings_all;
    }

    @Override
    protected void onInitView() {
        item = (MyWalletDetailBean) getIntent().getSerializableExtra("item");
        mBinding.setData(item);
    }

    @Override
    protected void onEvent() {

    }


}