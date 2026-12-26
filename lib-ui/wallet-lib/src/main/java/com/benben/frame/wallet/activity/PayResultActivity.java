package com.benben.frame.wallet.activity;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.databinding.ActivityResultPayLayoutBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.StringUtils;

import org.greenrobot.eventbus.EventBus;


/**
 * author : yzhg
 * 包名: com.benben.shop.ui.activity.pay.result
 * 时间: 2023-03-21 13:47
 * 描述：支付结果页面
 */
public class PayResultActivity extends BaseMVPActivity<ActivityResultPayLayoutBinding> {
    String num;

    public static void newInstance(Context context, String money, String payType, String time, String num) {
        Intent intent = new Intent(context, PayResultActivity.class);
        intent.putExtra("payMoney", money);
        intent.putExtra("payType", payType);
        intent.putExtra("payTime", time);
        intent.putExtra("num", num);
        context.startActivity(intent);
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_result_pay_layout;
    }


    /**
     * pageType : 10001 : 订单支付结果
     */

    private String pageType = "";

    @Override
    protected void onInitView() {
        setPageTypeView();
    }

    private void setPageTypeView() {
        mBinding.tbvTabBar.setTitleText("支付成功");
        mBinding.llOrderResult.setVisibility(View.VISIBLE);
        //获取支付方式
        mBinding.tvPayType.setText(getIntent().getStringExtra("payType"));

        String payMoney = getIntent().getStringExtra("payMoney");
        if (!StringUtils.isEmpty(payMoney)) {
            mBinding.tvAmount.setText(payMoney);
        } else {
            mBinding.tvAmount.setVisibility(View.GONE);
        }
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
        click(mBinding.next, o -> {
            if (!TextUtils.isEmpty(num)) {//  打开钱包
                EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRESH_HOME_MONEY, ""));
//                openActivity(VIPCenterActivity.class);
            }
            finish();
        });
        click(mBinding.homepage,o->{
            EventBus.getDefault().post(new MessageEvent(MessageEvent.REGISTER, ""));
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
    }


}
