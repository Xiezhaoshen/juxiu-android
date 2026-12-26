package com.benben.dome.settings;

import android.view.View;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.BenBenTools;
import com.benben.dome.settings.databinding.ActivityAccountSafeBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;

/**
 * @Author : Ben
 * @Time : On 2021/6/16 15:36
 * @Description : 账号安全
 */
@Route(path = RoutePathCommon.ACTIVITY_ACCOUNT_SAFE)
public class AccountSafeActivity extends BaseMVPActivity<ActivityAccountSafeBinding> {

    @Override
    protected int onLayoutId() {
        return R.layout.activity_account_safe;
    }

    @Override
    protected void onInitView() {
        mBinding.rlModifyPayPwd.setRightText(getResources().getString(
                AccountManger.getInstance().getUserInfo().userIsSetPayPassword()?
                        R.string.setting_change_payment_password:R.string.setting_pay_password));
//        mBinding.rlModifyPhone.setVisibility(BenBenTools.isStringEmpty(AccountManger.getInstance().getUserInfo().getMobile())? View.GONE:View.VISIBLE);
    }

    @Override
    protected void onEvent() {
        click(mBinding.rlModifyPwd,o -> {
            ChangePasswordActivity.toIntent(this,1);
        });
        click(mBinding.rlModifyPhone,o -> {
            MobileVerificationActivity.toIntent(this,3);
        });
        click(mBinding.rlModifyEmail,o -> {
            MobileVerificationActivity.toIntent(this,5);
        });
        click(mBinding.rlModifyPayPwd,o -> {
           if(AccountManger.getInstance().getUserInfo().userIsSetPayPassword())
               ChangePasswordActivity.toIntent(this,2);
           else       MobileVerificationActivity.toIntent(this,4);
        });
    }
}
