package com.benben.dome.settings;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.CommonDialog;
import com.benben.dome.settings.databinding.ActivityModifyPasswordBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.dome.SettingsRequestApi;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: mi
 * Date: 2021/5/19
 * Time: 15:48
 * 手机号修改密码
 */
public class ModifyPasswordActivity extends BaseMVPActivity<ActivityModifyPasswordBinding> {
    public static void toIntent(Context context, String phone, String code) {
        Intent intent = new Intent(context, ModifyPasswordActivity.class);
        intent.putExtra("phone",phone );
        intent.putExtra("code", code);
        context.startActivity(intent);
    }

    private String mPhone;
    private String mCode;

    private void submit() {
        String newPwd = mBinding.edtModifyNewPassword.getText().toString();
        if (!mBinding.edtModifyPassword.checkPassword()) {
            return;
        }
        String pwd = mBinding.edtModifyPassword.getText().toString();
        if (TextUtils.isEmpty(pwd)) {
            toast(mBinding.edtModifyPassword.toString());
            return;
        }

        if (!pwd.equals(newPwd)) {
            ToastUtils.showShort(getResources().getString(R.string.two_password_different));
            return;
        }
        submitData();
    }

    private void submitData() {
        Map<String, Object> params = new HashMap<>();
        params.put("newPwd", mBinding.edtModifyNewPassword.getPassword());
        params.put("confirmNewPwd", mBinding.edtModifyPassword.getPassword());
        params.put("type", "2");  //(1：旧密码验证 2：手机号验证)
        mPresenter.addPost2(SettingsRequestApi.URL_CHANGE_PASSWORD, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                AccountManger.getInstance().logout();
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

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_modify_password;
    }

    @Override
    protected void onInitView() {
        setBarBack(R.color.white);
        this.mPhone = getIntent().getStringExtra("phone");
        this.mCode = getIntent().getStringExtra("code");
        setCenterTitle(getResources().getString(R.string.update_password));
    }


    @Override
    protected void onEvent() {
        click(mBinding.tvModifyPasswordSubmit, o -> {
            submit();
        });
    }


}