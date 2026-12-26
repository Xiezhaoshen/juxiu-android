package com.benben.frame.base.presenter;

import com.benben.Base.BasePresenter;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.SendGiftBean;
import com.benben.frame.base.bean.UserInfo;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;

import java.util.HashMap;
import java.util.Map;

public class ChatVideoPresenter extends BasePresenter {

    private ChatVideoView chatVideoView;
    public ChatVideoPresenter(ChatVideoView chatVideoView){
        this.chatVideoView = chatVideoView;
    }

    public void getChatVideo() {

        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_GROUP))
                .addParam("configGroup", "consume")
                .setLoading(true)
                .build().getAsync(true, new ICallback<ChatVideoBean>() {


                    @Override
                    public void onSuccess(ChatVideoBean response) {
                        chatVideoView.getChatVideo(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });


    }


    public interface ChatVideoView {
        void getChatVideo(ChatVideoBean chatVideoBean);
    }

}
