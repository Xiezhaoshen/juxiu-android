package com.benben.frame.base.presenter;

import android.app.Activity;

import com.benben.Base.BasePresenter;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.CertificationBean;
import com.benben.frame.base.bean.SendGiftBean;
import com.benben.frame.base.bean.UserInfo;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;

public class SendGiftPresenter extends BasePresenter {

    private Activity mActivity;
    private SendGiftView sendGiftView;
    public SendGiftPresenter(Activity activity,SendGiftView sendGiftView) {
        this.mActivity = activity;
        this.sendGiftView = sendGiftView;
    }


    public void getGiftList() {

        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GIFT_LIST))
                .addParam("pageNo", 1)
                .addParam("pageSize",100)
                .setLoading(true)
                .build().getAsync(true, new ICallback<SendGiftBean>() {

                    @Override
                    public void onSuccess(SendGiftBean response) {
                        sendGiftView.getGiftList(response);

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }

    public void geMoneyInfo() {

        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_INDIVIDUALCENTER_PERSONALCENTER))
                .setLoading(true)
                .build().getAsync(true, new ICallback<UserInfo>() {

                    @Override
                    public void onSuccess(UserInfo response) {


                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }

    public void sendGift(String  giftNum,String receiveUserId,String giftId) {

        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_SEND_GIFT))
                .addParam("goodsNum", giftNum)
                .addParam("othUserIds",receiveUserId)
                .addParam("goodsId",giftId)
                .setLoading(true)
                .build().getAsync(true, new ICallback<String>() {

                    @Override
                    public void onSuccess(String response) {
                        sendGiftView.sendGift();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }
    public void getUserRoseNum() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GET_USER_ROSE_NUM))
                .build().postAsync(new ICallback<Long>() {
                    @Override
                    public void onSuccess(Long response) {
                        sendGiftView.geMoneyInfo(String.valueOf(response));
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }


    public void getCertInfo(){
        ProRequest.get(mActivity).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_REAL_CERT_INFO))
                .build().postAsync(true, new ICallback<CertificationBean>() {

                    @Override
                    public void onSuccess(CertificationBean response) {
                        sendGiftView.getCertInfo(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public interface SendGiftView{
        void getGiftList(SendGiftBean sendGiftBean);
        void sendGift();

        void geMoneyInfo(String response);

        void getCertInfo(CertificationBean response);
    }
}
