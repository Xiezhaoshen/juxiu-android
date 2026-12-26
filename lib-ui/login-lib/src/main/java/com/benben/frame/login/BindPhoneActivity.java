package com.benben.frame.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;

import com.benben.basecommon.BenBenTools;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.LoginRequestApi;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.UserData;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.login.databinding.ActivityBindPhoneBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.ToastUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;


/**
 * @Author : Ben
 * @Time : On 2021/6/25 14:18
 * @Description : BindPhoneActivity
 */
public class BindPhoneActivity extends BaseMVPActivity<ActivityBindPhoneBinding> {

    private boolean isEmail;

    public static void toIntent(Context context, boolean isEmail, String openId, int loginType) {
        Intent intent = new Intent(context, BindPhoneActivity.class);
        intent.putExtra("openId", openId);
        intent.putExtra("loginType", loginType);
        intent.putExtra("isEmail", isEmail);
        context.startActivity(intent);
    }

    String openId;
    int loginType;//0':QQ,'1':微信,'2':微博,'3':ios,'5':Facebook,'6':Apple,'7':Google Account

    @Override
    protected int onLayoutId() {
        return R.layout.activity_bind_phone;
    }

    @Override
    protected void onInitView() {
        Intent intent = this.getIntent();
        Bundle bundle = intent.getExtras();
        openId = bundle.getString("openId");
        loginType = bundle.getInt("loginType");
        isEmail = getIntent().getBooleanExtra("isEmail", false);
        CodePresenter.getInstance().init(mPresenter, mBinding.code, mBinding.tvLoginGetCode);

        mBinding.edtPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvLoginGetCode, o -> {
            getCode();
        });

        click(mBinding.tvBindSubmit, o -> {
            submit();
        });

        click(mBinding.tvRegistrationProtocol, o -> {
            getConfig(getResources().getString(R.string.agreement_user), "registrationAgreement", "registrationAgreement");
        });
        click(mBinding.tvRivacyProtocol, o -> {
            getConfig(getResources().getString(R.string.agreement_private), "privacyAgreement", "privacyAgreement");
        });
        click(mBinding.llAgree, o ->
                mBinding.cbTreaty.switchover());
    }

    /**
     * 注册协议
     */
    private void getConfig(String title, String name, String group) {
        AgreementUtils.getConfigByGroup(this, title, name, group);
    }

    private void submit() {

        KeyboardUtils.hideSoftInput(this);
        if (!mBinding.cbTreaty.isCheck()) {
            showToast(getResources().getString(R.string.agree_agreement));
            return;
        }

        String mCode = mBinding.code.getText().toString().trim();
        if (!isEmail && !mBinding.edtPhone.checkPhone()) {
            return;
        }
        if (isEmail && !BenBenTools.isEmail(mBinding.edtEmail.getText().toString().trim())) {
            toast(getResources().getString(R.string.email_erro));
            return;
        }

        if (TextUtils.isEmpty(mCode)) {
            ToastUtils.showShort(mBinding.code.getHint().toString().trim());
            return;
        }


        if (!mBinding.edtPassword.checkPassword()) {
            return;
        }

        bindPhone();
    }

    private void bindPhone() {
        Map<String, Object> params = new HashMap<>();
        params.put("captcha", mBinding.code.getText().toString().trim());
        params.put("event", CodePresenter.getCodeType("5"));
        params.put("mobile", mBinding.edtPhone.getPhone());
        params.put("unionID", openId);
        params.put("type", loginType);
        params.put("client", 1);
        params.put("platform", 1); // 	平台类型(0-QQ 1-微信)
        params.put("password", mBinding.edtPassword.getPassword().toString());
        if (!TextUtils.isEmpty(mBinding.edBindInvite.getText().toString().trim()))
            params.put("invitationCode", mBinding.edBindInvite.getText().toString().trim());
        mPresenter.addPost2(LoginRequestApi.URL_BIND_PHONE, params, new ICallback<UserData>() {
            @Override
            public void onSuccess(UserData response) {
                AccountManger.getInstance().setUserInfo(response.getUserInfo(), response.getToken());
                EventBus.getDefault().post(new MessageEvent(MessageEvent.BACK_HOME));
                if (AccountManger.getInstance().getUserInfo().getSex() == 0) {
                    openActivity(ChooseSexActivity.class);
                } else {
                    routeActivity(RoutePathCommon.ACTIVITY_MAIN);
                }
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void getCode() {
        if (!isEmail && !mBinding.edtPhone.checkPhone()) {
            return;
        }
        if (isEmail && !BenBenTools.isEmail(mBinding.edtEmail.getText().toString().trim())) {
            toast(getResources().getString(R.string.email_erro));
            return;
        }
        CodePresenter.getInstance().codeRequest(mBinding.edtPhone.getText().toString().trim(), "5");
    }


    @Override
    public void release() {
        super.release();
        mBinding.tvLoginGetCode.cancelTimeDead();
    }
}
