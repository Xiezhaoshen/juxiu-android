package com.phyl.app.frame.base;

import static com.phyl.app.frame.base.AppUtils.dp2px;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.mobile.auth.gatewayauth.PhoneNumberAuthHelper;
import com.phyl.app.R;

public abstract class BaseUIConfig {
    public Activity mActivity;
    public Context mContext;
    public PhoneNumberAuthHelper mAuthHelper;
    public int mScreenWidthDp;
    public int mScreenHeightDp;
    private OnLoginTypeListener mLoginTypeListener;

    public static BaseUIConfig init(int type, Activity activity, PhoneNumberAuthHelper authHelper) {
        return new FullPortConfig(activity, authHelper);
    }

    public BaseUIConfig(Activity activity, PhoneNumberAuthHelper authHelper) {
        mActivity = activity;
        mContext = activity.getApplicationContext();
        mAuthHelper = authHelper;
    }

    protected View initSwitchView(int marginTop) {
        TextView switchTV = new TextView(mContext);
        ViewGroup.MarginLayoutParams mLayoutParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT, dp2px(mContext, 44));
        mLayoutParams.setMargins(dp2px(mContext, 28), dp2px(mContext, marginTop), dp2px(mContext, 28), 0);
        switchTV.setGravity(Gravity.CENTER);
        switchTV.setText(R.string.auth_other_phone_login);
        switchTV.setTextColor(Color.WHITE);
        switchTV.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12F);
        switchTV.setLayoutParams(mLayoutParams);
        return switchTV;
    }

    protected View getLoginType() {
        View inflate = LayoutInflater.from(mContext).inflate(R.layout.layout_login_type, null, false);
        View ivWxLogin = inflate.findViewById(R.id.iv_wx_login);
        View ivQQLogin = inflate.findViewById(R.id.iv_qq_login);
        View ivIdLogin = inflate.findViewById(R.id.iv_id_login);
        View switchMsg = inflate.findViewById(R.id.switch_msg);
        ivWxLogin.setOnClickListener(v -> {
            if (mLoginTypeListener != null) {
                mLoginTypeListener.onLoginType(1);
            }
        });
        ivQQLogin.setOnClickListener(v -> {
            if (mLoginTypeListener != null) {
                mLoginTypeListener.onLoginType(2);
            }
        });
        if (ivIdLogin != null) {
            ivIdLogin.setOnClickListener(v -> {
                if (mLoginTypeListener != null) {
                    mLoginTypeListener.onLoginType(3);
                }
            });
        }
        switchMsg.setOnClickListener(view -> {
            if (mLoginTypeListener != null) {
                mLoginTypeListener.onLoginType(4);
            }
        });
        // MATCH_PARENT 才能把微信/QQ 贴底；空区需可穿透点击到 SDK 登录按钮
        FrameLayout.LayoutParams mLayoutParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT);
        inflate.setLayoutParams(mLayoutParams);
        inflate.setClickable(false);
        inflate.setFocusable(false);
        return inflate;
    }

    /** 顶部返回 + Logo */
    protected View getBrandView() {
        View inflate = LayoutInflater.from(mContext).inflate(R.layout.layout_auth_brand, null, false);
        View back = inflate.findViewById(R.id.iv_auth_back);
        if (back != null) {
            back.setOnClickListener(v -> {
                if (mAuthHelper != null) {
                    mAuthHelper.quitLoginPage();
                }
                if (mActivity != null && !mActivity.isFinishing()) {
                    mActivity.finish();
                }
            });
        }
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        inflate.setLayoutParams(lp);
        inflate.setClickable(false);
        inflate.setFocusable(false);
        return inflate;
    }

    protected View initInputView(int marginTop) {
        EditText editText = new EditText(mContext);
        RelativeLayout.LayoutParams mLayoutParams = new RelativeLayout.LayoutParams(
                dp2px(mContext, 200), dp2px(mContext, 50));
        mLayoutParams.setMargins(0, dp2px(mContext, marginTop), 0, 0);
        mLayoutParams.addRule(RelativeLayout.CENTER_HORIZONTAL, RelativeLayout.TRUE);
        editText.setTextColor(Color.BLACK);
        editText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.0F);
        editText.setLayoutParams(mLayoutParams);
        return editText;
    }

    protected void updateScreenSize(int authPageScreenOrientation) {
        int screenHeightDp = AppUtils.px2dp(mContext, AppUtils.getPhoneHeightPixels(mContext));
        int screenWidthDp = AppUtils.px2dp(mContext, AppUtils.getPhoneWidthPixels(mContext));
        int rotation = mActivity.getWindowManager().getDefaultDisplay().getRotation();
        if (authPageScreenOrientation == ActivityInfo.SCREEN_ORIENTATION_BEHIND) {
            authPageScreenOrientation = mActivity.getRequestedOrientation();
        }
        if (authPageScreenOrientation == ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
                || authPageScreenOrientation == ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
                || authPageScreenOrientation == ActivityInfo.SCREEN_ORIENTATION_USER_LANDSCAPE) {
            rotation = Surface.ROTATION_90;
        } else if (authPageScreenOrientation == ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                || authPageScreenOrientation == ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT
                || authPageScreenOrientation == ActivityInfo.SCREEN_ORIENTATION_USER_PORTRAIT) {
            rotation = Surface.ROTATION_180;
        }
        switch (rotation) {
            case Surface.ROTATION_0:
            case Surface.ROTATION_180:
                mScreenWidthDp = screenWidthDp;
                mScreenHeightDp = screenHeightDp;
                break;
            case Surface.ROTATION_90:
            case Surface.ROTATION_270:
                mScreenWidthDp = screenHeightDp;
                mScreenHeightDp = screenWidthDp;
                break;
            default:
                break;
        }
    }

    public static Typeface createTypeface(Context mContext, String fileName) {
        return Typeface.createFromAsset(mContext.getAssets(), fileName);
    }

    public abstract void configAuthPage();

    /**
     * 在横屏 APP 弹竖屏一键登录页面或者竖屏 APP 弹横屏授权页时处理特殊逻辑
     * Android8.0 只能启动 SCREEN_ORIENTATION_BEHIND 模式的 Activity
     */
    public void onResume() {

    }

    public void setOnLoginTypeListener(OnLoginTypeListener listener) {
        this.mLoginTypeListener = listener;
    }

    public interface OnLoginTypeListener {
        void onLoginType(int type);
    }
}
