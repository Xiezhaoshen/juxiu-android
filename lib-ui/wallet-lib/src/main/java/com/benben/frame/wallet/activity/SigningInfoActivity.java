package com.benben.frame.wallet.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.widget.ImageView;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.WebViewActivity;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.SbyStatusBean;
import com.benben.frame.wallet.databinding.ActivitySigningInfoBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.ProgressUtils;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 签约内容
 */
public class SigningInfoActivity extends BaseMVPActivity<ActivitySigningInfoBinding> implements IUploadView {
    private String idCardPicOne;
    private String idCardPicTwo;
    private boolean isSubmit = false;
    private UpLoadPresenter upLoadPresenter;
    private Map<String, String> map = new HashMap<>();

    public static void start(Context context) {
        Intent starter = new Intent(context, SigningInfoActivity.class);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_signing_info;
    }

    @Override
    protected void onInitView() {

    }

    @Override
    protected void onEvent() {
        mBinding.tvRegistrationProtocol.setOnClickListener(view -> {
            Intent intent = new Intent(view.getContext(), WebViewActivity.class);
            intent.putExtra("title", "服务协议");
            intent.putExtra("url", "https://app.hbyuq.cn/xy/sby.html");
            startActivity(intent);
        });
        mBinding.iv1.setOnClickListener(view -> setImage(mBinding.iv1));
        mBinding.iv2.setOnClickListener(view -> setImage(mBinding.iv2));
        mBinding.tvSubmit.setOnClickListener(view -> {
            if (isSubmit) {
                String tips = mBinding.tv.getText().toString();
                ToastUtils.showShort(tips);
                return;
            }
            if (!mBinding.cbTreaty.isCheck()) {
                ToastUtils.showShort("请阅读并同意服务协议");
                return;
            }
            if (ObjectUtils.isEmpty(idCardPicOne)) {
                ToastUtils.showShort("请上传身份证人像面");
                return;
            }
            if (ObjectUtils.isEmpty(idCardPicTwo)) {
                ToastUtils.showShort("请上传身份证国徽面");
                return;
            }
            if (upLoadPresenter == null) {
                upLoadPresenter = new UpLoadPresenter();
                upLoadPresenter.setContext(SigningInfoActivity.this);
                upLoadPresenter.setBaseView(SigningInfoActivity.this);
            }
            ProgressUtils.showDialog(SigningInfoActivity.this, "上传中...");
            map.clear();
            if (!isUrl(idCardPicOne)) {
                map.put("idCardPicOne", idCardPicOne);
            }
            if (!isUrl(idCardPicTwo)) {
                map.put("idCardPicTwo", idCardPicTwo);
            }
            if (map.isEmpty()) {
                userSign();
            } else {
                Set<String> strings = map.keySet();
                String next = strings.iterator().next();
                String s = map.get(next);
                if (s != null) {
                    upLoadPresenter.upload(List.of(s), next);
                } else {
                    userSign();
                }

            }
        });
    }

    private void setImage(ImageView imageView) {
        if (isSubmit) {
            return;
        }
        AppDialogUtils.selectorPicture(imageView.getContext(), 1, true, SelectMimeType.ofImage(), new OnResultCallbackListener<LocalMedia>() {
            @Override
            public void onResult(ArrayList<LocalMedia> result) {
                LocalMedia localMedia = result.get(0);
                String pictureStrList = PictureSelectorTools.getPictureStrList(localMedia);
                ImageLoader.loadNetImage(imageView.getContext(), pictureStrList, imageView);
                if (imageView.getId() == R.id.iv_1) {
                    idCardPicOne = pictureStrList;
                } else if (imageView.getId() == R.id.iv_2) {
                    idCardPicTwo = pictureStrList;
                }
            }

            @Override
            public void onCancel() {

            }
        });
    }

    @Override
    public void setUploadPaths(List<String> path, String type) {
        String s = path.get(0);
        if (type.equals("idCardPicOne")) {
            idCardPicOne = s;
            map.remove("idCardPicOne");
            upLoadPresenter.upload(List.of(map.get("idCardPicTwo")), "idCardPicTwo");
        } else if (type.equals("idCardPicTwo")) {
            idCardPicTwo = s;
            userSign();
        }
    }

    private boolean isUrl(String url) {
        return url.startsWith("http://") || url.startsWith("https://");
    }

    private void userSign() {
        isSubmit = true;
        ProRequest.get(SigningInfoActivity.this)
                .addParam("idCardPicOne", idCardPicOne)
                .addParam("idCardPicTwo", idCardPicTwo)
                .setUrl(BaseRequestApi.URL_SBY_USER_SIGN)
                .build()
                .getAsync(new ICallback<String>(false) {
                    @Override
                    public void onSuccess(String response) {
                        ProgressUtils.dissDialog();
                        ToastUtils.showShort("已提交信息，请等待签约结果");
                        int countDownSeconds = 10;
                        mBinding.tv.setText(String.format("注意：%sS后才可查看是否签约成功", countDownSeconds));
                        Handler handler = new android.os.Handler();
                        Runnable runnable = new Runnable() {
                            int secondsLeft = countDownSeconds;

                            @Override
                            public void run() {
                                secondsLeft--;
                                if (secondsLeft >= 0) {
                                    mBinding.tv.setText(String.format("注意：%sS后才可查看是否签约成功", secondsLeft));
                                    if (secondsLeft == 0) {
                                        queryStatus();
                                    } else {
                                        handler.postDelayed(this, 1000);
                                    }
                                }
                            }
                        };
                        handler.post(runnable);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        isSubmit = false;
                        ProgressUtils.dissDialog();
                    }
                });
    }

    private void queryStatus() {
        ProRequest.get(SigningInfoActivity.this)
                .setUrl(BaseRequestApi.URL_SBY_USER_SIGN_QUERY)
                .build()
                .postAsync(new ICallback<SbyStatusBean>() {
                    @Override
                    public void onSuccess(SbyStatusBean response) {
                        /**签约状态（0.未签约，1.已签约，2.已提交）*/
                        int signStatus = response.getSignStatus();
                        if (signStatus == 1) {
                            AppDialogUtils.showOneBTDialog("提示", "签约成功,请返回进行人脸认证", "确定", () -> finish());
                        } else {
                            mBinding.tv.setText("注意：10S后才可查看是否签约成功");
                            AppDialogUtils.showOneBTDialog("签约失败", "失败原因" + response.getSignFailureCause(), "确定", () -> isSubmit = false);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        isSubmit = false;
                    }
                });
    }
}
