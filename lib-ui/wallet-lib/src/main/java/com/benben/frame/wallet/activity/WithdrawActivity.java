package com.benben.frame.wallet.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.BenBenTools;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.WebViewActivity;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.UserRequestUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.WalletRequestApi;
import com.benben.frame.wallet.bean.BindingAccDetailsBean;
import com.benben.frame.wallet.binding.BindingAliPayActivity;
import com.benben.frame.wallet.binding.BindingBankPayActivity;
import com.benben.frame.wallet.binding.BindingWxPayActivity;
import com.benben.frame.wallet.databinding.ActivityWithdrawBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;

import java.util.HashMap;
import java.util.Map;


/**
 * @Author : mi
 * @Time : On 2021/6/7 10:55
 * @Description : 提现
 */
@Route(path = RoutePathCommon.ACTIVITY_WITHDRAW)
public class WithdrawActivity extends BaseMVPActivity<ActivityWithdrawBinding> {
    private int type = 0;//1微信，2支付宝，3银行卡
    private UserInfo myMoneyBean;
    private BindingAccDetailsBean bindingAccDetailsBean;
    private UserInfo userInfo;
    private String minMoney = "100";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_withdraw;
    }

    @Override
    protected void onInitView() {

    }

    @Override
    protected void onEvent() {
        mBinding.bar.setOnRightClick(() -> {
            getConfig("userWithdraw", "withdrawalRule");
        });
        /*明细*/
        click(mBinding.tvWithdrawRecords, o -> {
            routeActivity(RoutePathCommon.ACTIVITY_WITHDRAW_DETAIL);
        });
        click(mBinding.tvWithdraw, o -> {
            withdraw();
        });
        click(mBinding.tvAll, o -> {
            if (userInfo != null)
                mBinding.edtMoney.setText(BenBenTools.num(userInfo.getDiamondNum()) + "");
        });
        click(mBinding.rbWechat, o -> {
            selectorLogic(2);
        });
        click(mBinding.rbAli, o -> {
            selectorLogic(1);
        });
        click(mBinding.rbBank, o -> {
            selectorLogic(3);
        });
    }

    public void getWithdraw() {
        UserRequestUtils.getInstance(mPresenter).getUserInfo(AccountManger.getInstance().getUserId(), new ICallback<UserInfo>(false) {
            @Override
            public void onSuccess(UserInfo response) {
                userInfo = response;
                mBinding.edtMoney.setHint("可提现星钻" + BenBenTools.num(response.getDiamondNum()) + "");
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });


        mPresenter.addGet2(BaseRequestApi.URL_WALLET, null, new ICallback<BindingAccDetailsBean>() {


            @Override
            public void onSuccess(BindingAccDetailsBean response) {
                bindingAccDetailsBean = response;
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    private void withdraw() {
        if (AccountManger.getInstance().getUserInfo() == null) {
            ToastUtils.showShort("未登录，请先登录");
            return;
        }
        if (type == 0) {
            toast("请选择提现方式");
            return;
        }

        //TODO 暂时先去掉
//        boolean isRealAuth = realAuthDialog();
//        if (isRealAuth) {
//            return;
//        }
        String money = mBinding.edtMoney.getText().toString();
        if (TextUtils.isEmpty(money)) {
            toast(getResources().getString(R.string.please_input_withdraw_money));
            return;
        }
        try {
            double parsed = Double.parseDouble(money);
//            if (parsed < 10000) {
//                toast("满10000才可以提现");
//                return;
//            }

            double parsed1 = Double.parseDouble(userInfo.getDiamondNum());
            Log.e("提现", "提现：" + parsed + "  余额：" + parsed1);
            if (parsed > parsed1) {
                toast(getResources().getString(R.string.blance_no));
                return;
            }
        } catch (Exception e) {

        }
        if (type == 1) {
            if (1 != bindingAccDetailsBean.getZfbIsBind()) {
                openActivity(BindingAliPayActivity.class);
                toast(getString(R.string.please_binding_alipay));
                return;
            }
        }
        if (type == 2) {
            if (1 != bindingAccDetailsBean.getWxIsBind()) {
                toast(getResources().getString(R.string.please_binding_wx));
                return;
            }
        }
        if (type == 3) {
            if (1 != bindingAccDetailsBean.getCardIsBind()) {
                openActivity(BindingBankPayActivity.class);
                toast("请先绑定银行卡");
                return;
            }
        }
        showWithdrawData();
    }

    private void showWithdrawData() {
        Map<String, Object> params = new HashMap<>();
        params.put("integralNum", mBinding.edtMoney.getText().toString());
        params.put("type", type);
        mPresenter.addPost2(WalletRequestApi.URL_WITHDRAW, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                Bundle bundle = new Bundle();
                String typeName = "";
                if (type == 1) {
                    typeName = "支付宝";
                } else if (type == 2) {
                    typeName = "微信";
                } else {
                    typeName = "银行卡";
                }
                bundle.putString("type", typeName);
                bundle.putString("money", mBinding.edtMoney.getText().toString());
                openActivity(SubmitReviewActivity.class, bundle);
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void selectorLogic(int i) {
        type = i;
        mBinding.ivWxCheck.switchover(i == 2);
        mBinding.ivAliCheck.switchover(i == 1);
        mBinding.ivBankCheck.switchover(i == 3);
    }

    @Override
    protected void onResume() {
        super.onResume();
        getWithdraw();
        getConfig("userWithdraw", "withdrawRatio");
        getConfig("moneyConvert", "moneyToDiamond");
    }


    public void getConfig(String configGroup, String configName) {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                .addParam("configGroup", configGroup)
                .addParam("configName", configName)
                .build().getAsync(new ICallback<ConfigValueBean>() {
                    @Override
                    public void onSuccess(ConfigValueBean response) {
                        if (response == null) {
                            return;
                        }

                        if (response.getConfigName().equals("moneyToDiamond")) {
                            mBinding.tvMinMoney.setText("提现比例：1人民币=" + response.getConfigValue() + "星钻,");
                            if (!TextUtils.isEmpty(response.getConfigValue())) {
                                minMoney = response.getConfigValue();
                            }
                        } else if (response.getConfigName().equals("withdrawRatio")) {
                            mBinding.tvRatio.setText("提现收取 " + response.getConfigValue() + "% 的手续费");
                        } else if (response.getConfigName().equals("withdrawalRule")) {
                            Intent intent = new Intent(mActivity, WebViewActivity.class);
                            intent.putExtra("title", "提现说明");
                            intent.putExtra("url", response.getConfigValue());
                            mActivity.startActivity(intent);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }
}
