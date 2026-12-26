package com.tencent.qcloud.tuikit.tuichat.gift;

import android.content.Context;

import com.benben.bean.GiftTypeBean;
import com.benben.bean.MyWalletDetailBean;
import com.benben.bean.RoomGiftListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;

import com.blankj.utilcode.util.ActivityUtils;

public class RoomSendGiftPresenter {

    private RoomSendGiftView mView;
    public RoomSendGiftPresenter(Context context, RoomSendGiftView roomSendGiftView){
        mView = roomSendGiftView;
    }



    public void getGiftType() {

        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GIFT_TYPE))
                .build().getAsync(new ICallback<GiftTypeBean>() {
                    @Override
                    public void onSuccess(GiftTypeBean response) {
                        mView.getGiftType(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }
    public void roomGiftBoxRequest() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GIFT_BAG))
                .addParam("pageNum", 1)
                .addParam("pageSize",100)
                .build().getAsync(new ICallback<RoomGiftListBean>() {
                    @Override
                    public void onSuccess(RoomGiftListBean response) {
                        mView.roomGiftListRequest(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }

    public void roomGiftMineRequest(int i) {
    }

    public void roomGiftListRequest(String giftId) {

        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GIFT_LIST))
                .addParam("pageNum", 1)
                .addParam("pageSize",100)
                .addParam("tabId",giftId)
                .build().getAsync(new ICallback<RoomGiftListBean>() {
                    @Override
                    public void onSuccess(RoomGiftListBean response) {
                        mView.roomGiftListRequest(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }

    public void sendRoomGiftRequest(String mGiftId, String mRoomId, String number, String mUserSelectId) {

        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GIFT_BUY))
                .addParam("goodsId", mGiftId)
                .addParam("goodsNum",number)
                .addParam("othUserIds",mUserSelectId)
                .addParam("directId",mRoomId)
                .build().getAsync(new ICallback<RoomGiftListBean>() {
                    @Override
                    public void onSuccess(RoomGiftListBean response) {
                        mView.sendRoomGiftRequest();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void sendRoomBoxRequest(String mGiftId, String mRoomId, String number, String mUserSelectId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GIFT_BAG_BUY))
                .addParam("goodsId", mGiftId)
                .addParam("goodsNum",number)
                .addParam("othUserIds",mUserSelectId)
                .addParam("directId",mRoomId)
                .build().getAsync(new ICallback<RoomGiftListBean>() {
                    @Override
                    public void onSuccess(RoomGiftListBean response) {
                        mView.sendRoomBagRequest();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }


    public void giftMyBalance() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GET_USER_ROSE_NUM))
                .build().postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.giftMyBalance(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }

    public interface RoomSendGiftView{
        default void roomGiftListRequest(RoomGiftListBean response) {
        }

       default void getGiftType(GiftTypeBean response){};

       default void sendRoomGiftRequest(){};

       default void sendRoomBagRequest(){};

      default   void giftMyBalance(String response){};
    }

}
