package com.benben.dome.settings;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.CommonDialog;
import com.benben.dome.settings.databinding.ActivityModifyPhoneBinding;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.dome.SettingsRequestApi;
import com.benben.utils.AppDialogUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;


/**
 * @Author : Ben
 * @Time : On 2021/6/16 16:29
 * @Description : ModifyPwdActivity
 */
public class ModifyPhoneActivity extends BaseMVPActivity<ActivityModifyPhoneBinding> {
    private String verCode;

    public static void  toIntent(Context context, String code){
                Intent intent = new Intent(context,ModifyPhoneActivity.class);
                intent.putExtra("code",code);
                context.startActivity(intent);
            }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_modify_phone;
    }

    @Override
    protected void onInitView() {
            verCode = getIntent().getStringExtra("code");
        CodePresenter.getInstance().init(mPresenter, mBinding.edtModifyCode, mBinding.tvModifyCode);
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvModifyCode, o -> {
            if (!mBinding.edtModifyNewPhone.checkPhone()) {
                return;
            }
            CodePresenter.getInstance().codeRequest(mBinding.edtModifyNewPhone.getPhone(), "4");
        });

        click(mBinding.tvModifyConfirm, o -> {
            submit();
        });
    }

    private void submit() {
        String code = mBinding.edtModifyCode.getText().toString().trim();
        if (TextUtils.isEmpty(code)) {
            showToast(mBinding.edtModifyCode.getHint().toString());
            return;
        }


        if (!mBinding.edtModifyNewPhone.checkPhone()) {
            return;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("mobile", mBinding.edtModifyNewPhone.getPhone());
        params.put("captcha", code);
        params.put("event", CodePresenter.getCodeType("4"));
        mPresenter.addPost2(SettingsRequestApi.URL_CHANGE_PHONE, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                AccountManger.getInstance().logout();
                CommonDialog loginDialog = AppDialogUtils.showOneBTDialog("下线通知",
                        "您的手机号已修改,请重新登录",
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


}
