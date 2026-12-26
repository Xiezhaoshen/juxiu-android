package com.benben.frame.wallet.binding;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.BindingAccDetailsBean;
import com.benben.frame.wallet.databinding.ActivityBindingAccBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;


/**
 * @Author yangxin
 * @Description 绑定账号
 * @CreateTime 2021/6/29 9:09
 * @E-Mail try2017yx@163.com
 * @Version 1.0
 */
@Route(path = RoutePathCommon.ACTIVITY_BINDING_ACC)
public class BindingAccActivity extends BaseMVPActivity<ActivityBindingAccBinding> {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_binding_acc;
    }

    @Override
    protected void onInitView() {
        getBindInfo();
    }

    private void getBindInfo() {

        mPresenter.addGet2(BaseRequestApi.URL_WALLET, null, new ICallback<BindingAccDetailsBean>() {
            @Override
            public void onSuccess(BindingAccDetailsBean response) {
                if (response.getWxIsBind() == 1) {
                    mBinding.tvWx.setRightText(getResources().getString(R.string.binding));
                }
                if (response.getZfbIsBind() == 1) {
                    mBinding.tvAli.setRightText(getResources().getString(R.string.binding));
                }

                if (response.getCardIsBind() == 1) {
                    mBinding.tvWx.setRightText(getResources().getString(R.string.binding));
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvAli, o -> {
            openActivity(BindingAliPayActivity.class);
        });
        click(mBinding.tvWx, o -> {
            openActivity(BindingWxPayActivity.class);
        });

        click(mBinding.tvBank, o -> {
            routeActivity(RoutePathCommon.ACTIVITY_BINDING_BANK_PAY);
        });
    }

    @Override
    protected boolean isUseEventBus() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        if (event.getType() == MessageEvent.BIND_WITHDRAW_ACCOUNT) {
            getBindInfo();
        }
    }
}
