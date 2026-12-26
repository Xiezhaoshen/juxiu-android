package com.phyl.app.frame.ui.mine.activity;

import android.content.Intent;
import android.view.View;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.common.BigDecimalUtils;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.databinding.ActivityMyServerBinding;
import com.phyl.app.frame.ui.mine.bean.CustomerServerBean;
import com.benben.frame.wallet.pop.AddWxPop;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.tencent.qcloud.tuikit.tuichat.bean.ChatInfo;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatActivity;

/**
 * 我的客服
 */
@Route(path = RoutePathCommon.ACTIVITY_SERVER)
public class MyServerActivity extends BaseMVPActivity<ActivityMyServerBinding> {
    private CustomerServerBean response;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_server;
    }

    @Override
    protected void onInitView() {
        int isMaster = AccountManger.getInstance().getUserInfo().getIsMaster();
        if (isMaster == 1) {
            mBinding.clMyServer.setVisibility(View.VISIBLE);
        }
        getCustomerService();
    }

    @Override
    protected void onEvent() {
        mBinding.tvWxServer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (response != null) {
                    String wechatCustomerServiceNo = response.getWechatCustomerServiceNo();
                    String wechatCustomerService = response.getWechatCustomerService();
                    AddWxPop addWxPop = new AddWxPop(v.getContext(), wechatCustomerServiceNo, wechatCustomerService);
                    addWxPop.showPopupWindow();
                }
            }
        });
        mBinding.clMyServer.setOnClickListener(v -> {
            if (response != null) {
                Intent intent = new Intent(ActivityUtils.getTopActivity(), TUIC2CChatActivity.class);
                intent.putExtra("chatId", response.getPlatformCustomerService());
                intent.putExtra("chatName", "在线客服");
                intent.putExtra("chatType", ChatInfo.TYPE_C2C);
                startActivity(intent);
            }
        });
        mBinding.clVipServer.setOnClickListener(v1 -> {
            if (response != null && ObjectUtils.isNotEmpty(response.getVipCustomerService())) {
                Intent intent = new Intent(ActivityUtils.getTopActivity(), TUIC2CChatActivity.class);
                intent.putExtra("chatId", response.getVipCustomerService());
                intent.putExtra("chatName", "VIP客服");
                intent.putExtra("chatType", ChatInfo.TYPE_C2C);
                startActivity(intent);
            }
        });
        mBinding.clMasterServer.setOnClickListener(v -> {
            if (response != null && ObjectUtils.isNotEmpty(response.getMasterCustomerService())) {
                Intent intent = new Intent(ActivityUtils.getTopActivity(), TUIC2CChatActivity.class);
                intent.putExtra("chatId", response.getVipCustomerService());
                intent.putExtra("chatName", "专属客服");
                intent.putExtra("chatType", ChatInfo.TYPE_C2C);
                startActivity(intent);
            }
        });
    }

    private void getCustomerService() {
        mPresenter.addGet2(BaseRequestApi.URL_CUSTOMER_SERVICE_CONFIG, new ICallback<CustomerServerBean>() {
            @Override
            public void onSuccess(CustomerServerBean response) {
                MyServerActivity.this.response = response;
                String vipGrade = response.getVipGrade();
                String consumeLevel = AccountManger.getInstance().getUserInfo().getConsumeLevel();
                if (ObjectUtils.isNotEmpty(vipGrade) && ObjectUtils.isNotEmpty(consumeLevel)) {
                    int compare = BigDecimalUtils.compare(vipGrade, consumeLevel);
                    if (compare < 1) {
                        mBinding.clVipServer.setVisibility(View.VISIBLE);
                    }
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
