package com.phyl.app.frame.ui;

import android.content.Intent;
import android.view.View;

import com.benben.frame.LoginRequestApi;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserData;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.login.BindPhoneActivity;
import com.benben.frame.login.ChooseSexActivity;
import com.benben.frame.login.LoginIdActivity;
import com.benben.frame.login.databinding.ActivityPhoneLoginBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.BuildConfig;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.share.utils.UMShareUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.mobile.auth.gatewayauth.PhoneNumberAuthHelper;
import com.mobile.auth.gatewayauth.ResultCode;
import com.mobile.auth.gatewayauth.TokenResultListener;
import com.mobile.auth.gatewayauth.model.TokenRet;
import com.phyl.app.R;
import com.phyl.app.frame.base.BaseUIConfig;
import com.umeng.socialize.UMShareAPI;

import java.util.HashMap;
import java.util.Map;

/**
 * 手机号一键登录。
 * <p>
 * 无 SIM / 环境不可用时：先做 {@link PhoneNumberAuthHelper#checkEnvAvailable(int)}，
 * 通过后再 {@link PhoneNumberAuthHelper#getLoginToken}，避免先闪授权页再跳密码登录。
 */
public class PhoneLoginActivity extends BaseMVPActivity<ActivityPhoneLoginBinding> {
    private PhoneNumberAuthHelper mPhoneNumberAuthHelper;
    private BaseUIConfig mUIConfig;
    private TokenResultListener mTokenResultListener;
    /** 已处理过降级到密码登录，防止多次回调重复跳转 */
    private boolean mFallbackHandled;
    /** 授权页是否已成功拉起 */
    private boolean mAuthPageShown;

    @Override
    protected int onLayoutId() {
        return com.benben.frame.login.R.layout.activity_phone_login;
    }

    @Override
    protected void onInitView() {
        // 宿主页保持空白，一键登录用 SDK 授权页；环境检查期间不要露出业务 UI
        mBinding.clContent.setVisibility(View.GONE);
        sdkInit(BuildConfig.PHONE_LOGIN_ONE_KEY);
        if (mPhoneNumberAuthHelper == null) {
            fallbackToPasswordLogin();
            return;
        }
        mUIConfig = BaseUIConfig.init(1, this, mPhoneNumberAuthHelper);
        mUIConfig.setOnLoginTypeListener(type -> {
            switch (type) {
                case 1:
                    wxLogin();
                    break;
                case 2:
                    qqLogin();
                    break;
                case 3:
                    openActivity(LoginIdActivity.class);
                    finish();
                    break;
                case 4:
                    // 「其他手机号登录」→ 密码/验证码登录
                    fallbackToPasswordLogin();
                    break;
                default:
                    break;
            }
        });
        oneKeyLogin();
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 微信登录
     */
    private void wxLogin() {
        if (mPhoneNumberAuthHelper == null || !mPhoneNumberAuthHelper.queryCheckBoxIsChecked()) {
            showToast(getString(R.string.auth_agree_protocol_toast_social));
            return;
        }
        UMShareUtils.getInstance().authWx(this, new UMShareUtils.OnUMLoginListener() {
            @Override
            public void loginWXSuccess(String openid) {
                checkAccount(openid, 1);
            }
        });
    }

    /**
     * QQ 登录
     */
    private void qqLogin() {
        if (mPhoneNumberAuthHelper == null || !mPhoneNumberAuthHelper.queryCheckBoxIsChecked()) {
            showToast(getString(R.string.auth_agree_protocol_toast_social));
            return;
        }
        UMShareUtils.getInstance().authQQ(this, new UMShareUtils.OnUMLoginListener() {
            @Override
            public void loginWXSuccess(String openid) {
                checkAccount(openid, 0);
            }
        });
    }

    /**
     * 三方登录
     *
     * @param openId openId
     * @param type   '0':QQ,'1':微信,'2':微博,'3':ios,'5':Facebook,'6':Apple,'7':Google Account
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
                    BindPhoneActivity.toIntent(PhoneLoginActivity.this, false, openId, 1);
                    finish();
                    return;
                }
                saveUserInfo(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                if ("99".equals(errorCode)) {
                    BindPhoneActivity.toIntent(PhoneLoginActivity.this, false, openId, type);
                    finish();
                }
            }
        });
    }

    private void saveUserInfo(UserData response) {
        AccountManger.getInstance().setUserInfo(response.getUserInfo(), response.getToken());
        if (AccountManger.getInstance().getUserInfo().getSex() == 0) {
            openActivity(ChooseSexActivity.class);
        } else {
            routeActivity(RoutePathCommon.ACTIVITY_MAIN);
            if (mPhoneNumberAuthHelper != null) {
                mPhoneNumberAuthHelper.setAuthListener(null);
                mPhoneNumberAuthHelper.quitLoginPage();
            }
        }
        finish();
    }

    /**
     * qq登录必要，否则无法回调数据
     */
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        UMShareAPI.get(this).onActivityResult(requestCode, resultCode, data);
    }

    /**
     * 仅做环境检查，通过后再拉授权页（无卡时不会闪一键登录页）
     */
    private void oneKeyLogin() {
        if (mPhoneNumberAuthHelper == null) {
            fallbackToPasswordLogin();
            return;
        }
        mPhoneNumberAuthHelper = PhoneNumberAuthHelper.getInstance(getApplicationContext(), mTokenResultListener);
        mPhoneNumberAuthHelper.checkEnvAvailable(PhoneNumberAuthHelper.SERVICE_TYPE_LOGIN);
    }

    /**
     * 环境可用后再配置并拉起授权页
     */
    private void pullAuthPage() {
        if (mFallbackHandled || isFinishing() || mPhoneNumberAuthHelper == null) {
            return;
        }
        if (mUIConfig != null) {
            mUIConfig.configAuthPage();
        }
        mPhoneNumberAuthHelper.userControlAuthPageCancel();
        mPhoneNumberAuthHelper.keepAuthPageLandscapeFullSreen(true);
        mPhoneNumberAuthHelper.keepAllPageHideNavigationBar();
        mPhoneNumberAuthHelper.expandAuthPageCheckedScope(true);
        getLoginToken(1500);
    }

    /**
     * 拉起授权页
     *
     * @param timeout 超时时间
     */
    public void getLoginToken(int timeout) {
        if (mPhoneNumberAuthHelper == null) {
            fallbackToPasswordLogin();
            return;
        }
        mPhoneNumberAuthHelper.getLoginToken(this, timeout);
    }

    public void sdkInit(String secretInfo) {
        mTokenResultListener = new TokenResultListener() {
            @Override
            public void onTokenSuccess(String s) {
                runOnUiThread(() -> handleTokenSuccess(s));
            }

            @Override
            public void onTokenFailed(String s) {
                runOnUiThread(() -> fallbackToPasswordLogin());
            }
        };
        mPhoneNumberAuthHelper = PhoneNumberAuthHelper.getInstance(this, mTokenResultListener);
        if (mPhoneNumberAuthHelper == null || secretInfo == null || secretInfo.trim().isEmpty()) {
            mPhoneNumberAuthHelper = null;
            return;
        }
        mPhoneNumberAuthHelper.setAuthSDKInfo(secretInfo);
    }

    private void handleTokenSuccess(String s) {
        if (mFallbackHandled || isFinishing()) {
            return;
        }
        try {
            TokenRet tokenRet = TokenRet.fromJson(s);
            if (tokenRet == null) {
                fallbackToPasswordLogin();
                return;
            }
            String code = tokenRet.getCode();
            if (ResultCode.CODE_ERROR_ENV_CHECK_SUCCESS.equals(code)) {
                pullAuthPage();
            } else if (ResultCode.CODE_START_AUTHPAGE_SUCCESS.equals(code)) {
                mAuthPageShown = true;
            } else if (ResultCode.CODE_SUCCESS.equals(code)) {
                longin(tokenRet.getToken());
                if (mPhoneNumberAuthHelper != null) {
                    mPhoneNumberAuthHelper.setAuthListener(null);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            fallbackToPasswordLogin();
        }
    }

    /**
     * 一键登录不可用时直接进密码/验证码登录，不展示授权页
     */
    private void fallbackToPasswordLogin() {
        if (mFallbackHandled || isFinishing()) {
            return;
        }
        mFallbackHandled = true;
        try {
            if (mPhoneNumberAuthHelper != null) {
                if (mAuthPageShown) {
                    mPhoneNumberAuthHelper.quitLoginPage();
                }
                mPhoneNumberAuthHelper.setAuthListener(null);
            }
        } catch (Exception ignored) {
        }
        routeActivity(RoutePathCommon.ACTIVITY_LOGIN);
        finish();
        overridePendingTransition(0, 0);
    }

    private void longin(String mobileToken) {
        ProRequest.get(PhoneLoginActivity.this).setUrl(BaseRequestApi.getUrl(LoginRequestApi.URL_PHONE_LOGIN))
                .addParam("mobileToken", mobileToken)
                .addParam("client", 1)
                .build().postAsync(new ICallback<UserData>(false) {
                    @Override
                    public void onSuccess(UserData response) {
                        saveUserInfo(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showLong(errorMsg);
                    }
                });
    }

    @Override
    protected void onDestroy() {
        try {
            if (mPhoneNumberAuthHelper != null) {
                mPhoneNumberAuthHelper.quitLoginPage();
            }
        } catch (Exception ignored) {
        }
        super.onDestroy();
    }
}
