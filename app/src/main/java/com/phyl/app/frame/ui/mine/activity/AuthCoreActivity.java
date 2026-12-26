package com.phyl.app.frame.ui.mine.activity;

import android.util.ArrayMap;

import com.benben.dome.settings.MobileVerificationActivity;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.activity.SigningActivity;
import com.benben.frame.wallet.bean.BindingAccDetailsBean;
import com.benben.frame.wallet.binding.BindingAliPayActivity;
import com.benben.frame.wallet.binding.BindingBankPayActivity;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityAuthCoreBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.share.utils.UMShareUtils;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;

import java.util.Map;

/**
 * 认证中心
 */
public class AuthCoreActivity extends BaseMVPActivity<ActivityAuthCoreBinding> {

    private int wxIsBind;
    private int aliIsBind;

    @Override
    protected void onResume() {
        super.onResume();
        queryAccount();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_auth_core;
    }

    @Override
    protected void onInitView() {
    }

    @Override
    protected void onEvent() {
        //实名认证
        click(mBinding.tvRealName, o -> {
            int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
            if (realNameStatus == 1) {
                AuthFaceOutComeActivity.start(this, 1);
            } else {
                openActivity(RealAuthActivity.class);
            }
        });
        //微信认证
        click(mBinding.tvWxAuth, o -> {
            int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
            if (realNameStatus != 1) {
                ToastUtils.showShort("请先进行实名认证");
                return;
            }
            AppDialogUtils.showTwoBTDialog("提示", wxIsBind == 0 ? "是否进行微信认证？" : "是否更换认证微信账号？", "取消", "确定", () ->
                    UMShareUtils.getInstance().authWx(AuthCoreActivity.this, new UMShareUtils.OnUMLoginListener() {
                        @Override
                        public void loginWXSuccess(String openid) {
                            bindWx(openid);
                        }
                    }));
        });
        //支付宝认证
        click(mBinding.tvZxbAuth, o -> {
            int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
            if (realNameStatus != 1) {
                ToastUtils.showShort("请先进行实名认证");
                return;
            }
            openActivity(BindingAliPayActivity.class);
        });
        //手机号绑定
        click(mBinding.tvBindPhone, o -> {
            MobileVerificationActivity.toIntent(this, 3);
        });
        //绑定银行卡
        click(mBinding.tvBindBank, o -> {
            int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
            if (realNameStatus != 1) {
                ToastUtils.showShort("请先进行实名认证");
                return;
            }
//            if ("已绑定".equals(bankIsBind)) {
//                openActivity(BankCardListActivity.class);
//            } else {
                openActivity(BindingBankPayActivity.class);
//            }
        });
        click(mBinding.tvSign, o -> {
            SigningActivity.start(this);
        });
    }

    private void queryAccount() {
        int realNameStatus = AccountManger.getInstance().getUserInfo().getIsCertification();
        String mobile = AccountManger.getInstance().getUserInfo().getMobile();
        if (realNameStatus == 1) {
            mBinding.tvRealName.setRightText("已实名");
        } else if (realNameStatus == 0) {
            mBinding.tvRealName.setRightHintText("未认证");
        }
        if (ObjectUtils.isNotEmpty(mobile)) {
            mBinding.tvBindPhone.setRightText("已绑定");
        } else {
            mBinding.tvBindPhone.setRightHintText("未绑定");
        }
        Map<String, Object> params = new ArrayMap<>();
        mPresenter.addGet2(BaseRequestApi.URL_WALLET, null, new ICallback<BindingAccDetailsBean>() {
            @Override
            public void onSuccess(BindingAccDetailsBean response) {
                if (response != null) {
                    aliIsBind = response.getZfbIsBind();
                    wxIsBind = response.getWxIsBind();
                    int bankIsBind = response.getCardIsBind();
                    if (wxIsBind == 1) {
                        mBinding.tvWxAuth.setRightText("已绑定");
                    } else {
                        mBinding.tvWxAuth.setRightHintText("未绑定");
                    }
                    if (aliIsBind == 1) {
                        mBinding.tvZxbAuth.setRightText("已绑定");
                    } else {
                        mBinding.tvZxbAuth.setRightHintText("未绑定");
                    }
                    if (bankIsBind == 1) {
                        mBinding.tvBindBank.setRightText("已绑定");
                    } else {
                        mBinding.tvBindBank.setRightHintText("未绑定");
                    }
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void bindWx(String openId) {
        ProRequest.get(this)
                .addParam("openId", openId)
                .setUrl(BaseRequestApi.URL_BIND_WX_OPENID)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("绑定成功");
                        queryAccount();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
