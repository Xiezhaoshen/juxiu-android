package com.benben.frame.login;

import android.text.method.PasswordTransformationMethod;

import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserData;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.login.databinding.ActivityIdLoginBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;

public class LoginIdActivity extends BaseMVPActivity<ActivityIdLoginBinding> {
    @Override
    protected int onLayoutId() {
        return R.layout.activity_id_login;
    }

    @Override
    protected void onInitView() {
        mBinding.editPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    @Override
    protected void onEvent() {
        mBinding.tvLoginType.setOnClickListener(v -> {
            ForgetPasswordActivity.toIntent(this, false);
        });
        mBinding.tvLogin.setOnClickListener(v -> idLogin());
        click(mBinding.tvRegistrationProtocol, o -> {
            getConfig(getResources().getString(R.string.agreement_user), "registrationAgreement", "registrationAgreement");
        });
        click(mBinding.tvRivacyProtocol, o -> {
            getConfig(getResources().getString(R.string.agreement_private), "privacyAgreement", "privacyAgreement");
        });
    }

    private void idLogin() {
        if (!mBinding.cbTreaty.isCheck()) {
            showToast(getResources().getString(R.string.agree_agreement));
            return;
        }
        String account = mBinding.edtPhone.getText().toString().trim();
        String password = mBinding.editPassword.getText().toString().trim();
        if (account.isEmpty()) {
            toast("请输入炬秀直播ID");
            return;
        }
        if (password.isEmpty()) {
            toast("请输入密码");
            return;
        }
        ProRequest.get(this)
                .addParam("showId", account)
                .addParam("password", password)
                .setUrl(BaseRequestApi.URL_ID_LOGIN)
                .build()
                .postAsync(new ICallback<UserData>() {
                    @Override
                    public void onSuccess(UserData response) {
                        saveUserInfo(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    private void getConfig(String title, String name, String group) {
        AgreementUtils.getConfigByGroup(this, title, name, group);
    }

    private void saveUserInfo(UserData response) {
        AccountManger.getInstance().setUserInfo(response.getUserInfo(), response.getToken());
        if (AccountManger.getInstance().getUserInfo().getSex() == 0) {
            openActivity(ChooseSexActivity.class);
        } else {
            routeActivity(RoutePathCommon.ACTIVITY_MAIN);
        }
        finish();
    }
}
