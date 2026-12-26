package com.tencent.qcloud.tuikit.tuichat.presenter;

import android.app.Activity;
import android.text.TextUtils;

import com.benben.bean.UserDetailsBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMUserStatus;
import com.tencent.imsdk.v2.V2TIMValueCallback;
import com.tencent.qcloud.tuikit.tuichat.bean.OnlineStatusBean;

import java.util.List;

public class ChatSinglePresenter {

    private Activity mActivity;

    private SingleChatView c2CChatView;
    public ChatSinglePresenter(Activity activity,SingleChatView c2CChatView) {
        this.mActivity = activity;
        this.c2CChatView = c2CChatView;
    }


    public void focusOnUser(String id) {

//        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ATTENTION_USER))
//                .addParam("followId", id)
//                .setLoading(true)
//                .build().postAsync(true, new ICallback<String>() {
//                    @Override
//                    public void onSuccess(String response) {
//                        c2CChatView.focusOnUserSuccess();
//                    }
//
//                    @Override
//                    public void onFail(String errorCode, String errorMsg) {
//
//                    }
//
//                });
    }



    public void getUserDetails(String id) {

        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_INDIVIDUALCENTER_PERSONALCENTER))
                .addParam("toUserId", id)
                .build().getAsync(true, new ICallback<UserDetailsBean>(false) {
                    @Override
                    public void onSuccess(UserDetailsBean bean) {

                        c2CChatView.getUserDetails(bean);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }


    public  void getConfig() {
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_AGREEMENT_REGISTER))
                .addParam("configName", "lackAttentionMsg")
                .build().getAsync(new ICallback<String>(false) {
                    @Override
                    public void onSuccess(String response) {
                        c2CChatView.getConfig(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }


    public void getGiftList(String id) {

        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USER_DETAILS))
                .addParam("othUserId", id)
                .setLoading(true)
                .build().postAsync(true, new ICallback<UserDetailsBean>() {
                    @Override
                    public void onSuccess(UserDetailsBean bean) {
                        c2CChatView.getUserDetails(bean);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }

    public void cancelBlack(String userId) {

//        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_BLACK_CANCEL))
//                .addParam("blackUserId", userId)
//                .setLoading(true)
//                .build().postAsync(true, new ICallback<String>() {
//                    @Override
//                    public void onSuccess(String response) {
//                        c2CChatView.cancelBlack();
//                    }
//
//                    @Override
//                    public void onFail(String errorCode, String errorMsg) {
//
//                    }
//
//                });
    }



    public void addBlack(String userId) {

//        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_DYNAMIC_BLACK_ADD))
//                .addParam("blackUserId", userId)
//                .setLoading(true)
//                .build().postAsync(true, new ICallback<String>() {
//                    @Override
//                    public void onSuccess(String response) {
//                        c2CChatView.addBlack();
//                    }
//
//                    @Override
//                    public void onFail(String errorCode, String errorMsg) {
//
//                    }
//
//                });
    }

    public void getOnlineStatus(String userId) {

//        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USER_ONLINE_STATUS))
//                .addParam("userId", userId)
//                .setLoading(true)
//                .build().getAsync(true, new ICallback<OnlineStatusBean>() {
//                    @Override
//                    public void onSuccess(OnlineStatusBean response) {
//                        c2CChatView.getOnlineStatus(response);
//
//                    }
//
//                    @Override
//                    public void onFail(String errorCode, String errorMsg) {
//
//                    }
//
//                });
    }


    /**
     * 	通话类型 1-视频速配 2-音频速配 3-视频通话 4-音频通话
     * @param userId
     * @param type
     */
    public void isMoney(String userId,int type){

        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_IS_JUST))
                .addParam("othUserId", userId)
                .addParam("type",type)
                .setLoading(true)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String bean) {
                        c2CChatView.isMoney(type);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        if (!TextUtils.isEmpty(errorCode) && errorCode.equals("66") ){
                            ToastUtils.showShort(errorMsg+"");
                        }
                    }

                });



    }


    public interface SingleChatView  {

        default void focusOnUserSuccess(){};

        default void cancelFocusOnUserSuccess(){};

        void cancelBlack();

        void addBlack();

        void getOnlineStatus(OnlineStatusBean bean);

        void getUserDetails(UserDetailsBean bean);

        default void getConfig(String response){};

        void isMoney(int type);
    }
}
