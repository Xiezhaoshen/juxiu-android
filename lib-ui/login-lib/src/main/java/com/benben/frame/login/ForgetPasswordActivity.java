package com.benben.frame.login;

import static com.benben.frame.base.BaseRequest.CodePresenter.getCodeType;

import android.content.Context;
import android.content.Intent;
import android.text.InputType;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.BenBenTools;
import com.benben.frame.LoginRequestApi;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.login.databinding.ActivityForgetPasswordBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;


/**
 * User：yuwt
 * Date：2020/12/3
 * Time：17:36
 * describe： 忘记密码
 */
@Route(path = RoutePathCommon.ACTIVITY_FORGET_PWD)
public class ForgetPasswordActivity extends BaseMVPActivity<ActivityForgetPasswordBinding> {


    private boolean isEmail;
    public static void  toIntent(Context context, boolean isEmail){
        Intent intent = new Intent(context,ForgetPasswordActivity.class);
        intent.putExtra("isEmail",isEmail);
        context.startActivity(intent);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_forget_password;
    }

    @Override
    protected void onInitView() {
        isEmail = getIntent().getBooleanExtra("isEmail",false);
        CodePresenter.getInstance().init(mPresenter, mBinding.code, mBinding.tvLoginGetCode);

        mBinding.edtPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    @Override
    protected void onEvent() {
        // 获取验证码
        click(mBinding.tvLoginGetCode, o -> getCode());
        //提交
        click(mBinding.tvForgetPasswordSubmit, o -> submit());
    }

    private void submit() {
        if (!isEmail&&!mBinding.edtPhone.checkPhone()) {
            return;
        }
        if (isEmail&&!BenBenTools.isEmail(mBinding.edtEmail.getText().toString().trim())) {
            toast(getResources().getString(R.string.email_erro));
            return;
        }
        if (TextUtils.isEmpty(mBinding.code.getText().toString().trim())) {
            showToast(mBinding.code.getHint().toString());
            return;
        }
        if (!mBinding.edtPassword.checkPassword()) {
            return;
        }

        forgetPasswordRequest();
    }

    private void forgetPasswordRequest() {
        Map<String, Object> params = new HashMap<>();
        params.put("password", mBinding.edtPassword.getPassword());
        params.put("mobile",mBinding.edtPhone.getPhone() );
        params.put("captcha", mBinding.code.getText().toString().trim());
        params.put("event",  getCodeType("2"));
        mPresenter.addPost2(LoginRequestApi.URL_FORGET_PWD, params, new ICallback<String>(true) {
            @Override
            public void onSuccess(String response) {
                toast(getResources().getString(R.string.update_success));
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void getCode() {
        if (!isEmail&&!mBinding.edtPhone.checkPhone()) {
            return;
        }
        if (isEmail&&!BenBenTools.isEmail(mBinding.edtEmail.getText().toString().trim())) {
            toast(getResources().getString(R.string.email_erro));
            return;
        }

        CodePresenter.getInstance().codeRequest(mBinding.edtPhone.getPhone(), "2");
    }
}