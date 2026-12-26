package com.benben.frame.wallet.activity;

import android.content.Context;
import android.content.Intent;

import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.ActivityExchangeSuccessBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;

/**
 * 兑换成功
 */
public class ExchangeSuccessActivity extends BaseMVPActivity<ActivityExchangeSuccessBinding> {

    private int type;

    public static void start(Context context, int type, String num) {
        Intent starter = new Intent(context, ExchangeSuccessActivity.class);
        starter.putExtra("type", type);
        starter.putExtra("num", num);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_exchange_success;
    }

    @Override
    protected void onInitView() {
        type = getIntent().getIntExtra("type", 0);
        String num = getIntent().getStringExtra("num");
        mBinding.tvType.setText(type == 1 ? "星币" : "星钻");
        mBinding.tvAmount.setText(String.format("%s星币", num));
        UserRequestUtils.getInstance(mPresenter).getUserInfo(AccountManger.getInstance().getUserId(), new ICallback<UserInfo>(false) {
            @Override
            public void onSuccess(UserInfo response) {
                AccountManger.getInstance().setUserInfo(response);
                mBinding.tvBalance.setText(String.format("%s星币", response.getIntegralNum()));
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.tvWalther.setOnClickListener(v -> finish());
        mBinding.sure.setOnClickListener(v -> {
            ActivityUtils.finishActivity(UserWalletActivity.class);
            finish();
        });
    }

}
