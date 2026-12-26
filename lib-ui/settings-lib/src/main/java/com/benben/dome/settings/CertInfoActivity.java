package com.benben.dome.settings;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.benben.dome.settings.bean.CertInfoBean;
import com.benben.dome.settings.bean.ClearStatusBean;
import com.benben.dome.settings.bean.ContactUsBean;
import com.benben.dome.settings.databinding.ActivityCertInfoBinding;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.HashMap;
import java.util.Map;

public class CertInfoActivity extends BaseMVPActivity<ActivityCertInfoBinding> {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_cert_info;
    }

    @Override
    protected void onInitView() {
    }

    @Override
    protected void onEvent() {
        centerTitle.setText("资质证明");
        getCertInfo();
    }


    private void getCertInfo() {

        Map<String, Object> params = new HashMap<>();
        params.put("configGroup", "aboutUs");
        mPresenter.addGet2(BaseRequestApi.URL_CONFIG_GROUP,params, new ICallback<CertInfoBean>() {
            @Override
            public void onSuccess(CertInfoBean bean) {
                mBinding.tvCreditCode.setText("统一社会信用代码:"+bean.getCreditCode());
                mBinding.tvNetwork.setText("联网备案信息："+bean.getNetwork());

                ImageLoaderUtils.display(getApplication(),mBinding.ivImage,bean.getBusiness());

                Glide.with(CertInfoActivity.this)
                        .load(bean.getBusiness())
                        .skipMemoryCache(false)
                        .dontAnimate()
                        .apply(new RequestOptions().centerInside().error(com.benben.picture.R.mipmap.banner_default))
                        .into(mBinding.ivImage);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }
}