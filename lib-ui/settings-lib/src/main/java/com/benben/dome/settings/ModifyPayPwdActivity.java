package com.benben.dome.settings;

import android.content.Context;
import android.content.Intent;

import com.benben.basecommon.widget.PasswordView;
import com.benben.dome.SettingsRequestApi;
import com.benben.dome.settings.databinding.ActivityModifyPwdPayBinding;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ColorUtils;

import java.util.HashMap;
import java.util.Map;


/**
 * @Author : Ben
 * @Time : On 2021/6/16 16:29
 * @Description : ModifyPwdActivity
 */
public class ModifyPayPwdActivity extends BaseMVPActivity<ActivityModifyPwdPayBinding> {
    private boolean isSetPayPassword;
    private int startStep = 1;

    public static void toIntent(Context context, int step) {
        Intent intent = new Intent(context, ModifyPayPwdActivity.class);
        intent.putExtra("step", step);
        context.startActivity(intent);
    }

    private String oldPwd;
    private String newPwd;
    private String pwd;

    private int step = 1;


    private void upDataPwd() {

        Map<String, Object> params = new HashMap<>();
        params.put("confirmNewPwd", newPwd);
        params.put("newPwd", newPwd);
        params.put("type", !isSetPayPassword ?"1":"2");
        params.put("oldPwd", pwd);
        mPresenter.addPost2(!isSetPayPassword ? SettingsRequestApi.URL_SETTING_PWD_PAY :
                SettingsRequestApi.URL_SETTING_PWD_PAY_PHONE, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                if (isSetPayPassword) {
                    toast(getResources().getString(R.string.update_success));

                } else {
                    toast(getResources().getString(R.string.setting_success));
                    UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                    userInfo.userSetPayPassword(1);
                    AccountManger.getInstance().setUserInfo(userInfo);
                }
                finish();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.etText.clearPassword();
                pwd = "";
                newPwd = "";
                oldPwd = "";
                step = startStep;
                showStep();
            }
        });

    }


    @Override
    public void onBackPressed() {
        backPressed();
    }

    private void backPressed() {
        if (step > startStep) step = step - 1;
        if (step <= 0) {
            finish();
            return;
        }

        showStep();
    }

    private void showStep() {
        mBinding.etText.clearPassword();
        mBinding.tvOne.setBackgroundResource(step >= 1 ? R.drawable.shape_one_select : R.drawable.shape_one_deft);
        mBinding.view.setBackgroundColor(step >= 1 ? ColorUtils.getColor(R.color.color_FC622A) : ColorUtils.getColor(R.color.color_BFBFBF));
        mBinding.tvTwo.setBackgroundResource(step >= 2 ? R.drawable.shape_one_select : R.drawable.shape_one_deft);
        mBinding.view1.setBackgroundColor(step >= 2 ? ColorUtils.getColor(R.color.color_FC622A) : ColorUtils.getColor(R.color.color_BFBFBF));
        mBinding.tvThree.setBackgroundResource(step >= 3 ? R.drawable.shape_one_select : R.drawable.shape_one_deft);
        String content = "";
        switch (step) {
            case 1:
                content = getResources().getString(R.string.please_input_password_pay);
                break;
            case 2:
                content = getResources().getString(R.string.please_setting_new_password_pay);
                break;
            case 3:
                content = getResources().getString(R.string.please_two_new_password_pay);
                break;
        }
        mBinding.tvHint.setHint(content);
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_modify_pwd_pay;
    }

    @Override
    protected void onInitView() {
        isSetPayPassword = AccountManger.getInstance().getUserInfo().userIsSetPayPassword();
        startStep = getIntent().getIntExtra("step", 1);
        step = startStep;
        showStep();
        mBinding.tvState.setText(getResources().getString(
                isSetPayPassword ? R.string.setting_change_payment_password :
                        R.string.setting_pay_password));
    }

    @Override
    protected void onEvent() {
        mBinding.etText.setPasswordListener(new PasswordView.PasswordListener() {
            @Override
            public void passwordChange(String changeText) {

            }

            @Override
            public void passwordComplete() {
                switch (step) {
                    case 1:
                        oldPwd = mBinding.etText.getPassword();
                        break;
                    case 2:
                        newPwd = mBinding.etText.getPassword();
                        break;
                    case 3:
                        pwd = mBinding.etText.getPassword();
                        break;
                }
                if (step == 3) {
                    if (!newPwd.equals(pwd)) {
                        toast(getResources().getString(R.string.password_not_match));
                        return;
                    }
                    upDataPwd();
                } else {
                    step++;
                    showStep();
                }
            }

            @Override
            public void keyEnterPress(String password, boolean isComplete) {

            }

            @Override
            public void passwordClear() {

            }
        });
    }
}
