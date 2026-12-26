package com.benben.frame.user.activity;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.activity.CertificationActivity;
import com.benben.frame.user.bean.ContactUsBean;
import com.benben.frame.user.databinding.ActivityCertificationResultBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/6
 * Time: 17:51
 * 项目名称：基础框架
 * 类名称：CertificationResultActivity
 */
@Route(path = RoutePathCommon.ACTIVITY_CERTIFICATION_RESULT)
public class CertificationResultActivity extends BaseMVPActivity<ActivityCertificationResultBinding> {
    String reason = "";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_certification_result;
    }

    @Override
    protected void onInitView() {

        if (getIntent().getExtras() != null) {
            reason = getIntent().getExtras().getString("reason");
        }
        if (null != reason) {
            mBinding.logo.setImageResource(R.mipmap.ic_result_refause);
            String content = "拒绝原因：" + reason;
            SpannableString spannableString = new SpannableString(content);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FD513D")), content.length() - reason.length(), content.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
            mBinding.content.setText(spannableString);

            mBinding.title.setText("审核失败");
            mBinding.sure.setText("重新提交");
        }
        click(mBinding.sure, o -> {
            if (null != reason) {
                CertificationActivity.toIntent(this);
            }
            finish();
        });

        Map<String, Object> params = new HashMap<>();
        params.put("configGroup", "contactUs");
        mPresenter.addGet2(BaseRequestApi.URL_CONFIG_GROUP, params, new ICallback<ContactUsBean>() {
            @Override
            public void onSuccess(ContactUsBean bean) {
                mBinding.tvPhone.setText("联系我们  " + bean.getPlatformPhone());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    protected void onEvent() {

    }
}
