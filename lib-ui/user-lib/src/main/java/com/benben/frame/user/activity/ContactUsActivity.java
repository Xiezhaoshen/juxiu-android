package com.benben.frame.user.activity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.ContactUsBean;
import com.benben.frame.user.databinding.ActivityContactUs1Binding;
import com.benben.frame.user.utils.CommonUtil;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * 联系我们
 */
@Route(path = RoutePathCommon.ACTIVITY_CONTACT_US_NEW)
public class ContactUsActivity extends BaseMVPActivity<ActivityContactUs1Binding> {


    @Override
    protected int onLayoutId() {
        return R.layout.activity_contact_us1;
    }

    @Override
    protected void onInitView() {
        centerTitle.setText("联系我们");
        getContactUs();
    }

    @Override
    protected void onEvent() {
        mBinding.tvCopyPhone.setOnClickListener(v -> {
            CommonUtil.copy(this, mBinding.tvPhone.getText().toString().trim());
            ToastUtils.showShort("复制成功");
        });

        mBinding.tvCopyWx.setOnClickListener(v -> {
            CommonUtil.copy(this, mBinding.tvWx.getText().toString().trim());
            ToastUtils.showShort("复制成功");
        });
    }

    private void getContactUs() {

        Map<String, Object> params = new HashMap<>();
        params.put("configGroup", "contactUs");
        mPresenter.addGet2(BaseRequestApi.URL_CONFIG_GROUP,params, new ICallback<ContactUsBean>() {
            @Override
            public void onSuccess(ContactUsBean bean) {
                mBinding.tvWeb.setText("网站："+bean.getWebsite());
                mBinding.tvEmail.setText("公司邮箱："+bean.getEmail());
                mBinding.tvAddress.setText("公司地址："+bean.getAddr());
                mBinding.tvPhone.setText(bean.getPlatformPhone());
                mBinding.tvWx.setText(bean.getPlatformWx());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }
}