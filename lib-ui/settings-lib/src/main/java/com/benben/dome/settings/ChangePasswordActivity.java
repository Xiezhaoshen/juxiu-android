package com.benben.dome.settings;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.BenBenTools;
import com.benben.dome.settings.databinding.ActivityChangePasswordBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;

/**
 * 修改密码 支付密码
 */
@Route(path = RoutePathCommon.ACTIVITY_CHANGE_PWD)
public class ChangePasswordActivity extends BaseMVPActivity<ActivityChangePasswordBinding> {

    public static void toIntent(Context context, int modifyType) {
        Intent intent = new Intent(context, ChangePasswordActivity.class);
        intent.putExtra("ModifyType", modifyType);
        context.startActivity(intent);
    }

    private int modifyType;//1 登录密码  2 支付密码


    @Override
    protected int onLayoutId() {
        return R.layout.activity_change_password;
    }

    @Override
    protected void onInitView() {
        modifyType = getIntent().getIntExtra("ModifyType", 1);
        if (modifyType == 1) {
            mBinding.bar.setTitleText(getResources().getString(R.string.setting_change_password));
        } else {
            mBinding.bar.setTitleText(getResources().getString(R.string.setting_change_payment_password));
            mBinding.tvOldPassword.setRightText(getResources().getString(R.string.pay_password_old));
        }
        boolean isEmail = !BenBenTools.isStringEmpty(AccountManger.getInstance().getUserInfo().userEmail());
        mBinding.tvPhone.setVisibility(isEmail ? View.GONE : View.VISIBLE);
        mBinding.tvEmail.setVisibility(isEmail ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvOldPassword, o -> {
            if (modifyType == 1) {
                openActivity(OldPasswordActivity.class);
            } else {
                ModifyPayPwdActivity.toIntent(this, 1);
            }
        });
        click(mBinding.tvPhone, o -> {
            MobileVerificationActivity.toIntent(this, modifyType);
        });
        click(mBinding.tvEmail, o -> {
            MobileVerificationActivity.toIntent(this, 6);
        });
    }
}
