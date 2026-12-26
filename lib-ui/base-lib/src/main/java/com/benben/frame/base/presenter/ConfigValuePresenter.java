package com.benben.frame.base.presenter;

import android.app.Activity;

import com.benben.Base.BasePresenter;
import com.benben.Base.BaseView;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;

public class ConfigValuePresenter extends BasePresenter<ConfigValuePresenter.ConfigValueView> {

    private Activity mActivity;
    private ConfigValueView configValueView;

    public ConfigValuePresenter(ConfigValueView configValueView, Activity activity) {
        mActivity = activity;
        this.configValueView = configValueView;
    }


    public void getConfigValueRequest(String configGroup,String configKey) {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                .addParam("configGroup", configGroup)
                .addParam("configName",configKey)
                .build().getAsync(new ICallback<ConfigValueBean>() {
                    @Override
                    public void onSuccess(ConfigValueBean response) {
                        configValueView.getConfigValue(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }



    public interface ConfigValueView extends BaseView {

        void getConfigValue(ConfigValueBean configValueBean);
    }

}
