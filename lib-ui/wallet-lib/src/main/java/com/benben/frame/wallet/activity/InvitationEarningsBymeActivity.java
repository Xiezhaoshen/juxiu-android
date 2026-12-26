package com.benben.frame.wallet.activity;

import android.view.View;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.InvitationEarningsByMeAdapter;
import com.benben.frame.wallet.bean.MyWalletDetailBean;
import com.benben.frame.wallet.bean.YaoqingPeopleBean;
import com.benben.frame.wallet.databinding.ActivityInvitationEarningsBymeBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 *   w0邀请的人
 */
public class InvitationEarningsBymeActivity extends BaseMVPActivity<ActivityInvitationEarningsBymeBinding> {


    private InvitationEarningsByMeAdapter invitationEarningsAdapter;
    private int type;
    private MyWalletDetailBean item;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_invitation_earnings_byme;
    }

    @Override
    protected void onInitView() {
        type = getIntent().getIntExtra("type", 0);
        item = (MyWalletDetailBean) getIntent().getSerializableExtra("item");


        if(type ==0){
            setCenterTitle("邀请的人");
            mBinding.tvMoneyText.setText("邀请人数");
            mBinding.tvMoney.setText(item.getInviteUserCount());
            mBinding.tvUnit.setVisibility(View.GONE);
        }else{
            setCenterTitle("邀请的收益");
            mBinding.tvMoneyText.setText("累计邀请收益");
            mBinding.tvMoney.setText(item.getInviteBalance());
            mBinding.tvMoney.setText("0");
        }

        initAdapter();
    }

    private void initAdapter() {
        invitationEarningsAdapter = new InvitationEarningsByMeAdapter(type);
        mBinding.crvView.setAdapter(invitationEarningsAdapter);
        getData();
    }

    @Override
    protected void onEvent() {

    }

    //获取 内容
        public void getData() {
            //
            Map<String, Object> params = new HashMap<>();
            params.put("type",type); //类型（0，注册时间。1收益排行）
//            params.put("pageNum",1);
//            params.put("pageSize",20);
            mPresenter.addPost2(BaseRequestApi.URL_USERACCOUNT_GETMYINVITEUSER, params, new ICallback<ListBean<YaoqingPeopleBean>>() {

                @Override
                public void onSuccess(ListBean<YaoqingPeopleBean> response) {
                    invitationEarningsAdapter.setNewInstance(response.getRows());

                }

                @Override
                public void onFail(String errorCode, String errorMsg) {


                }
            });
        }


}