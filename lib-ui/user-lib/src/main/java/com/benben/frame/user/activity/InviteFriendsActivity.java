package com.benben.frame.user.activity;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.InviteFriendsBean;
import com.benben.bean.UserDetailsBean;
import com.benben.frame.user.databinding.ActivityInviteFrientsBinding;
import com.benben.frame.user.pop.InviteCodePop;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

public class InviteFriendsActivity extends BaseMVPActivity<ActivityInviteFrientsBinding> {

    @Override
    protected int onLayoutId() {
        return R.layout.activity_invite_frients;
    }

    @Override
    protected void onInitView() {
        centerTitle.setText("邀请好友");
        initRightTextTitle("规则");
        getInviteInfo();
        getMoneyInfo();
    }



    @Override
    protected void onEvent() {
        mBinding.llMyInvite.setOnClickListener(v -> {
            openActivity(MyInviteFriendsActivity.class);
        });
        mBinding.tvRecharge.setOnClickListener(v -> {
        });

        mBinding.tvDetail.setOnClickListener(v -> {
            openActivity(IncomeRecordsActivity.class);
        });

        mBinding.llShareCode.setOnClickListener(v -> {
            getUserInfo();
        });


        tvRightTitle.setOnClickListener(v -> {
            AgreementUtils.getConfig(this, "邀请规则", 24);
        });
    }


    private void getUserInfo() {
        Map<String, Object> params = new HashMap<>();
        params.put("othUserId", AccountManger.getInstance().getUserInfo().getUserId());
        mPresenter.addPost2(BaseRequestApi.URL_USER_DETAILS,params, new ICallback<UserDetailsBean>() {
            @Override
            public void onSuccess(UserDetailsBean bean) {
                showSharePop(bean);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void showSharePop(UserDetailsBean bean) {
        InviteCodePop inviteCodePop = new InviteCodePop(this,bean);
        inviteCodePop.showPopupWindow();
    }

    private void getMoneyInfo() {
        UserRequestUtils.getInstance(mPresenter).getUserInfo(AccountManger.getInstance().getUserId(),
                new ICallback<UserInfo>() {
                    @Override
                    public void onSuccess(UserInfo response) {
                        mBinding.tvMoney.setText(response.getGold());
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    private void getInviteInfo() {

        Map<String, Object> params = new HashMap<>();
        mPresenter.addPost2(BaseRequestApi.URL_INVITE_DETAILS,params, new ICallback<InviteFriendsBean>() {

            @Override
            public void onSuccess(InviteFriendsBean response) {
                mBinding.tvInviteNumDay.setText(response.getTodayInvitNum());
                mBinding.tvInviteProfitDay.setText(response.getTodayProfit());

                mBinding.tvInviteNumWeek.setText(response.getWeekInvitNum());
                mBinding.tvInviteProfitWeek.setText(response.getWeekProfit());

                mBinding.tvInviteNumAll.setText(response.getAllInvitNum());
                mBinding.tvInviteProfitAll.setText(response.getAllProfit());

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

}