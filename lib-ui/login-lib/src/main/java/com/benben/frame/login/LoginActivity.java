package com.benben.frame.login;

import static com.benben.frame.base.BaseRequest.CodePresenter.getCodeType;

import android.content.Intent;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.frame.LoginRequestApi;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.UserData;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.login.databinding.ActivityLoginBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.share.utils.UMShareUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.umeng.socialize.UMShareAPI;

import java.util.HashMap;
import java.util.Map;

/**
 * 登录界面
 */
@Route(path = RoutePathCommon.ACTIVITY_LOGIN)
public class LoginActivity extends BaseMVPActivity<ActivityLoginBinding> {
    // 判断是否是密码登录  true密码登录  false验证码登录
    private boolean isPassWordLogin = true;
    //判断是手机号登录还是邮箱登录
    private boolean isEmail;

    private boolean isShow = true;
    private boolean isOpenId = true;

    /**
     * 注册协议
     */
    private void getConfig(String title, String name, String group) {
        AgreementUtils.getConfigByGroup(this, title, name, group);
    }


    /**
     * qq登录必要，否则无法回调数据
     */
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        UMShareAPI.get(this).onActivityResult(requestCode, resultCode, data);
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_login;
    }

    @Override
    protected void onInitView() {
        CodePresenter.getInstance().init(mPresenter, mBinding.code, mBinding.tvLoginGetCode);
        switchLoginType();
        int isPhoneIntent = getIntent().getIntExtra("isPhoneIntent", 0);
        if (isPhoneIntent == 0) {
            ActivityUtils.finishOtherActivities(LoginActivity.class);
        }
        mBinding.llPassword.setVisibility(isPassWordLogin ? View.VISIBLE : View.GONE);
        mBinding.llCode.setVisibility(isPassWordLogin ? View.GONE : View.VISIBLE);
        mBinding.edtPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    private void switchLoginType() {
        mBinding.llPhoneEdit.setVisibility(isEmail ? View.GONE : View.VISIBLE);
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvLoginType, o -> {
            switchLogin();
        });
        click(mBinding.tvLoginGetCode, o -> {
            getCode();
        });
        click(mBinding.tvLogin, o -> {
            loginLogic();
        });
        click(mBinding.tvRegist, o -> {
            RegisterActivity.toIntent(this, isEmail);
        });

        click(mBinding.tvForgetPsd, o -> {
            ForgetPasswordActivity.toIntent(this, isEmail);
        });
        click(mBinding.imgLoginByWchat, o -> {

            LoginActivity.this.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    wxLogin();
                }
            });

        });
        click(mBinding.imgLoginByQq, o -> {
            LoginActivity.this.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    qqLogin();
                }
            });
        });
        click(mBinding.tvRegistrationProtocol, o -> {
            getConfig(getResources().getString(R.string.agreement_user), "registrationAgreement", "registrationAgreement");
        });
        click(mBinding.tvRivacyProtocol, o -> {
            getConfig(getResources().getString(R.string.agreement_private), "privacyAgreement", "privacyAgreement");
        });
        click(mBinding.llAgree, o ->
                mBinding.cbTreaty.switchover());
        click(mBinding.imgLoginById, o -> {
            openActivity(LoginIdActivity.class);
        });
    }


    @Override
    protected void onResume() {
        super.onResume();
        CodePresenter.getInstance().init(mPresenter, mBinding.code, mBinding.tvLoginGetCode);
    }

    /**
     * 微信登录
     */
    private void wxLogin() {
        if (!isOpenId) {
            ToastUtils.showShort("三方登录未开通，暂时不能使用");
            return;
        }
        if (!mBinding.cbTreaty.isCheck()) {
            showToast(getResources().getString(R.string.agree_agreement));
            return;
        }
        UMShareUtils.getInstance().authWx(LoginActivity.this, new UMShareUtils.OnUMLoginListener() {
            @Override
            public void loginWXSuccess(String openid) {
                checkAccount(openid, 1);
            }
        });
    }

    /**
     * 微信登录
     */
    private void qqLogin() {
        if (!isOpenId) {
            ToastUtils.showShort("三方登录未开通，暂时不能使用");
            return;
        }
        if (!mBinding.cbTreaty.isCheck()) {
            showToast(getResources().getString(R.string.agree_agreement));
            return;
        }
        UMShareUtils.getInstance().authQQ(LoginActivity.this, new UMShareUtils.OnUMLoginListener() {
            @Override
            public void loginWXSuccess(String openid) {
                checkAccount(openid, 0);
            }
        });
    }

    /**
     * 三方登录
     *
     * @param openId
     * @param type'0':QQ,'1':微信,'2':微博,'3':ios,'5':Facebook,'6':Apple,'7':Google Account
     */
    private void checkAccount(String openId, int type) {
        Map<String, Object> params = new HashMap<>();
        params.put("openId", openId);
        params.put("openType", type);
        params.put("client", 1);
        mPresenter.addPost2(LoginRequestApi.URL_SOCIAL_LOGIN, params, new ICallback<UserData>() {
            @Override
            public void onSuccess(UserData response) {
                if (response == null) {
                    BindPhoneActivity.toIntent(LoginActivity.this, isEmail, openId, 1);
                    return;
                }
                saveUserInfo(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                if ("99".equals(errorCode)) {
                    BindPhoneActivity.toIntent(LoginActivity.this, isEmail, openId, type);
                }
            }
        });
    }

    @Override
    public void release() {
        super.release();
        mBinding.tvLoginGetCode.cancelTimeDead();
    }

    private void loginLogic() {
        KeyboardUtils.hideSoftInput(this);
        if (!mBinding.cbTreaty.isCheck()) {
            showToast(getResources().getString(R.string.agree_agreement));
            return;
        }
        if (!isEmail && !mBinding.edtPhone.checkPhone()) {
            return;
        }
        if (isPassWordLogin && !mBinding.edtPassword.checkPassword()) {
            return;
        }

        if (!isPassWordLogin && TextUtils.isEmpty(mBinding.code.getText().toString())) {
            toast(mBinding.code.getHint().toString());
            return;
        }
        longin();

    }

    /**
     * 验证码登录 密码登录
     */
    private void longin() {
        Map<String, Object> params = new HashMap<>();
        if (isPassWordLogin) {
            params.put("mobile", mBinding.edtPhone.getPhone());
            params.put("password", mBinding.edtPassword.getPassword());
        } else {
            params.put("mobile", mBinding.edtPhone.getPhone());
            params.put("captcha", mBinding.code.getText().toString().trim());
        }
        params.put("event", getCodeType("3"));
        params.put("client", "1");
        mPresenter.addPost2(isPassWordLogin ? LoginRequestApi.URL_LOGIN : LoginRequestApi.URL_LOGIN_CODE,
                params, new ICallback<UserData>() {
                    @Override
                    public void onSuccess(UserData response) {
                        saveUserInfo(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void saveUserInfo(UserData response) {

        AccountManger.getInstance().setUserInfo(response.getUserInfo(), response.getToken());

        Log.e("ywh", "saveUserInfo---" + AccountManger.getInstance().getUserInfo().getId());
        if (AccountManger.getInstance().getUserInfo().getSex() == 0) {
            openActivity(ChooseSexActivity.class);
        } else {
            routeActivity(RoutePathCommon.ACTIVITY_MAIN);
        }

        /**用户资料设置步骤 0:未设置 1:性别 2:昵称和生日 3:头像*/
//        if (AccountManger.getInstance().getUserInfo().getInfoStep() == 0) {
//            openActivity(ChooseSexActivity.class);
//        } else if (AccountManger.getInstance().getUserInfo().getInfoStep() == 1) {
//            openActivity(ImproveInfoActivity.class);
//        } else if (AccountManger.getInstance().getUserInfo().getInfoStep() == 2) {
//            openActivity(SelectHeaderActivity.class);
//        } else if (AccountManger.getInstance().getUserInfo().getInfoStep() == 3) {
//            routeActivity(RoutePathCommon.ACTIVITY_MAIN);
//        }

        finish();
    }

    /**
     * 获取验证码
     */
    private void getCode() {
        if (mBinding.edtPhone.checkPhone()) {
            CodePresenter.getInstance().codeRequest(mBinding.edtPhone.getPhone(), "3");
        }
    }

    /**
     * 切换登录方式
     */
    private void switchLogin() {
        KeyboardUtils.hideSoftInput(this);
        isPassWordLogin = !isPassWordLogin;
        mBinding.tvLoginType.setText(getResources().getString(isPassWordLogin ? R.string.login2_by_code :
                R.string.login2_pwd_login));
        mBinding.llCode.setVisibility(isPassWordLogin ? View.GONE : View.VISIBLE);
        mBinding.llPassword.setVisibility(isPassWordLogin ? View.VISIBLE : View.GONE);
        mBinding.code.setText("");
        mBinding.edtPassword.setText("");
    }
}