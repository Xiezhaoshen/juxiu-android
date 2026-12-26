package com.phyl.app.frame.presenter;

import com.benben.Base.BasePresenter;
import com.benben.Base.BaseView;
import com.benben.basecommon.common.GsonTools;
import com.benben.dome.SettingsRequestApi;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/14
 * Time: 10:55
 * 项目名称：基础框架
 * 类名称：InvitationPresenter
 */
public class InvitationPresenter extends BasePresenter<InvitationPresenter.InvitationView> {

    /**
     *
     */
    public void qrCode() {

        Map<String, Object> params = new HashMap<>();
        params.put("configGroup","share_url");
        addGet(SettingsRequestApi.URL_CONTACT_US, params, new ICallback<String>(true) {
            @Override
            public void onSuccess(String response) {
                String url = GsonTools.getNoteJson(response,"share_url");
                mBaseView.setData(url);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    /**
     *
     */
    public void getSharUrl() {

        Map<String, Object> params = new HashMap<>();
        params.put("configGroup","share_link_url");
        addGet(SettingsRequestApi.URL_CONTACT_US, params, new ICallback<String>(true) {
            @Override
            public void onSuccess(String response) {
                String url = GsonTools.getNoteJson(response,"share_link_url");
                mBaseView.shareURl(url);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
    public interface InvitationView extends BaseView {
        void setData(String response);

        void shareURl(String response);
    }
}
