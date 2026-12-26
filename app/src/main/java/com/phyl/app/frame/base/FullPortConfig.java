package com.phyl.app.frame.base;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;

import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.mobile.auth.gatewayauth.AuthRegisterViewConfig;
import com.mobile.auth.gatewayauth.AuthUIConfig;
import com.mobile.auth.gatewayauth.AuthUIControlClickListener;
import com.mobile.auth.gatewayauth.PhoneNumberAuthHelper;
import com.mobile.auth.gatewayauth.ResultCode;
import com.phyl.app.R;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * 全屏竖屏一键登录授权页样式（对齐蓝湖「2-登录注册」暗色稿）。
 */
public class FullPortConfig extends BaseUIConfig {
    private static final String TAG = "全屏竖屏样式";
    private static final String PRIVACY_USER_URL = "https://app.hbnws.fun/xy/yh.html";
    private static final String PRIVACY_POLICY_URL = "https://app.hbnws.fun/xy/ys.html";

    public FullPortConfig(Activity activity, PhoneNumberAuthHelper authHelper) {
        super(activity, authHelper);
    }

    @Override
    public void configAuthPage() {
        mAuthHelper.setUIClickListener(new AuthUIControlClickListener() {
            @Override
            public void onClick(String code, Context context, String jsonString) {
                JSONObject jsonObj = null;
                try {
                    if (!TextUtils.isEmpty(jsonString)) {
                        jsonObj = new JSONObject(jsonString);
                    }
                } catch (JSONException e) {
                    jsonObj = new JSONObject();
                }
                switch (code) {
                    case ResultCode.CODE_ERROR_USER_CANCEL:
                        Log.e(TAG, "点击了授权页默认返回按钮");
                        mAuthHelper.quitLoginPage();
                        mActivity.finish();
                        break;
                    case ResultCode.CODE_ERROR_USER_SWITCH:
                        Log.e(TAG, "点击了授权页默认切换其他登录方式");
                        break;
                    case ResultCode.CODE_ERROR_USER_LOGIN_BTN:
                        if (jsonObj != null && !jsonObj.optBoolean("isChecked")) {
                            ToastUtils.showShort(R.string.auth_agree_protocol_toast);
                        }
                        break;
                    case ResultCode.CODE_ERROR_USER_CHECKBOX:
                        Log.e(TAG, "checkbox状态变为" + (jsonObj != null && jsonObj.optBoolean("isChecked")));
                        break;
                    case ResultCode.CODE_ERROR_USER_PROTOCOL_CONTROL:
                        Log.e(TAG, "点击协议，" + "name: "
                                + (jsonObj != null ? jsonObj.optString("name") : "")
                                + ", url: "
                                + (jsonObj != null ? jsonObj.optString("url") : ""));
                        break;
                    case ResultCode.CODE_ERROR_USER_CONTROL_CANCEL_BYBTN:
                        Log.e(TAG, "用户调用userControlAuthPageCancel后使用左上角返回按钮返回交由sdk接入方控制");
                        mAuthHelper.quitLoginPage();
                        mActivity.finish();
                        break;
                    case ResultCode.CODE_ERROR_USER_CONTROL_CANCEL_BYKEY:
                        Log.e(TAG, "用户调用userControlAuthPageCancel后使用物理返回键返回交由sdk接入方控制");
                        mAuthHelper.quitLoginPage();
                        mActivity.finish();
                        break;
                    default:
                        break;
                }
            }
        });
        mAuthHelper.removeAuthRegisterXmlConfig();
        mAuthHelper.removeAuthRegisterViewConfig();
        mAuthHelper.removePrivacyAuthRegisterViewConfig();
        mAuthHelper.removePrivacyRegisterXmlConfig();

        // 同一 Drawable 对象不可在 sdk 内重复使用
        @SuppressLint("UseCompatLoadingForDrawables")
        Drawable btnDrawable = mContext.getDrawable(R.drawable.shape_auth_login_btn);
        @SuppressLint("UseCompatLoadingForDrawables")
        Drawable alertBtnDrawable = mContext.getDrawable(R.drawable.shape_auth_alert_btn);

        int privacyLinkColor = ColorUtils.getColor(R.color.main_color);
        int numberColor = ColorUtils.getColor(R.color.white);
        int btnTextColor = ColorUtils.getColor(R.color.color_063A52);
        int webNavTextColor = ColorUtils.getColor(R.color.color_063A52);

        // 顶部返回 + Logo
        mAuthHelper.addAuthRegistViewConfig("brand", new AuthRegisterViewConfig.Builder()
                .setView(getBrandView())
                .setRootViewId(AuthRegisterViewConfig.RootViewId.ROOT_VIEW_ID_BODY)
                .build());
        // 「其他手机号登录」+ 底部微信 / QQ
        mAuthHelper.addAuthRegistViewConfig("login_type", new AuthRegisterViewConfig.Builder()
                .setView(getLoginType())
                .setRootViewId(AuthRegisterViewConfig.RootViewId.ROOT_VIEW_ID_BODY)
                .build());

        int authPageOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT;
        if (Build.VERSION.SDK_INT == 26) {
            authPageOrientation = ActivityInfo.SCREEN_ORIENTATION_BEHIND;
        }
        updateScreenSize(authPageOrientation);
        int dialogHeight = (int) (mScreenHeightDp / 2f);
        int dialogWidth = (int) (mScreenWidthDp * 3 / 4f);

        // 设计稿：已阅读并同意《用户注册协议》与《隐私政策》（运营商协议置后）
        mAuthHelper.setAuthUIConfig(new AuthUIConfig.Builder()
                .setNavHidden(true)
                .setLogoHidden(true)
                .setStatusBarColor(Color.TRANSPARENT)
                .setNavColor(Color.TRANSPARENT)
                .setBottomNavColor(Color.TRANSPARENT)
                .setLightColor(false)
                .setPageBackgroundPath("ic_phone_login_bg")

                // 掩码号码：28sp 白色加粗，距顶约 305dp
                .setNumberColor(numberColor)
                .setNumberSizeDp(28)
                .setNumberTypeface(Typeface.DEFAULT_BOLD)
                .setNumFieldOffsetY(305)

                // 运营商 Slogan
                .setSloganTextColor(numberColor)
                .setSloganTextSizeDp(12)
                .setSloganOffsetY(352)

                // 一键登录按钮
                .setLogBtnText(mActivity.getString(R.string.auth_one_key_login))
                .setLogBtnTextColor(btnTextColor)
                .setLogBtnTextSizeDp(14)
                .setLogBtnHeight(40)
                .setLogBtnMarginLeftAndRight(28)
                .setLogBtnOffsetY(432)
                .setLogBtnBackgroundDrawable(btnDrawable)
                .setLogBtnToastHidden(true)

                // 隐藏默认「其他登录方式」
                .setSwitchAccHidden(true)

                // 协议栏
                .setPrivacyBefore(mActivity.getString(R.string.auth_privacy_before))
                .setAppPrivacyOne(mActivity.getString(R.string.auth_privacy_user), PRIVACY_USER_URL)
                .setAppPrivacyTwo(mActivity.getString(R.string.auth_privacy_policy), PRIVACY_POLICY_URL)
                .setPrivacyOperatorIndex(2)
                .setPrivacyConectTexts(new String[]{
                        mActivity.getString(R.string.auth_privacy_connect_and),
                        mActivity.getString(R.string.auth_privacy_connect_he)
                })
                .setVendorPrivacyPrefix("《")
                .setVendorPrivacySuffix("》")
                .setAppPrivacyColor(privacyLinkColor, privacyLinkColor)
                .setPrivacyOneColor(privacyLinkColor)
                .setPrivacyTwoColor(privacyLinkColor)
                .setPrivacyOperatorColor(privacyLinkColor)
                .setPrivacyOffsetY_B(48)
                .setPrivacyMargin(28)
                .setPrivacyState(false)
                .setCheckedImgPath("auth_checkbox_check")
                .setUncheckedImgPath("auth_checkbox_uncheck")
                .protocolNameUseUnderLine(false)
                .setProtocolNameTypeface(Typeface.SANS_SERIF)

                // Web 协议页
                .setWebViewStatusBarColor(ColorUtils.getColor(R.color.white))
                .setWebNavColor(ColorUtils.getColor(R.color.white))
                .setWebNavTextColor(webNavTextColor)
                .setWebHiddeProgress(true)
                .setWebNavTextSizeDp(20)

                .setAuthPageActIn("in_activity", "out_activity")
                .setAuthPageActOut("in_activity", "out_activity")
                .setProtocolShakePath("protocol_shake")
                .setCheckBoxShakePath("protocol_shake")
                .setScreenOrientation(authPageOrientation)

                // 二次弹窗（默认关；资源仍补齐）
                .setPrivacyAlertIsNeedShow(false)
                .setPrivacyAlertIsNeedAutoLogin(true)
                .setPrivacyAlertBackgroundColor(ColorUtils.getColor(R.color.white))
                .setPrivacyAlertMaskAlpha(0.5f)
                .setPrivacyAlertAlignment(Gravity.CENTER)
                .setPrivacyAlertWidth(dialogWidth)
                .setPrivacyAlertHeight(dialogHeight)
                .setPrivacyAlertCornerRadiusArray(new int[]{10, 10, 10, 10})
                .setPrivacyAlertTitleTextSize(15)
                .setPrivacyAlertTitleColor(Color.BLACK)
                .setPrivacyAlertContentTextSize(12)
                .setPrivacyAlertContentColor(Color.RED)
                .setPrivacyAlertContentHorizontalMargin(40)
                .setPrivacyAlertContentVerticalMargin(30)
                .setPrivacyAlertBtnTextColor(ColorUtils.getColor(R.color.white))
                .setPrivacyAlertBtnBackgroundImgDrawable(alertBtnDrawable)
                .setPrivacyAlertBtnTextColorPath("privacy_alert_btn_color")
                .setPrivacyAlertOperatorColor(numberColor)
                .privacyAlertProtocolNameUseUnderLine(true)
                .setPrivacyAlertEntryAnimation("in_activity")
                .setPrivacyAlertExitAnimation("out_activity")
                .create());
    }
}
