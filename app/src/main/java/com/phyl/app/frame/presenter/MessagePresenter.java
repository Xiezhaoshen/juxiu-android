package com.phyl.app.frame.presenter;

import com.benben.Base.BasePresenter;
import com.phyl.app.frame.base.RequestApi;
import com.phyl.app.frame.intercept.IMessageView;
import com.phyl.app.frame.ui.message.bean.MessageBean;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/25
 * Time: 16:30
 * 项目名称：base-demo
 * 类名称：MessagePresenter
 */
public class MessagePresenter extends BasePresenter<IMessageView> {

    public void getMessageDetail(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        addGet(RequestApi.MESSAGE_DETAIL, params, new ICallback<MessageBean>() {

            @Override
            public void onSuccess(MessageBean response) {
                mBaseView.setData(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

}
