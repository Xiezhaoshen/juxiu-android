package com.phyl.app.frame.ui.mine.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.basecommon.common.IDCard;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.databinding.ActivityRealAuthBinding;
import com.benben.frame.base.bean.AuthSingBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.RegexUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.cloud.huiyansdkface.facelight.api.WbCloudFaceContant;
import com.tencent.cloud.huiyansdkface.facelight.api.WbCloudFaceVerifySdk;
import com.tencent.cloud.huiyansdkface.facelight.api.listeners.WbCloudFaceVerifyLoginListener;
import com.tencent.cloud.huiyansdkface.facelight.api.listeners.WbCloudFaceVerifyResultListener;
import com.tencent.cloud.huiyansdkface.facelight.api.result.WbFaceError;
import com.tencent.cloud.huiyansdkface.facelight.api.result.WbFaceVerifyResult;
import com.tencent.cloud.huiyansdkface.facelight.process.FaceVerifyStatus;

import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;

/**
 * 实名认证
 */
@Route(path = RoutePathCommon.ACTIVITY_AUTH_REAL)
public class RealAuthActivity extends BaseMVPActivity<ActivityRealAuthBinding> {
    private int sex = 0;
    private final String appId = "IDAcuA4Z";
    private final String licence = "DZWDdKBLAGHmOmXKmld1Zh7WBkxeGEKA5qnqDvPo2KfQe4xD6YTJjU23I4luB1kYc8dyxSKGoo01RmISK4MLwTTbe52z9Ni1tXTCrwrrou8UcvvzaNWxh+ZMUh7IKkdS7/7bLugFAa3+DYPGkcN/4Ud0ciL9uNeD82I+7wB8gVwfOXauj+V2Fn6XrG+1GOFqbVgYsJi1KjZIBCvGOliZVTALnDaF9stLP+nPmd+IaM2Ojt27aGhUj4XkvJzfnf64658V3beg6zS+STrYT+zTgNpw7kAdj+YVqNquI0VXHLDY+GU23osUv7ZXAQ+x3pH23iygbapFVntL++r+KcVZEg==";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_real_auth;
    }

    @Override
    protected void onInitView() {
        if (ObjectUtils.isNotEmpty(AccountManger.getInstance().getUserInfo().getRealName())) {
            mBinding.edRealName.setText(AccountManger.getInstance().getUserInfo().getRealName());
        }
        if (ObjectUtils.isNotEmpty(AccountManger.getInstance().getUserInfo().getIdCard())) {
            mBinding.edUserId.setText(AccountManger.getInstance().getUserInfo().getIdCard());
        }
        int sex = AccountManger.getInstance().getUserInfo().getSex();
        if (sex > 0) {
            setSelectSex(sex == 1 ? mBinding.llSexMan : mBinding.llSexWoman);
        }
    }

    private void setSelectSex(View view) {
        mBinding.llSexMan.setSelected(view.getId() == R.id.ll_sex_man);
        mBinding.llSexWoman.setSelected(view.getId() == R.id.ll_sex_woman);
        sex = view.getId() == R.id.ll_sex_man ? 1 : 2;
    }

    @Override
    protected void onEvent() {
        mBinding.ivCheck.setOnClickListener(v -> v.setSelected(!v.isSelected()));

        mBinding.tvAgreement.setOnClickListener(v -> AgreementUtils.getConfig(ActivityUtils.getTopActivity(), "实名认证服务协议", 28));
        mBinding.llSexMan.setOnClickListener(this::setSelectSex);
        mBinding.llSexWoman.setOnClickListener(this::setSelectSex);
        click(mBinding.tvVipConsulting, o -> {
            getFaceRecognition();
        });
    }

    private void getFaceRecognition() {
        String realName = mBinding.edRealName.getText().toString().trim();
        String idCard = mBinding.edUserId.getText().toString().trim();
        String phone = mBinding.edUserPhone.getText().toString().trim();

        if (TextUtils.isEmpty(realName)) {
            showToast("请输入真实姓名");
            return;
        }
        if (TextUtils.isEmpty(idCard)) {
            showToast("请输入身份证号码");
            return;
        }
        if (sex == 0) {
            showToast("请选择性别");
            return;
        }
        if (TextUtils.isEmpty(phone)) {
            showToast("请输入手机号码");
            return;
        }
        try {
            idCard = idCard.toLowerCase();
            String s = IDCard.IDCardValidate(idCard);
            if (ObjectUtils.isNotEmpty(s)) {
                showToast(s);
                return;
            }
            boolean mobileExact = RegexUtils.isMobileExact(phone);
            if (!mobileExact) {
                showToast("请输入正确手机号码");
                return;
            }
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        if (!mBinding.ivCheck.isSelected()) {
            showToast("请先阅读并同意协议");
            return;
        }
        getFaceRecognition(idCard, phone, realName);
    }

    private void getFaceRecognition(String cardNum, String phone, String realName) {
        Map<String, Object> params = new HashMap<>();
        params.put("cardNum", cardNum);
        params.put("phone", phone);
        params.put("realName", realName);
        params.put("sex", sex);
        mPresenter.addPost2(BaseRequestApi.URL_FACE_RECOGNITION, params, new ICallback<AuthSingBean>() {
            @Override
            public void onSuccess(AuthSingBean response) {
                String sign = response.getSign();
                if (ObjectUtils.isNotEmpty(sign)) {
                    Bundle data = getBundle(response, sign);
                    WbCloudFaceVerifySdk.getInstance().initSdk(RealAuthActivity.this, data, new WbCloudFaceVerifyLoginListener() {
                        @Override
                        public void onLoginSuccess() {
                            LogUtils.i("onLoginSuccess");
                            WbCloudFaceVerifySdk.getInstance().startWbFaceVerifySdk(RealAuthActivity.this, new WbCloudFaceVerifyResultListener() {
                                @Override
                                public void onFinish(WbFaceVerifyResult wbFaceVerifyResult) {
                                    if (wbFaceVerifyResult != null) {
                                        boolean success = wbFaceVerifyResult.isSuccess();
                                        if (success) {
                                            realNameAuth(response.getOrderNo(), response.getNonce());
                                        } else {
                                            showToast(wbFaceVerifyResult.getError().getDesc());
                                        }
                                    }
                                }
                            });
                        }

                        @Override
                        public void onLoginFailed(WbFaceError error) {
                            WbCloudFaceVerifySdk.getInstance().release();
                        }
                    });
                }
            }

            private @NonNull Bundle getBundle(AuthSingBean response, String sign) {
                Bundle data = new Bundle();
                WbCloudFaceVerifySdk.InputData inputData = new WbCloudFaceVerifySdk.InputData(
                        response.getFaceId(),
                        response.getOrderNo(),
                        appId,
                        "1.0.0",
                        response.getNonce(),
                        AccountManger.getInstance().getUserInfo().getUserId(),
                        sign,
                        FaceVerifyStatus.Mode.GRADE,
                        licence);
                data.putSerializable(WbCloudFaceContant.INPUT_DATA, inputData);
                data.putBoolean(WbCloudFaceContant.IS_ENABLE_LOG, true);
                return data;
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void realNameAuth(String orderSn, String nonce) {
        Map<String, Object> params = new HashMap<>();
        params.put("orderNo", orderSn);
        params.put("nonce", nonce);
        mPresenter.addPost2(BaseRequestApi.URL_REAL_NAME_AUTHENTICATION, params, new ICallback<Object>(false, true) {
            @Override
            public void onSuccess(Object response) {
                ToastUtils.showShort("认证成功");
                UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                userInfo.setIsCertification(1);
                AccountManger.getInstance().setUserInfo(userInfo);
                toFaceOutCome(1);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void toFaceOutCome(int codeType) {
        AuthFaceOutComeActivity.start(this, codeType);
        finish();
    }
}
