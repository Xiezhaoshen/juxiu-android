package com.benben.frame.wallet.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.AuthSingBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.SbyStatusBean;
import com.benben.frame.wallet.databinding.ActivitySigningBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.cloud.huiyansdkface.facelight.api.WbCloudFaceContant;
import com.tencent.cloud.huiyansdkface.facelight.api.WbCloudFaceVerifySdk;
import com.tencent.cloud.huiyansdkface.facelight.api.listeners.WbCloudFaceVerifyLoginListener;
import com.tencent.cloud.huiyansdkface.facelight.api.listeners.WbCloudFaceVerifyResultListener;
import com.tencent.cloud.huiyansdkface.facelight.api.result.WbFaceError;
import com.tencent.cloud.huiyansdkface.facelight.api.result.WbFaceVerifyResult;
import com.tencent.cloud.huiyansdkface.facelight.process.FaceVerifyStatus;

/**
 * 签约
 */
public class SigningActivity extends BaseMVPActivity<ActivitySigningBinding> {
    public static void start(Context context) {
        Intent starter = new Intent(context, SigningActivity.class);
        context.startActivity(starter);
    }

    private final String appId = "IDAuN4MB";
    private final String licence = "BVWo9DjVPdpy0jl9qZuBMwQXa5FFkZsm1lmXOHG08b3outahXPHQdaorc+rPkk6eGjkK9l3cPB8kUjtWti2X/QiNgW+QsZdH83v38942EZP4kYqsWDQbdZGZrwM+y0wLzLZ5icfobQLPl2AUmj7pucJjlrj8poAqOp/l6zDf1WY1BQZI3GHd3b7Zl7LyLElgvj8OV6QkI+0oom2oxPenh5vVs05fuSt8VS+tcUqVQmiG4x6DD2lLY39B6DLgrL5lVpp5+C3IBlNbFqt6lsdgSPfs8yQ+IcVjka/ms0VqZmS9EN1+k/76ZNy+Gjo1flQOuLPNKm/nkflBrzwmLrw0xw==";
    private SbyStatusBean response;

    @Override
    protected void onResume() {
        super.onResume();
        queryStatus();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_signing;
    }

    @Override
    protected void onInitView() {

    }

    @Override
    protected void onEvent() {
        mBinding.cl1.setOnClickListener(view -> {
            SigningInfoActivity.start(SigningActivity.this);
        });
        mBinding.cl2.setOnClickListener(view -> {
            faceRecognition();
        });
    }

    private void queryStatus() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_SBY_USER_SIGN_QUERY)
                .build()
                .postAsync(new ICallback<SbyStatusBean>(false) {
                    @Override
                    public void onSuccess(SbyStatusBean response) {
                        SigningActivity.this.response = response;
                        if (response == null) {
                            return;
                        }
                        int signStatus = response.getSignStatus();
                        String signFailureCause = response.getSignFailureCause();
                        //	签约状态（0.未签约，1.已签约，2.已提交）
                        if (signStatus == 1) {
                            mBinding.tvStatus1.setText("已签约");
                            mBinding.tvStatus1.setTextColor(ContextCompat.getColor(SigningActivity.this, R.color.color_28BE5E));
                        } else if (signStatus == 2) {
                            mBinding.tvStatus1.setText("已提交");
                            mBinding.tvStatus1.setTextColor(ContextCompat.getColor(SigningActivity.this, R.color.color_EA4F3B));
                        } else {
                            mBinding.tvStatus1.setText("未签约");
                            mBinding.tvStatus1.setTextColor(ContextCompat.getColor(SigningActivity.this, R.color.color_DBDBDB));
                        }
                        mBinding.tvSignStatus.setVisibility(ObjectUtils.isNotEmpty(signFailureCause) ? View.VISIBLE : View.GONE);
                        mBinding.tvSignStatus.setText(String.format("原因：%s", signFailureCause));
                        mBinding.tvSignStatus.setTextColor(ContextCompat.getColor(SigningActivity.this, R.color.color_EA4F3B));
                        int faceStatus = response.getFaceStatus();
                        //人脸识别状态（0.未识别，1.已识别）
                        mBinding.tvStatus2.setText(faceStatus == 1 ? "已识别" : "未识别");
                        mBinding.tvStatus2.setTextColor(ContextCompat.getColor(SigningActivity.this, faceStatus == 1 ? R.color.color_28BE5E : R.color.color_DBDBDB));
//                        if (ObjectUtils.isNotEmpty(response.getFaceExpireTime())) {
//                            mBinding.tvFaceStatus.setText(String.format("有效期至：%s", response.getFaceExpireTime()));
//                            mBinding.tvFaceStatus.setVisibility(View.VISIBLE);
//                            mBinding.tvFaceStatus.setTextColor(ContextCompat.getColor(SigningActivity.this, R.color.future_text_secondary));
//                        } else if (ObjectUtils.isNotEmpty(response.getFaceFailureCause())) {
//                            mBinding.tvFaceStatus.setText(String.format("原因：%s", response.getFaceFailureCause()));
//                            mBinding.tvFaceStatus.setVisibility(View.VISIBLE);
//                            mBinding.tvFaceStatus.setTextColor(ContextCompat.getColor(SigningActivity.this, R.color.color_EA4F3B));
//                        } else {
//                            mBinding.tvFaceStatus.setVisibility(View.GONE);
//                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    private void faceRecognition() {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_SBY_USER_SIGN_FACE)
                .build()
                .postAsync(new ICallback<AuthSingBean>(false) {
                    @Override
                    public void onSuccess(AuthSingBean response) {
                        String sign = response.getSign();
                        if (ObjectUtils.isNotEmpty(sign)) {
                            Bundle data = getBundle(response, sign);
                            WbCloudFaceVerifySdk.getInstance().initSdk(SigningActivity.this, data, new WbCloudFaceVerifyLoginListener() {
                                @Override
                                public void onLoginSuccess() {
                                    LogUtils.i("onLoginSuccess");
                                    WbCloudFaceVerifySdk.getInstance().startWbFaceVerifySdk(SigningActivity.this, new WbCloudFaceVerifyResultListener() {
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

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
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

    private void realNameAuth(String orderNo, String nonce) {
        ProRequest.get(this)
                .setUrl(BaseRequestApi.URL_SBY_USER_SIGN_FACE_RESULLT)
                .addParam("orderNo", orderNo)
                .addParam("nonce", nonce)
                .build()
                .postAsync(new ICallback<Object>(false) {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("认证成功");
                        queryStatus();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

}
