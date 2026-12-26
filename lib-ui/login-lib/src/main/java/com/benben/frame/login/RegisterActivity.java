package com.benben.frame.login;

import static com.benben.frame.base.BaseRequest.CodePresenter.getCodeType;

import android.content.Context;
import android.content.Intent;
import android.text.method.PasswordTransformationMethod;
import android.view.View;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.BenBenTools;
import com.benben.frame.LoginRequestApi;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.UserData;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.login.databinding.ActivityRegisterBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * 注册界面 004
 */
@Route(path = RoutePathCommon.ACTIVITY_REGISTER)
public class RegisterActivity extends BaseMVPActivity<ActivityRegisterBinding> {
    private boolean isEmail;

    public static void toIntent(Context context, boolean isEmail) {
        Intent intent = new Intent(context, RegisterActivity.class);
        intent.putExtra("isEmail", isEmail);
        context.startActivity(intent);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_register;
    }

    @Override
    protected void onInitView() {
        isEmail = getIntent().getBooleanExtra("isEmail", false);
        CodePresenter.getInstance().init(mPresenter, mBinding.code, mBinding.tvLoginGetCode);
        mBinding.llPhoneEdit.setVisibility(isEmail ? View.GONE : View.VISIBLE);
        mBinding.edtPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvAgreement, o -> getConfig(getResources().getString(R.string.agreement_user), "registrationAgreement", "registrationAgreement"));
        click(mBinding.tvPrivacyProtocol, o -> getConfig(getResources().getString(R.string.agreement_private), "privacyAgreement", "privacyAgreement"));
        click(mBinding.tvRegister, o -> register());
        click(mBinding.llytAgree, o -> mBinding.ivAgreeCheck.switchover());
        click(mBinding.llRegisterGoLogin, o -> finish());
        click(mBinding.tvLoginGetCode, o -> {
            if (!isEmail && !mBinding.edtPhone.checkPhone()) {
                return;
            }
            CodePresenter.getInstance().codeRequest(mBinding.edtPhone.getText().toString().trim(), "1");
        });
    }

    /**
     * 注册协议
     */
    private void getConfig(String title, String name, String group) {
        AgreementUtils.getConfigByGroup(this, title, name, group);
    }

    /**
     * 注册
     */
    private void register() {
        if (!mBinding.ivAgreeCheck.isCheck()) {
            showToast(getResources().getString(R.string.agree_agreement));
            return;
        }
        if (!isEmail && !mBinding.edtPhone.checkPhone()) {
            return;
        }
        if (!mBinding.edtPassword.checkPassword()) {
            return;
        }
        registerRequest();
    }

    private void registerRequest() {
        Map<String, Object> params = new HashMap<>();
        params.put("mobile", mBinding.edtPhone.getPhone());
        params.put("captcha", mBinding.code.getText().toString().trim());
        params.put("client", 1);
        params.put("password", mBinding.edtPassword.getPassword());
        params.put("inviteCode", mBinding.edtCode.getText());
        params.put("event", getCodeType("1"));
        params.put("cid", "");
        mPresenter.addPost2(LoginRequestApi.URL_REGISTER, params, new ICallback<UserData>() {
            @Override
            public void onSuccess(UserData response) {
                toast(getResources().getString(R.string.login2_register_success));
                AccountManger.getInstance().setUserInfo(response.getUserInfo(), response.getToken());
                ActivityUtils.finishActivity(LoginActivity.class);
                openActivity(ChooseSexActivity.class);
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    public void release() {
        super.release();
        mBinding.tvLoginGetCode.cancelTimeDead();
    }
}