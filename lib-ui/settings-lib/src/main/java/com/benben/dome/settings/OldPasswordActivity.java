package com.benben.dome.settings;

import android.content.DialogInterface;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.CommonDialog;
import com.benben.dome.settings.databinding.ActivityOldPasswordBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.dome.SettingsRequestApi;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;


public class OldPasswordActivity extends BaseMVPActivity<ActivityOldPasswordBinding> {
    @Override
    protected int onLayoutId() {
        return R.layout.activity_old_password;
    }

    @Override
    protected void onInitView() {
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvModifyPasswordSubmit, o -> {
            submit();
        });
    }

    private void submit() {
        String oldPassword = mBinding.edtModifyOldPassword.getText().toString().trim();
        String newPassword = mBinding.edtModifyNewPassword.getText().toString().trim();
        String subPassword = mBinding.edtModifyPassword.getText().toString().trim();

        if (!mBinding.edtModifyOldPassword.checkPassword()) {
            return;
        }

        if (!mBinding.edtModifyNewPassword.checkPassword()) {
            return;
        }
        if (!mBinding.edtModifyPassword.checkPassword()) {
            return;
        }
        if (!newPassword.equals(subPassword)) {
            toast(getResources().getString(R.string.two_password_different));
            return;
        }

        Map<String, Object> params = new HashMap<>();
        params.put("newPwd", newPassword);
        params.put("confirmNewPwd", subPassword);
        params.put("oldPwd", oldPassword);
        params.put("type", 1);//(1：旧密码验证 2：手机号验证)
        mPresenter.addPost2(SettingsRequestApi.URL_CHANGE_PASSWORD, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                AccountManger.getInstance().logout();
                showAlertDialog();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void showAlertDialog() {
        CommonDialog  loginDialog = AppDialogUtils.showOneBTDialog("下线通知",
                "您的密码已修改,请重新登录",
                getResources().getString(R.string.sure), new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        routeActivity(RoutePathCommon.ACTIVITY_LOGIN);
                        finish();
                    }
                });
        loginDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialog) {
            }
        });



    }


}
