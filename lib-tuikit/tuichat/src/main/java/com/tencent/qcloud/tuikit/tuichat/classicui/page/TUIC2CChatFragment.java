package com.tencent.qcloud.tuikit.tuichat.classicui.page;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.SvgaGiftBean;
import com.benben.bean.UserDetailsBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.gift.GiftCategory;
import com.benben.frame.base.gift.GiftPop;
import com.benben.frame.base.pop.ChatVideoPop;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.PhoneUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMSDKListener;
import com.tencent.imsdk.v2.V2TIMUserStatus;
import com.tencent.imsdk.v2.V2TIMValueCallback;
import com.tencent.qcloud.tuicore.bean.message.SendGiftCustomBean;
import com.tencent.qcloud.tuikit.timcommon.bean.TUIMessageBean;
import com.tencent.qcloud.tuikit.timcommon.component.interfaces.ITitleBarLayout;
import com.tencent.qcloud.tuikit.timcommon.component.interfaces.IUIKitCallback;
import com.tencent.qcloud.tuikit.tuicallengine.TUICallDefine;
import com.tencent.qcloud.tuikit.tuicallkit.TUICallKit;
import com.tencent.qcloud.tuikit.tuichat.R;
import com.tencent.qcloud.tuikit.tuichat.TUIChatConstants;
import com.tencent.qcloud.tuikit.tuichat.bean.ChatInfo;
import com.tencent.qcloud.tuikit.tuichat.bean.OnlineStatusBean;
import com.tencent.qcloud.tuikit.tuichat.bean.message.SendGiftMessageBean;
import com.tencent.qcloud.tuikit.tuichat.bean.message.TipsCustomMessageBean;
import com.tencent.qcloud.tuikit.tuichat.classicui.widget.input.InputView;
import com.tencent.qcloud.tuikit.tuichat.presenter.C2CChatPresenter;
import com.tencent.qcloud.tuikit.tuichat.presenter.ChatSinglePresenter;
import com.tencent.qcloud.tuikit.tuichat.util.ChatMessageBuilder;
import com.tencent.qcloud.tuikit.tuichat.util.TUIChatLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TUIC2CChatFragment extends TUIBaseChatFragment implements ChatSinglePresenter.SingleChatView, GiftPop.onSendGiftListener {
    private static final String TAG = TUIC2CChatFragment.class.getSimpleName();

    private ChatInfo chatInfo;
    private C2CChatPresenter presenter;
    private ChatSinglePresenter mPresenter;
    private OnlineStatusBean mOnlineStatusBean;
    private ImageView ivIntroTag;
    private ChatVideoPop chatVideoPop;
    private boolean isAdmin;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        TUIChatLog.i(TAG, "oncreate view " + this);

        baseView = super.onCreateView(inflater, container, savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle == null) {
            return baseView;
        }
        chatInfo = (ChatInfo) bundle.getSerializable(TUIChatConstants.CHAT_INFO);

        if (chatInfo == null) {
            return baseView;
        }

        initView();
        mPresenter = new ChatSinglePresenter(getActivity(), this);
        //客服特殊处理

        String shareData = bundle.getString("shareData");
        if (ObjectUtils.isNotEmpty(shareData)) {
            baseView.postDelayed(() -> {
                TUIMessageBean tuiMessageBean = ChatMessageBuilder.buildCustomMessage(shareData, "", null);
                chatView.sendMessage(tuiMessageBean, false);
            }, 500);
        }
        V2TIMSDKListener v2TIMSDKListener = new V2TIMSDKListener() {
            @Override
            public void onUserStatusChanged(List<V2TIMUserStatus> userStatusList) {
                String myselfUserID = V2TIMManager.getInstance().getLoginUser();
                for (V2TIMUserStatus item : userStatusList) {
                    if (item.getUserID().equals(myselfUserID)) {
                    } else {
                        titleBar.setOnlineStatus(item.getStatusType());
                    }
                }
            }
        };
        V2TIMManager.getInstance().addIMSDKListener(v2TIMSDKListener);
        List<String> userIds = Collections.singletonList(chatInfo.getId());
        V2TIMManager.getInstance().getUserStatus(userIds, new V2TIMValueCallback<List<V2TIMUserStatus>>() {
            @Override
            public void onSuccess(List<V2TIMUserStatus> v2TIMUserStatuses) {
                for (V2TIMUserStatus item : v2TIMUserStatuses) {
                    String myselfUserID = V2TIMManager.getInstance().getLoginUser();
                    if (item.getUserID().equals(myselfUserID)) {
                    } else {
                        titleBar.setOnlineStatus(item.getStatusType());
                    }
                }
            }

            @Override
            public void onError(int code, String desc) {

            }
        });
        V2TIMManager.getInstance().subscribeUserStatus(userIds, new V2TIMCallback() {
            @Override
            public void onSuccess() {

            }

            @Override
            public void onError(int code, String desc) {

            }
        });
        return baseView;
    }


    @Override
    protected void initView() {
        super.initView();


        chatView.setPresenter(presenter);
        presenter.getConfigValueRequest("platformKf", "platformKf", new IUIKitCallback<String>() {
            @Override
            public void onSuccess(String data) {
                isAdmin = data.equals(chatInfo.getId());
                if (isAdmin) {
                    titleBar.getRightTitle().setVisibility(View.GONE);
                    titleBar.setRightIcon(R.drawable.ic_chat_server_more);
                    titleBar.setOnlineStatusGone();
                } else {
                    titleBar.setRightIcon(R.drawable.ic_chat_more);
                    mPresenter.getUserDetails(chatInfo.getId());
                }
            }
        });

        presenter.setChatInfo(chatInfo);
        presenter.setTypingListener(chatView.mTypingListener);
        chatView.setChatInfo(chatInfo);


        titleBar = chatView.getTitleBar();
        titleBar.setRightIcon(R.drawable.img_chat_more);
        titleBar.getRightIcon().setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isAdmin) {
                    Bundle bundle = new Bundle();
                    bundle.putString("userId", chatInfo.getId());
                    bundle.putInt("type", 1);
                    bundle.putSerializable("chatInfo", chatInfo);
                    ARouter.getInstance().build(RoutePathCommon.ACTIVITY_USER_CHAT_DETAILS)
                            .with(bundle)
                            .navigation();
                } else {
                    AppDialogUtils.showTwoBTDialog("提醒", "是否拨打客服电话？", "取消", "拨打", new CommonDialog.OnClickListener() {
                        @Override
                        public void rightOnClick() {
                            presenter.getConfigValueRequest("platformKf", ",phone", new IUIKitCallback<String>() {
                                @Override
                                public void onSuccess(String data) {
                                    PhoneUtils.call(data);
                                }
                            });
                        }
                    });
                }
            }
        });

        InputView inputView = chatView.getInputLayout();
        inputView.setChatInfo(chatInfo);
        inputView.setOnExpandListener(new InputView.OnExpandListener() {
            @Override
            public void onSendGift() {
                showSendGift();
            }

            @Override
            public void onVideoPop() {
//                if (AccountManger.getInstance().getUserInfo().getRealNameStatus() != 2) {
//                    showAuthentication(AccountManger.getInstance().getUserInfo().getRealNameStatus());
//                    return;
//                }
//
//                showVoiceAndroidVideoPop();
            }
        });
        presenter.setChatMessageCallback(new C2CChatPresenter.ChatMessageCallback() {
            @Override
            public void onRecvNewMessage(TUIMessageBean message) {
                if (!isPlaying) {
                    return;
                }
                if (message.onGetDisplayString().contains("【礼物】")) {
                    SendGiftMessageBean sendGiftMessageBean = (SendGiftMessageBean) message;
                    String svga = sendGiftMessageBean.getSvga();
                    ActivityUtils.getTopActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (!TextUtils.isEmpty(svga)) {
                                svgaImageView.addEffect(new SvgaGiftBean(svga, ""), false);
                            }
                        }
                    });
                } else if (message instanceof TipsCustomMessageBean) {
                    String content = ((TipsCustomMessageBean) message).getContent();
                    AppDialogUtils.showTwoBTDialog("提示", content, "取消", "确定", () -> ARouter.getInstance().build(RoutePathCommon.ACTIVITY_AUTH_REAL)
                            .navigation());
                }
            }
        });
    }

    boolean isPlaying = false;

    @Override
    public void onResume() {
        super.onResume();
        isPlaying = true;
        if (!isfrist) {
            mPresenter.getUserDetails(chatInfo.getId());
        }
    }

    boolean isfrist = true;

    @Override
    public void onStop() {
        super.onStop();
        isPlaying = false;
    }

    private void showVoiceAndroidVideoPop() {
        chatVideoPop = new ChatVideoPop(getContext());
        chatVideoPop.showPopupWindow();
        chatVideoPop.setVideoListener(new ChatVideoPop.VideoListener() {
            @Override
            public void onCall() {
                mPresenter.isMoney(chatInfo.getId(), 4);
            }

            @Override
            public void onVideo() {
                mPresenter.isMoney(chatInfo.getId(), 3);
            }
        });
    }

    private void showSendGift() {
        RoomSeatBean roomSeatBean = new RoomSeatBean();
        roomSeatBean.setAvatar(chatInfo.getFaceUrl());
        roomSeatBean.setUserId(chatInfo.getId());
        roomSeatBean.setNickname(chatInfo.getChatName());
        ArrayList<RoomSeatBean> objects = new ArrayList<>();
        objects.add(roomSeatBean);
        GiftPop giftPop = GiftPop.newInstance("", "", false, new ArrayList<>(), objects);
        giftPop.setSize(0, 0);
        giftPop.setShowBottom(true);
        giftPop.setOnSendGiftListener(this);
        giftPop.show(((AppCompatActivity) ActivityUtils.getTopActivity()).getSupportFragmentManager(), "giftPop");
    }


    public void setPresenter(C2CChatPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public C2CChatPresenter getPresenter() {
        return presenter;
    }

    @Override
    public ChatInfo getChatInfo() {
        return chatInfo;
    }

    @Override
    public void focusOnUserSuccess() {
        titleBar.getRightTitle().setText("已关注");
        mOnlineStatusBean.setIsFollow(1);
    }

    @Override
    public void cancelFocusOnUserSuccess() {
        titleBar.getRightTitle().setText("关注");
        mOnlineStatusBean.setIsFollow(0);
    }

    @Override
    public void cancelBlack() {
        ToastUtils.showShort("取消拉黑成功");
        mOnlineStatusBean.setIsBlack(0);
    }

    @Override
    public void addBlack() {
        ToastUtils.showShort("拉黑成功");
        mOnlineStatusBean.setIsBlack(1);
    }

    @Override
    public void getOnlineStatus(OnlineStatusBean bean) {
        mOnlineStatusBean = bean;
    }

    String userRemark = "";

    @Override
    public void getUserDetails(UserDetailsBean bean) {
        isfrist = false;
        String userRemark = bean.getUserRemark();
        if (!TextUtils.isEmpty(userRemark)) {
            this.userRemark = userRemark;
            titleBar.setTitle(userRemark, ITitleBarLayout.Position.MIDDLE);
        }
        String id = chatInfo.getId();
        LogUtils.e("id:" + id);
        titleBar.setOnRoomStatus(bean.getDirectId(), bean.getId());
    }

    @Override
    public void getConfig(String response) {
        //   chatView.tvTips.setVisibility(View.VISIBLE);
        chatView.tvTips.setText(response + "");
    }


    //	通话类型 1-视频速配 2-音频速配 3-视频通话 4-音频通话
    @Override
    public void isMoney(int type) {
        if (type == 3) {
            TUICallKit.createInstance(getContext()).call(chatInfo.getId(), TUICallDefine.MediaType.Video);
        } else {
            TUICallKit.createInstance(getContext()).call(chatInfo.getId(), TUICallDefine.MediaType.Audio);
        }
        if (chatVideoPop != null) {
            chatVideoPop.dismiss();
        }
    }

    @Override
    public void sendGift(GiftCategory.GiftItem item) {
        SendGiftCustomBean sendGiftBean = new SendGiftCustomBean();
        sendGiftBean.setGiftImg(item.getImage());
        sendGiftBean.setGiftNum(item.getCount());
        sendGiftBean.setGiftName(item.getName());
        sendGiftBean.setSvga(item.getImageEffects());
        sendGiftBean.setGiftType(item.getGiftType());
        sendGiftBean.setGiftId(item.getId());
        sendGiftBean.setRecieverId(chatInfo.getId());

        TUIMessageBean msg = ChatMessageBuilder.buildRedCustomMessage(sendGiftBean);
        chatView.sendMessage(msg, true);
        svgaImageView.addEffect(new SvgaGiftBean(sendGiftBean.getSvga(), ""), false);
    }
}
