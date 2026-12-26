package com.benben.frame.base.commonRequest;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.presenter.BaseMVPPresenter;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/18
 * Time: 16:17
 * 项目名称：基础框架
 * 类名称：规则相关请求
 */
public class CommonConfigurationUtils {
        private static CommonConfigurationUtils utils;

            public static CommonConfigurationUtils getInstance() {
                synchronized (CommonConfigurationUtils.class) {
                    if (utils == null) {
                        utils = new CommonConfigurationUtils();
                    }
                }

                return utils;
            }
    public  void  getData(BaseMVPPresenter mPresenter, int type, ICallback callback){
        Map<String, Object> params = new HashMap<>();
        mPresenter.addGet2(BaseRequestApi.URL_CANCEL_TYPE, params, callback );
    }

    private String getType(int type){
                String name = "";
                switch (type){
                    case 1://注销原因
                        name = "cancel_reason";
                        break;
                    case 2://反馈原因
                        name = "feedback_reason";
                        break;

                }
                return  name;
    }
}
