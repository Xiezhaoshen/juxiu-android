package com.benben.dome.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.BenBenTools;
import com.benben.dome.settings.databinding.ActivityModifyPwdBinding;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;


/**
 * @Author : Ben
 * @Time : On 2021/6/16 16:29
 * @Description : 验证手机号
 */
@Route(path = RoutePathCommon.ACTIVITY_PHONE_VERIFICATION)
public class MobileVerificationActivity extends BaseMVPActivity<ActivityModifyPwdBinding> {

    public static void toIntent(Context context, int mType) {
        Intent intent = new Intent(context, MobileVerificationActivity.class);
        Bundle bundle1 = new Bundle();
        bundle1.putInt("ModifyType", mType);
        intent.putExtras(bundle1);
        context.startActivity(intent);
    }

    private int mType;//1修改密码 2修改支付密码 3修改手机 4 设置支付密码 5 修改绑定邮箱 6 邮箱修改密码
    private String mobile;
    private String type;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_modify_pwd;
    }

    @Override
    protected void onInitView() {
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            mType = bundle.getInt("ModifyType");
        }
        mBinding.bar.setTitleText(getTypeTitle());
        UserInfo userInfo = AccountManger.getInstance().getUserInfo();
        if (userInfo != null) {
            if (mType == 5 || mType == 6) {
                mobile = AccountManger.getInstance().getUserInfo().userEmail();
                mBinding.tvAlarm.setText(getResources().getString(R.string.verification_alarm_email));
                mBinding.tvPhone.setText(getResources().getString(R.string.now_email) + BenBenTools.encryptionEmail(AccountManger.getInstance().getUserInfo().userEmail()));
            } else {
                mobile = AccountManger.getInstance().getPhone();
                //getResources().getString(R.string.now_phone) +
                mBinding.tvPhone.setText("" + BenBenTools.encryptionPhone(AccountManger.getInstance().getUserInfo().getMobile()));
            }
        } else {
            toast(getResources().getString(R.string.please_login));
            finish();
        }
        CodePresenter.getInstance().init(mPresenter, null, mBinding.tvChangePasswordCode);

    }

    @Override
    protected void onResume() {
        super.onResume();
        CodePresenter.getInstance().init(mPresenter, null, mBinding.tvChangePasswordCode);
    }

    private String getTypeTitle() {
        String title = "";
        switch (mType) {
            case 1:
                title = getResources().getString(R.string.setting_change_password);
                type = "7";
                break;
            case 2:
                title = getResources().getString(R.string.setting_change_payment_password);
                type = "6";
                break;
            case 3:
                title = getResources().getString(R.string.update_bind_phone);
                type = "11";
                break;
            case 4:
                title = getResources().getString(R.string.setting_pay_password);
                type = "6";
                break;
            case 5:
                title = getResources().getString(R.string.setting_modify_binding_mobile_email);
                type = "10";
                break;

            case 6:
                title = getResources().getString(R.string.setting_change_password);
                type = "9";
                break;
        }
        return title;
    }

    @Override
    protected void onEvent() {
        click(mBinding.btnNext, o -> {
            submit();
        });
        click(mBinding.tvChangePasswordCode, o -> {
            getCode();
        });
    }

    private void getCode() {
        CodePresenter.getInstance().codeRequest(mobile, type);
    }

    private void submit() {
        String code = mBinding.etText.getText().toString().trim();
        if (TextUtils.isEmpty(code)) {
            toast(getResources().getString(R.string.please_get_code));
            return;
        }


        CodePresenter.getInstance().checkCode(mobile, code, type, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                toIntent(code);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void toIntent(String code) {
        //1修改密码 2修改支付密码 3修改手机  4设置支付密码
        switch (mType) {
            case 1:
                ModifyPasswordActivity.toIntent(this, mobile, code);
                break;
            case 2:
            case 4:
                ModifyPayPwdActivity.toIntent(this, 2);
                break;
            case 3:
                ModifyPhoneActivity.toIntent(this, code);
                break;
            case 5:
                ModifyEmailActivity.toIntent(this, code);
                break;
        }

        finish();
    }

}
