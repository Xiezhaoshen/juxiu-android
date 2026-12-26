package com.benben.dome.settings;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.common.CacheUtils;
import com.benben.dialog.CommonDialog;
import com.benben.dome.settings.bean.ClearStatusBean;
import com.benben.dome.settings.databinding.ActivitySettingBinding;
import com.benben.dome.settings.permission.PermissionManagerActivity;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.commonRequest.VersionUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMManager;

import org.greenrobot.eventbus.EventBus;

/**
 * @Author : Ben
 * @Time : On 2021/6/16 14:56
 * @Description : 设置
 */
@Route(path = RoutePathCommon.ACTIVITY_SETTINGS)
public class SettingActivity extends BaseMVPActivity<ActivitySettingBinding> {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_setting;
    }

    @Override
    protected void onInitView() {
//        if (AccountManger.getInstance().isLogin()) {
//            mBinding.btOutLogin.setVisibility(View.VISIBLE);
//        } else {
//            mBinding.btOutLogin.setVisibility(View.GONE);
//        }

        try {
            mBinding.llClearCache.setRightText(CacheUtils.getTotalCacheSize(this));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            mBinding.llUpdates.setRightText("v" + getVersionName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvAccountSecurity, o -> {
            openActivity(AccountSafeActivity.class);
        });
        click(mBinding.tvPermission, o -> {
            openActivity(PermissionManagerActivity.class);
        });
        click(mBinding.tvNotice, o -> {
            openActivity(MessageNotificationActivity.class);
        });
        click(mBinding.tvAbout, o -> {
            openActivity(AboutUsActivity.class);
        });
        click(mBinding.tvRegistration, o -> {
            getConfig(getResources().getString(R.string.agreement_user), "registrationAgreement","registrationAgreement");
        });
        click(mBinding.tvPrivacyPolicy, o -> {
            getConfig(getResources().getString(R.string.agreement_private), "privacyAgreement","privacyAgreement");
        });
        click(mBinding.llClearCache, o -> {
            showClearCache();
        });
        click(mBinding.llUpdates, o -> {
            showUpdate();
        });

        click(mBinding.tvCancellation, o -> {
            clearAccount();
        });

        click(mBinding.tvHelp, o -> {
            openActivity(FeedBackActivity.class);
        });

        click(mBinding.btOutLogin, o -> {
            outLogin();
        });


        mBinding.tvBlacklist.setOnClickListener(v -> {
            openActivity(BlackListActivity.class);
        });

        click(mBinding.tvTeenMode, o -> {
            openActivity(TeenModeActivity.class);
        });
        //隐私设置
        click(mBinding.tvPrivacy, o -> {
            openActivity(PrivacySettingActivity.class);
        });
    }

    /**
     * 注册协议
     */
    private void getConfig(String title, String name ,String group) {
        AgreementUtils.getConfigByGroup(this, title, name,group);
    }

    /**
     * 退出登录
     */
    private void outLogin() {
        AppDialogUtils.showTwoBTDialog(getResources().getString(R.string.alarm),
                getResources().getString(R.string.login_out_alarm), getResources().getString(R.string.cancel),
                getResources().getString(R.string.sure),
                new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        EventBus.getDefault().post(new MessageEvent<>(MessageEvent.LOGIN_OUT_IM));
                        AccountManger.getInstance().logout();
                        ActivityUtils.finishOtherActivities(SettingActivity.class);
                        routeActivity(RoutePathCommon.ACTIVITY_LOGIN);
                        finish();
                    }
                });
    }


    private void showUpdate() {

//        ToastUtils.showShort("已是最新版本~");
        VersionUtils.getVersion(mPresenter);
    }

    private void showClearCache() {
        AppDialogUtils.showTwoBTDialog(getResources().getString(R.string.alarm), getResources().getString(R.string.
                        clear_cache_alarm),
                "", "", new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        CacheUtils.clearAllCache(SettingActivity.this);
                        toast(getResources().getString(R.string.clear_success));
                        mBinding.llClearCache.setRightText("0KB");
                    }
                });


    }

    private void clearAccount() {
        mPresenter.addGet2(BaseRequestApi.URL_USER_CANCEL_RECOREDS, new ICallback<ClearStatusBean>() {

            @Override
            public void onSuccess(ClearStatusBean response) {
                if (response == null){
                    openActivity(ClearAccountActivity.class);
                    return;
                }
                if (response.getStatus() == -1) {
                    openActivity(ClearAccountActivity.class);
                } else if (response.getStatus() == 0) {
                    Bundle bundle1 = new Bundle();
                    bundle1.putInt("type", 1);
                    bundle1.putString("describe", response.getCancelContext());
                    openActivity(SubmitAccountActivity.class, bundle1);
                } else if (response.getStatus() == 2) {
                    ToastUtils.showShort("账户已注销");
                    AccountManger.getInstance().logout();
                    ActivityUtils.finishOtherActivities(SettingActivity.class);
                    routeActivity(RoutePathCommon.ACTIVITY_LOGIN);
                    finish();
                } else {

                    if (!TextUtils.isEmpty(response.getCancelAccountContent())) {
                        ToastUtils.showShort("审核失败：" + response.getCancelAccountContent() + "，请重新申请");
                    } else {
                        ToastUtils.showShort("审核失败：" + "请重新申请");
                    }

                    openActivity(ClearAccountActivity.class);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    /**
     * @return
     * @throws Exception
     */
    private String getVersionName() throws Exception {
        // 获取packagemanager的实例
        PackageManager packageManager = getPackageManager();
        // getPackageName()是你当前类的包名，0代表是获取版本信息
        PackageInfo packInfo = packageManager.getPackageInfo(getPackageName(), 0);
        String version = packInfo.versionName;
        return version;
    }


    public void getConfig(int type, String name) {
        AgreementUtils.getConfig(this, name, type);
    }
}
