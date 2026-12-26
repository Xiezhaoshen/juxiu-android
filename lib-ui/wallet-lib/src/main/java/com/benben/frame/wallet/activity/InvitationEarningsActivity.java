package com.benben.frame.wallet.activity;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.InvitationEarningsAdapter;
import com.benben.frame.wallet.databinding.ActivityInvitationEarningsBinding;
import com.benben.mvp.BaseMVPActivity;

/**
 * 邀请收益排行  邀请推荐值  邀请的人
 */
public class InvitationEarningsActivity extends BaseMVPActivity<ActivityInvitationEarningsBinding> {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_invitation_earnings;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("邀请收益排行");
        initAdapter();
    }

    private void initAdapter() {
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        InvitationEarningsAdapter invitationEarningsAdapter = new InvitationEarningsAdapter();
        mBinding.rvContent.setAdapter(invitationEarningsAdapter);
    }

    @Override
    protected void onEvent() {
    
    }
}