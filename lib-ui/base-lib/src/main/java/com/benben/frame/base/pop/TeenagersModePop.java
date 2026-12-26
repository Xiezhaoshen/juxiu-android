package com.benben.frame.base.pop;

import android.content.Context;
import android.content.Intent;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.frame.base.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.WebViewActivity;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.databinding.PopTeenagersModeBinding;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.presenter.ConfigValuePresenter;
import com.blankj.utilcode.util.ActivityUtils;


//青少年模式
public class TeenagersModePop extends BasePopup implements ConfigValuePresenter.ConfigValueView {

    PopTeenagersModeBinding mBinding;

    private final ConfigValuePresenter configValuePresenter;

    public TeenagersModePop(Context context) {
        super(context);
        configValuePresenter = new ConfigValuePresenter(this, ActivityUtils.getTopActivity());
        setPopupGravity(Gravity.CENTER);
        setContentView(createPopupById(R.layout.pop_teenagers_mode));

    }

    @Override
    public void onViewCreated(@NonNull View contentView) {
        super.onViewCreated(contentView);
        mBinding = DataBindingUtil.bind(getContentView());
        int adolescentModel = AccountManger.getInstance().getUserInfo().getAdolescentModel();
        mBinding.tvOpen.setText(adolescentModel == 1 ? "关闭青少年模式 >" : "开启青少年模式 >");
        mBinding.buSure.setOnClickListener(v -> dismiss());
        mBinding.tvOpen.setOnClickListener(v -> ARouter.getInstance().build(RoutePathCommon.ACTIVITY_TEEN_MODE).navigation());
        mBinding.linAgreement.setOnClickListener(v -> AgreementUtils.getConfig(ActivityUtils.getTopActivity(), "青少年使用须知", 22));
    }

    @Override
    public void getConfigValue(ConfigValueBean configValueBean) {
        Intent intent = new Intent(getContext(), WebViewActivity.class);
        intent.putExtra("title", "青少年使用须知");
        intent.putExtra("url", configValueBean.getConfigValue());
        getContext().startActivity(intent);
    }


    @Override
    public void release() {

    }
}
