package com.tencent.qcloud.tuikit.tuicallkit.view.root;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;

import com.benben.frame.base.pop.SendGiftPop;
import com.blankj.utilcode.util.ActivityUtils;
import com.google.gson.Gson;
import com.opensource.svgaplayer.SVGAImageView;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.imsdk.v2.V2TIMSendCallback;
import com.tencent.qcloud.tuicore.bean.message.SendGiftCustomBean;
import com.tencent.qcloud.tuicore.util.SvgaImageUtils;
import com.tencent.qcloud.tuikit.tuicallkit.base.CallingUserModel;
import com.tencent.qcloud.tuikit.tuicallkit.base.TUICallingAction;

public abstract class BaseCallView extends RelativeLayout {
    protected Context mContext;
    protected TUICallingAction mCallingAction;

    public BaseCallView(Context context) {
        super(context);
        mContext = context;
        mCallingAction = new TUICallingAction(context);
    }

    public void userEnter(CallingUserModel userModel) {
    }

    public void userAdd(CallingUserModel userModel) {
    }

    public void userLeave(CallingUserModel userModel) {
    }

    public void updateUserInfo(CallingUserModel userModel) {
    }

    public void updateCallingHint(String hint) {
    }

    public void updateCallTimeView(String time) {
    }

    public void updateUserView(View view) {
    }

    public void updateFunctionView(View view) {
    }

    public void updateSwitchAudioView(View view) {
    }

    public void addOtherUserView(View view) {
    }

    public void enableFloatView(View view) {
    }

    public void enableAddUserView(View view) {
    }

    public void updateBackgroundColor(int color) {
    }

    public void updateTextColor(int color) {
    }

    public void showSendGiftView(boolean visibility, String userId) {

    }
    public void isShowFloatChat(String directId, String userId) {

    }
    public void finish() {
        clearAllViews();
        removeAllViews();
        detachAllViewsFromParent();
        onDetachedFromWindow();
    }

    public void clearAllViews() {
        updateCallingHint("");
        updateCallTimeView("00:00");
        updateUserView(null);
        updateFunctionView(null);
        updateSwitchAudioView(null);
        addOtherUserView(null);
    }

    public void showSendGiftPop(SVGAImageView svgaImageView, String userId) {
        SendGiftPop sendGiftPop = new SendGiftPop(ActivityUtils.getTopActivity(), userId);
        sendGiftPop.showPopupWindow();
        sendGiftPop.setOnSendGiftListener(bean -> {
            SendGiftCustomBean sendGiftBean = new SendGiftCustomBean();
            sendGiftBean.setGiftImg(bean.getGiftUrl());
            sendGiftBean.setGiftNum(bean.getNumber() + "");
            sendGiftBean.setGiftName(bean.getGiftName());
            sendGiftBean.setSvga(bean.getGifsUrl());
            sendGiftBean.setRecieverId(userId);

            Gson gson = new Gson();
            String data = gson.toJson(sendGiftBean);
            V2TIMManager.getInstance().sendC2CCustomMessage(data.getBytes(), userId, new V2TIMSendCallback<V2TIMMessage>() {
                @Override
                public void onProgress(int i) {

                }

                @Override
                public void onSuccess(V2TIMMessage v2TIMMessage) {
                    SvgaImageUtils.getInstance().showGiftImage(getContext(), bean.getGifsUrl(), svgaImageView, 1);
                }

                @Override
                public void onError(int i, String s) {

                }
            });
        });
    }

    public void showSvga(String svga) {
    }
}
