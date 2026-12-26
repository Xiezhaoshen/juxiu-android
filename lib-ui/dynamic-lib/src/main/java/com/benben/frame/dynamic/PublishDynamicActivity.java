package com.benben.frame.dynamic;

import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;

import androidx.annotation.Nullable;

import com.amap.api.location.AMapLocation;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.dialog.CommonDialog;
import com.benben.dialog.SuccessPop;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.frame.base.utils.LocationUtils;
import com.benben.frame.dynamic.databinding.ActivityPublishDynamicBinding;
import com.benben.frame.dynamic.pop.SelectShowLocationPop;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.interfaces.SimpleCallback;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PublishDynamicActivity extends BaseMVPActivity<ActivityPublishDynamicBinding> implements IUploadView {


    private UpLoadPresenter upLoadPresenter;
    private String imgUrl = "";
    private int fileType = -1;
    private String videoUrl = "";

    private String latitude = "";  //获取纬度
    private String longitude = ""; //获取经度
    private String provinceName = ""; //当前城市
    private String city = ""; //当前城市
    private String countyName = ""; //当前城市
    private String detailedAddress = ""; //当前城市
    private int isPosition = 0;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_publish_dynamic;
    }

    @Override
    protected void onInitView() {
        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);
        initEditText();
    }

    private void initEditText() {

        mBinding.etContent.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                String changeNumText = editable.toString();
                mBinding.tvNumber.setText(changeNumText.length() + "/200");
            }
        });
    }

    @Override
    protected void onEvent() {

        mBinding.tvCancel.setOnClickListener(v -> {
            AppDialogUtils.showTwoBTDialog("", "确定要放弃发布吗？", "放弃", "继续编辑", new CommonDialog.OnClickListener() {
                @Override
                public void leftOnClick() {
                    finish();
                }

                @Override
                public void rightOnClick() {

                }
            });
        });

        mBinding.tvPublishDynamic.setOnClickListener(v -> {
            String content = mBinding.etContent.getText().toString();

            if (TextUtils.isEmpty(content)) {


                ToastUtils.showShort("请输入发布的内容");
                return;
            }

            mBinding.tvPublishDynamic.setEnabled(false);
            if (!mBinding.ivSelect.getSelectsImageList().isEmpty()) {
                upLoadPresenter.upload(mBinding.ivSelect.getSelectsImageList());
                return;
            }

            publishDynamic(content);
        });


        mBinding.tvLocation.setOnClickListener(v -> {
            openActivityForResult(SelectLocationActivity.class, 100);
        });

        mBinding.tvShowLocation.setOnClickListener(view -> {

            SelectShowLocationPop selectShowLocationPop = new SelectShowLocationPop<String>(this);
            selectShowLocationPop.setChooseProvinceListener(content -> {
                mBinding.tvShowLocation.setText(content);
                if (content.equals("展示位置信息")) {
                    isPosition = 1;
                    LocationUtils.getInstance().getLocation(new LocationUtils.OnLocationListener() {
                        @Override
                        public void onLocationChanged(AMapLocation aMapLocation) {
                        latitude = aMapLocation.getLatitude() + "";//获取纬度
                        longitude = aMapLocation.getLongitude() + "";//获取经度
                        city = aMapLocation.getCity();
                        provinceName = aMapLocation.getProvince();
                        countyName = aMapLocation.getDistrict();
                        detailedAddress = aMapLocation.getAddress();
                        mBinding.tvLocation.setText(city + "");
                        mBinding.tvShowLocation.setText("展示位置信息");
                        }

                        @Override
                        public void onDenied() {
                            resetLocationSelection();
                        }
                    }, false);
                } else {
                    isPosition = 0;
                }
            });
            new XPopup.Builder(view.getContext()).enableDrag(false).asCustom(selectShowLocationPop).show();
        });
    }

    private void resetLocationSelection() {
        isPosition = 0;
        latitude = "";
        longitude = "";
        provinceName = "";
        city = "";
        countyName = "";
        detailedAddress = "";
        if (mBinding == null) {
            return;
        }
        mBinding.tvShowLocation.setText("\u4e0d\u5c55\u793a\u4f4d\u7f6e\u4fe1\u606f");
        mBinding.tvLocation.setText("\u8bf7\u9009\u62e9");
        ToastUtils.showShort("\u5b9a\u4f4d\u5931\u8d25\uff0c\u8bf7\u68c0\u67e5\u5b9a\u4f4d\u6743\u9650");
    }

    private void publishDynamic(String content) {
        if (mPresenter == null) return;
        if (isPosition == 1 && (TextUtils.isEmpty(city) || TextUtils.isEmpty(latitude)
                || TextUtils.isEmpty(longitude))) {
            ToastUtils.showShort("位置信息尚未获取成功，请重新选择");
            mBinding.tvPublishDynamic.setEnabled(true);
            return;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("content", content);
        params.put("isPosition", isPosition);
        params.put("type", fileType);

        params.put("images", imgUrl);
        params.put("video", videoUrl);
        params.put("dimensionality", latitude);
        params.put("longitude", longitude);

        params.put("provinceName", provinceName);
        params.put("cityName", city);
        params.put("countyName", countyName);
        params.put("detailedAddress", detailedAddress);


        mPresenter.addPost2(BaseRequestApi.URL_PUBLISH_DYNAMIC, params, new ICallback<String>(true) {
            @Override
            public void onSuccess(String response) {
                SuccessPop successPop = new SuccessPop(PublishDynamicActivity.this);
                new XPopup.Builder(PublishDynamicActivity.this).enableDrag(false).setPopupCallback(new SimpleCallback() {
                    @Override
                    public void onDismiss(BasePopupView popupView) {
                        super.onDismiss(popupView);
                        EventBus.getDefault().post(new MessageEvent<>(MessageEvent.REFRESH_DYNAMIC_PUBLISH));
                        finish();
                    }
                }).asCustom(successPop).show();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                ToastUtils.showShort("" + errorMsg);
                mBinding.tvPublishDynamic.setEnabled(true);
            }
        });
    }

    @Override
    public void setUploadPaths(List<String> path) {
        String url = "";
        for (int i = 0; i < path.size(); i++) {
            if (i == 0) {
                url = path.get(i);
            } else {
                url = url + "," + path.get(i);
            }
        }

        if (!TextUtils.isEmpty(url)) {
            if (url.contains("mp4")) {
                videoUrl = url;
                fileType = 2;
            } else {
                imgUrl = url;
                fileType = 1;
            }
        }

        String content = mBinding.etContent.getText().toString();

        publishDynamic(content);

    }

    @Override
    public void setUploadFailed(String type) {
        mBinding.tvPublishDynamic.setEnabled(true);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data == null) return;
        if (requestCode == 100) {

            city = data.getStringExtra("city");
            provinceName = data.getStringExtra("provinceName");
            countyName = data.getStringExtra("countyName");
            detailedAddress = data.getStringExtra("detailedAddress");
            latitude = data.getStringExtra("lat");
            longitude = data.getStringExtra("lon");
            if (!TextUtils.isEmpty(city) && !TextUtils.isEmpty(latitude)
                    && !TextUtils.isEmpty(longitude)) {
                isPosition = 1;
                mBinding.tvShowLocation.setText("展示位置信息");
            }

            Log.e("ywh", "city---" + city);


            if (!StringUtils.isEmpty(city)) {
                mBinding.tvLocation.setText(city);
            } else {
                mBinding.tvLocation.setText("请选择");
            }
        }
    }


}
