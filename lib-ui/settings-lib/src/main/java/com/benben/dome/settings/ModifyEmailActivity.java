package com.benben.dome.settings;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

import com.benben.basecommon.BenBenTools;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.dome.SettingsRequestApi;
import com.benben.dome.settings.databinding.ActivityModifyEmailBinding;
import com.benben.frame.base.BaseRequest.CodePresenter;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;

import org.greenrobot.eventbus.EventBus;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/7/15
 * Time: 09:05
 * 项目名称：基础框架
 * 类名称：修改绑定邮箱
 */
public class ModifyEmailActivity extends BaseMVPActivity<ActivityModifyEmailBinding> {
    private String verCode;

    public static void  toIntent(Context context, String code){
        Intent intent = new Intent(context,ModifyEmailActivity.class);
        intent.putExtra("code",code);
        context.startActivity(intent);
    }
    @Override
    protected int onLayoutId() {
        return R.layout.activity_modify_email;
    }

    @Override
    protected void onInitView() {
        verCode = getIntent().getStringExtra("code");
        CodePresenter.getInstance().init(mPresenter, mBinding.edtModifyCode, mBinding.tvModifyCode);
    }

    @Override
    protected void onEvent() {
        click(mBinding.tvModifyCode, o -> {
            if (!BenBenTools.isEmail(mBinding.edtEmail.getText().toString().trim())) {
                toast(getResources().getString(R.string.email_erro));
                return;
            }
            CodePresenter.getInstance().codeRequest(mBinding.edtEmail.getText().toString().trim(), "4");
        });

        click(mBinding.tvModifyConfirm, o -> {
            submit();
        });
    }

    private void submit() {
        String code = mBinding.edtModifyCode.getText().toString().trim();
        if (!BenBenTools.isEmail(mBinding.edtEmail.getText().toString().trim())) {
            toast(getResources().getString(R.string.email_erro));
            return;
        }
        if (TextUtils.isEmpty(code)) {
            showToast(mBinding.edtModifyCode.getHint().toString());
            return;
        }



        Map<String, Object> params = new HashMap<>();
        params.put("", mBinding.edtEmail.getText().toString().trim());
        params.put("validCode", code);
        params.put("event", CodePresenter.getCodeType("4"));
        mPresenter.addJsonPost2(SettingsRequestApi.URL_CHANGE_EMAIL, params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                showToast(getResources().getString(R.string.update_success));
                UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                userInfo.userSetEmail( mBinding.edtEmail.getText().toString().trim());
                EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_OUT));
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });


    }
}
