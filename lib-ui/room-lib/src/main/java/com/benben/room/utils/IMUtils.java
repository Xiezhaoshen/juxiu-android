package com.benben.room.utils;


import static com.benben.widget.effect.RoomCustomMessage.AGREE_ROOM_PK;
import static com.benben.widget.effect.RoomCustomMessage.APPLY_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.APPLY_WHEAT_COUNT;
import static com.benben.widget.effect.RoomCustomMessage.ATTENTION_USER;
import static com.benben.widget.effect.RoomCustomMessage.BEST_APPLY;
import static com.benben.widget.effect.RoomCustomMessage.BIG_GIFT_MSG_TWO;
import static com.benben.widget.effect.RoomCustomMessage.CANCEL_MUTE_USER;
import static com.benben.widget.effect.RoomCustomMessage.CANCEL_ROOM_PK;
import static com.benben.widget.effect.RoomCustomMessage.CANCEL_SCREEN_ESTOPPEL;
import static com.benben.widget.effect.RoomCustomMessage.CHANGE_WISH_NUM;
import static com.benben.widget.effect.RoomCustomMessage.CHAT_MSG;
import static com.benben.widget.effect.RoomCustomMessage.CHAT_MSG_AT;
import static com.benben.widget.effect.RoomCustomMessage.CHAT_MSG_IMG;
import static com.benben.widget.effect.RoomCustomMessage.CHAT_ROOM_SETTINGS;
import static com.benben.widget.effect.RoomCustomMessage.CLEAR_ALL_INGATE;
import static com.benben.widget.effect.RoomCustomMessage.CLOSE_CAMERA;
import static com.benben.widget.effect.RoomCustomMessage.CLOSE_GAME_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.CLOSE_SEAL;
import static com.benben.widget.effect.RoomCustomMessage.CLOSE_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.DECERTIFICATION_ROOM;
import static com.benben.widget.effect.RoomCustomMessage.DISMISS_ROOM;
import static com.benben.widget.effect.RoomCustomMessage.DOWN_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.EMCEE_DOWN;
import static com.benben.widget.effect.RoomCustomMessage.END_SUPER;
import static com.benben.widget.effect.RoomCustomMessage.GAME_RESIDUE;
import static com.benben.widget.effect.RoomCustomMessage.GAME_SEABED;
import static com.benben.widget.effect.RoomCustomMessage.GAME_WHEAT_DATA;
import static com.benben.widget.effect.RoomCustomMessage.HAND_IN_HAND_RESULT;
import static com.benben.widget.effect.RoomCustomMessage.HAND_IN_HAND_SVGA;
import static com.benben.widget.effect.RoomCustomMessage.HZYY_GAME_SEABED;
import static com.benben.widget.effect.RoomCustomMessage.ILLEGAL_MSG;
import static com.benben.widget.effect.RoomCustomMessage.INVITE_ROOM_PK;
import static com.benben.widget.effect.RoomCustomMessage.INVITE_UP_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.IN_PENALTY_START;
import static com.benben.widget.effect.RoomCustomMessage.IN_PENALTY_STOP;
import static com.benben.widget.effect.RoomCustomMessage.IN_PK_ADVANCE_STOP;
import static com.benben.widget.effect.RoomCustomMessage.IN_PK_START;
import static com.benben.widget.effect.RoomCustomMessage.KICK_OUT_ROOM;
import static com.benben.widget.effect.RoomCustomMessage.LAY_GAME_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.MESSAGE_INTO_ROOM;
import static com.benben.widget.effect.RoomCustomMessage.MESSAGE_INTO_ROOM_FOLLOW;
import static com.benben.widget.effect.RoomCustomMessage.MUTE_USER;
import static com.benben.widget.effect.RoomCustomMessage.OPEN_CAMERA;
import static com.benben.widget.effect.RoomCustomMessage.OPEN_GAME_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.OPEN_PEERAGE;
import static com.benben.widget.effect.RoomCustomMessage.OPEN_SEAL;
import static com.benben.widget.effect.RoomCustomMessage.OPEN_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.PAT_USER_LIST;
import static com.benben.widget.effect.RoomCustomMessage.PRESIDE_OVER;
import static com.benben.widget.effect.RoomCustomMessage.QUIT_ROOM;
import static com.benben.widget.effect.RoomCustomMessage.RED_PACKET_LIST;
import static com.benben.widget.effect.RoomCustomMessage.REFRESH_ROOM_RARLEY;
import static com.benben.widget.effect.RoomCustomMessage.REFUSE_APPLY_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.REFUSE_ROOM_PK;
import static com.benben.widget.effect.RoomCustomMessage.ROOM_ONLINE;
import static com.benben.widget.effect.RoomCustomMessage.ROOM_TO_MARRY;
import static com.benben.widget.effect.RoomCustomMessage.ROOM_TO_PAT;
import static com.benben.widget.effect.RoomCustomMessage.ROOM_TO_REGULAR;
import static com.benben.widget.effect.RoomCustomMessage.SCREEN_ESTOPPEL;
import static com.benben.widget.effect.RoomCustomMessage.SEND_BIG_GIFT;
import static com.benben.widget.effect.RoomCustomMessage.SEND_GIFT;
import static com.benben.widget.effect.RoomCustomMessage.SEND_GIFT_PAOPAO;
import static com.benben.widget.effect.RoomCustomMessage.SEND_GIFT_SVGA;
import static com.benben.widget.effect.RoomCustomMessage.SET_BACKDROP;
import static com.benben.widget.effect.RoomCustomMessage.SET_HEART_RATE;
import static com.benben.widget.effect.RoomCustomMessage.START_GAME;
import static com.benben.widget.effect.RoomCustomMessage.START_PAT;
import static com.benben.widget.effect.RoomCustomMessage.START_PLAY;
import static com.benben.widget.effect.RoomCustomMessage.START_SUPER;
import static com.benben.widget.effect.RoomCustomMessage.STOP_GAME;
import static com.benben.widget.effect.RoomCustomMessage.STOP_PAT;
import static com.benben.widget.effect.RoomCustomMessage.STOP_PLAY;
import static com.benben.widget.effect.RoomCustomMessage.SYNC_CAT_WATCH;
import static com.benben.widget.effect.RoomCustomMessage.SYNC_GUIZI_NUM;
import static com.benben.widget.effect.RoomCustomMessage.SYNC_HOT_NUM;
import static com.benben.widget.effect.RoomCustomMessage.SYNC_HOUR_RANKING_PUSH;
import static com.benben.widget.effect.RoomCustomMessage.SYNC_PK_DATA;
import static com.benben.widget.effect.RoomCustomMessage.SYNC_SEABED_REWARDS;
import static com.benben.widget.effect.RoomCustomMessage.SYNC_WHEAT_INFO;
import static com.benben.widget.effect.RoomCustomMessage.TO_DUET;
import static com.benben.widget.effect.RoomCustomMessage.TO_KTV;
import static com.benben.widget.effect.RoomCustomMessage.TRUMPET_MSG;
import static com.benben.widget.effect.RoomCustomMessage.UPDATE_SEEDING_TYPE;
import static com.benben.widget.effect.RoomCustomMessage.UPDATE_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.UP_GAME_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.UP_WHEAT;
import static com.benben.widget.effect.RoomCustomMessage.WHEAT_GIF;
import static com.benben.widget.effect.RoomCustomMessage.WIN_FINSH_NUM;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;

import com.benben.bean.PatEndDetailsBean;
import com.benben.bean.PatUserBean;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.StartPatBean;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.GenerateTestUserSig;
import com.benben.room.bean.CustomChatMsgBean;
import com.benben.room.bean.CustomRedPacketBean;
import com.benben.room.bean.GhostBloodBean;
import com.benben.room.bean.IntoRoomBean;
import com.benben.room.bean.InviteRoomPkBean;
import com.benben.room.bean.InviteUpWheatBean;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.PlanetSetBean;
import com.benben.room.bean.PlanetStatusBean;
import com.benben.room.bean.RedPacketListBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.RoomFriendApplyBean;
import com.benben.room.bean.RoomMusicListBean;
import com.benben.room.bean.RoomOnlineBean;
import com.benben.room.bean.RoomSettingBean;
import com.benben.room.bean.SwitchWheatBean;
import com.benben.room.bean.SyncHourRankingPushBean;
import com.benben.room.bean.UpWheatBean;
import com.benben.room.bean.UserApplyWheatListBean;
import com.benben.room.inter.HandleCustomMsgListener;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.RoomGameDataManager;
import com.benben.room.widget.room.RoomWindowManager;
import com.benben.room.widget.room.danmu.DMBean;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.JsonUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.gson.Gson;
import com.shuyu.textutillib.model.UserModel;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMGroupMemberInfo;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.tencent.imsdk.v2.V2TIMValueCallback;
import com.tencent.imsdk.v2.V2TIMSendCallback;
import com.tencent.imsdk.v2.V2TIMSimpleMsgListener;
import com.tencent.imsdk.v2.V2TIMUserInfo;
import com.tencent.qcloud.tim.push.TIMPushCallback;
import com.tencent.qcloud.tim.push.TIMPushListener;
import com.tencent.qcloud.tim.push.TIMPushManager;
import com.tencent.qcloud.tim.push.TIMPushMessage;
import com.tencent.qcloud.tuicore.TUILogin;
import com.tencent.qcloud.tuicore.interfaces.TUICallback;

import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class IMUtils {

    public static String groupIM = "hzyy";
    public static IMUtils instance;

    public IMUtils() {

    }

    public static IMUtils getInstance() {
        if (instance == null) {
            instance = new IMUtils();
        }
        return instance;
    }

    public void joinGroup(String groupId) {
        // 确保当前单例的 SimpleMsgListener 已挂到 V2TIM（防历史 instance=null 后监听丢失）
        addSimpleMsgListener();
        if (TUILogin.isUserLogined()) {
            V2TIMManager.getInstance().joinGroup(groupId, "加入群聊", new V2TIMCallback() {
                @Override
                public void onSuccess() {
                    Log.e("ywh", "加入群聊-----");

                }

                @Override
                public void onError(int code, String desc) {
                    ToastUtils.showShort(desc);
                }
            });
            return;
        }
        String id = AccountManger.getInstance().getUserInfo().getUserId();
        Log.e("ywh", "id========" + id);
        String userSig = GenerateTestUserSig.genTestUserSig(id);
        TUILogin.login(ActivityUtils.getTopActivity(), GenerateTestUserSig.SDKAPPID, id, userSig, new TUICallback() {
            @Override
            public void onError(final int code, final String desc) {
                LogUtils.e("login_im_error", code + "   " + desc);
            }

            @Override
            public void onSuccess() {
                V2TIMManager.getInstance().joinGroup(groupId, "加入群聊", new V2TIMCallback() {
                    @Override
                    public void onSuccess() {
                        Log.e("ywh", "加入群聊-----");
                    }

                    @Override
                    public void onError(int code, String desc) {
                        LogUtils.e("joinGroup_error", code + "   " + desc);
                    }
                });
            }
        });
    }

    public void addSimpleMsgListener() {
        V2TIMManager.getInstance().removeSimpleMsgListener(v2TIMSimpleMsgListener);
        V2TIMManager.getInstance().addSimpleMsgListener(v2TIMSimpleMsgListener);
    }

    private final V2TIMSimpleMsgListener v2TIMSimpleMsgListener = new V2TIMSimpleMsgListener() {

        @Override
        public void onRecvC2CCustomMessage(String msgID, V2TIMUserInfo sender, byte[] customData) {
            super.onRecvC2CCustomMessage(msgID, sender, customData);
            Log.e("ywh", "接收到自定义的消息----------------");
        }

        @Override
        public void onRecvGroupTextMessage(String msgID, String groupID, V2TIMGroupMemberInfo sender, String text) {
            super.onRecvGroupTextMessage(msgID, groupID, sender, text);
            Log.e("ywh", "接收到群发消息-------" + "groupID---" + groupID + "    text---" + text);
        }


        @Override
        public void onRecvGroupCustomMessage(String msgID, String groupID, V2TIMGroupMemberInfo sender, byte[] customData) {
            super.onRecvGroupCustomMessage(msgID, groupID, sender, customData);
            String customStr = new String(customData);
            try {
                RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
                String oldGroupId = (roomDetails != null && !TextUtils.isEmpty(roomDetails.getId()))
                        ? String.format("%s%s", IMUtils.groupIM, roomDetails.getId())
                        : "";
                // 海洋游戏群消息不依赖房间详情；仅房间群消息在无详情时丢弃
                if (!HZYY_GAME_SEABED.equals(groupID)) {
                    if (TextUtils.isEmpty(oldGroupId) || !oldGroupId.equals(groupID)) {
                        return;
                    }
                }
                JSONObject message = new JSONObject(customStr);
                String cmdType = message.getString("cmd");
                switch (cmdType) {
                    case "CustomCmdMsg":
                        // data 可能是 JSON 字符串，也可能是 JSONObject
                        String data;
                        Object dataObj = message.opt("data");
                        if (dataObj instanceof JSONObject) {
                            data = dataObj.toString();
                        } else {
                            data = message.optString("data", "");
                        }
                        String cmd = JSONUtils.getNoteJson(data, "message_type");
                        if (TextUtils.isEmpty(cmd)) {
                            return;
                        }
                        LogUtils.e("IM_GROUP", "接收到群自定义消息-------" + "groupID---" + groupID, "message_type---" + cmd, "    customData---" + data);
                        // 海洋开奖不依赖房间 UI listener，避免 listener 为空时丢弃结果
                        if (SYNC_SEABED_REWARDS.equals(cmd)) {
                            RoomGameDataManager.getInstance().syncSeabedRewards(data);
                            break;
                        }
                        // 赠送大礼物全服通知：有 effects → enter_view EffectView（同开爵）；否则文字轨兜底（A 区）
                        if (SEND_BIG_GIFT.equals(cmd)) {
                            DMBean sendBigGift = GsonUtils.fromJson(data, DMBean.class);
                            if (sendBigGift != null) {
                                sendBigGift.setCmd(SEND_BIG_GIFT);
                                sendBigGift.setMessageType(SEND_BIG_GIFT);
                                boolean hasEffect = ObjectUtils.isNotEmpty(sendBigGift.getImageEffects());
                                boolean hasMessage = ObjectUtils.isNotEmpty(sendBigGift.getMessage());
                                if (hasEffect) {
                                    // 与 open_peerage 同槽：enter_view + EffectView，不横滚
                                    if (handleCustomMsgListener != null) {
                                        handleCustomMsgListener.roomBigGiftBanner(sendBigGift);
                                    } else if (RoomDataManager.getInstance().isShowDanMu()) {
                                        RoomWindowManager.getInstance(ActivityUtils.getTopActivity())
                                                .addDanmu(sendBigGift);
                                    }
                                } else if (hasMessage) {
                                    sendBigGift.setType("1");
                                    if (handleCustomMsgListener != null) {
                                        handleCustomMsgListener.trumpetMsg(sendBigGift);
                                    } else if (RoomDataManager.getInstance().isShowDanMu()) {
                                        RoomWindowManager.getInstance(ActivityUtils.getTopActivity())
                                                .addDanmu(sendBigGift);
                                    }
                                }
                            }
                            break;
                        }
                        if (handleCustomMsgListener == null) {
                            return;
                        }
                        switch (cmd) {
                            case CHAT_MSG:   //聊天消息  普通文本消息
                            case CHAT_MSG_AT:   //聊天消息  普通文本消息
                            case CHAT_MSG_IMG:   //聊天消息  图片消息
                            case SEND_GIFT://赠送礼物消息
                            case SEND_GIFT_PAOPAO://泡泡礼物
                                CustomChatMsgBean.ChatMsgBean chatMessage = new Gson().fromJson(data, CustomChatMsgBean.ChatMsgBean.class);
                                RoomDataManager.getInstance().addChatMsg(chatMessage, null);
                                break;
                            case UP_WHEAT:
                                UpWheatBean upWheatBean = GsonUtils.fromJson(data, UpWheatBean.class);
                                normalizeWheatBean(upWheatBean);
                                handleCustomMsgListener.upWheat(upWheatBean);
                                break;
                            case DOWN_WHEAT:
                                UpWheatBean downWheat = GsonUtils.fromJson(data, UpWheatBean.class);
                                normalizeWheatBean(downWheat);
                                handleCustomMsgListener.downWheat(downWheat);
                                break;
                            case REFUSE_APPLY_WHEAT:
                                String userName = JSONUtils.getNoteJson(data, "user_name");
                                String userId = JSONUtils.getNoteJson(data, "user_id");
                                handleCustomMsgListener.refuseWheat(userId, userName);
                                break;
                            case APPLY_WHEAT_COUNT:
                                String count = JSONUtils.getNoteJson(data, "count");
                                handleCustomMsgListener.applyWheatCount(count);
                                break;
                            case MUTE_USER:
                                handleCustomMsgListener.estoppel(1, JSONUtils.getNoteJson(data, "user_id"), JSONUtils.getNoteJson(data, "user_nickname"));
                                break;
                            case CANCEL_MUTE_USER:
                                handleCustomMsgListener.estoppel(0, JSONUtils.getNoteJson(data, "user_id"), JSONUtils.getNoteJson(data, "user_nickname"));
                                break;
                            case OPEN_WHEAT:
                            case OPEN_GAME_WHEAT:
                                handleCustomMsgListener.microphone(1, JSONUtils.getNoteJson(data, "user_id"), JSONUtils.getNoteJson(data, "position"), JSONUtils.getNoteJson(data, "id"));
                                break;
                            case CLOSE_WHEAT:
                            case CLOSE_GAME_WHEAT:
                                handleCustomMsgListener.microphone(0, JSONUtils.getNoteJson(data, "user_id"), JSONUtils.getNoteJson(data, "position"), JSONUtils.getNoteJson(data, "id"));
                                break;
                            case OPEN_SEAL:
                                handleCustomMsgListener.closedWheat(0, JSONUtils.getNoteJson(data, "id"));
                                break;
                            case CLOSE_SEAL:
                                handleCustomMsgListener.closedWheat(1, JSONUtils.getNoteJson(data, "id"));
                                break;
                            case KICK_OUT_ROOM:
                                UpWheatBean kickOutRoom = GsonUtils.fromJson(data, UpWheatBean.class);
                                normalizeWheatBean(kickOutRoom);
                                kickOutRoom.setPosition(-1);
                                if (TextUtils.isEmpty(kickOutRoom.getUser_id()) && !TextUtils.isEmpty(kickOutRoom.getUserId())) {
                                    kickOutRoom.setUser_id(kickOutRoom.getUserId());
                                }
                                String kickUserId = kickOutRoom.getUser_id();
                                if (!TextUtils.isEmpty(kickUserId)) {
                                    for (RoomSeatBean roomSeatBean : RoomDataManager.getInstance().getRoomSeatBeans()) {
                                        if (kickUserId.equals(roomSeatBean.getUserId())) {
                                            kickOutRoom.setPosition(roomSeatBean.getBarleyNum());
                                            break;
                                        }
                                    }
                                }
                                handleCustomMsgListener.kickOutRoom(kickOutRoom);
                                break;
                            case DECERTIFICATION_ROOM:
                            case DISMISS_ROOM:
                                handleCustomMsgListener.closeRoom();
                                break;
                            case SEND_GIFT_SVGA:
                                String svga = JSONUtils.getNoteJson(data, "svga");
                                String md5 = JSONUtils.getNoteJson(data, "svgaMd5");
//                                if (ObjectUtils.isNotEmpty(svga)) {
//                                    handleCustomMsgListener.sendGiftSvgaUrl(svga, md5);
//                                }
                                RoomDataManager.getInstance().sendGiftSvgaUrl(svga, md5);
                                break;
                            case INVITE_UP_WHEAT:
                                InviteUpWheatBean inviteUpWheatBean = GsonUtils.fromJson(data, InviteUpWheatBean.class);
                                handleCustomMsgListener.inviteUpWheat(inviteUpWheatBean);
                                break;
                            case ROOM_ONLINE:  //房间人数
                                RoomOnlineBean roomOnlineBean = GsonUtils.fromJson(data, RoomOnlineBean.class);
                                handleCustomMsgListener.roomOnline(roomOnlineBean);
                                break;
                            case CHAT_ROOM_SETTINGS:
                                RoomSettingBean roomSettingBean = GsonUtils.fromJson(data, RoomSettingBean.class);
                                if (ObjectUtils.isNotEmpty(roomSettingBean)) {
                                    RoomDataManager.getInstance().setAutomatic(String.valueOf(roomSettingBean.getAutomatic()));
                                    String announcement = roomSettingBean.getAnnouncement();
                                    String title = roomSettingBean.getTitle();
                                    RoomDataManager.getInstance().setAnnouncement(announcement);
                                    RoomDataManager.getInstance().setImage(roomSettingBean.getImage());
                                    RoomDataManager.getInstance().setTitle(title);
                                    RoomDataManager.getInstance().setShowGiftNum(String.valueOf(roomSettingBean.getShowGiftNum()));
                                }
                                break;
                            case CHANGE_WISH_NUM:
                                String wishNum = JSONUtils.getNoteJson(data, "wishNum");
                                String finishWishNum = JSONUtils.getNoteJson(data, "finishWishNum");
                                handleCustomMsgListener.changeWishNum(finishWishNum, wishNum);
                                break;
                            case RED_PACKET_LIST:
                                CustomRedPacketBean customRedPacketBean = JSONUtils.jsonString2Bean(data, CustomRedPacketBean.class);
                                if (ObjectUtils.isNotEmpty(customRedPacketBean)) {
                                    List<RedPacketListBean> directPacketList = customRedPacketBean.getElementData();
                                    if (directPacketList == null) {
                                        directPacketList = new ArrayList<>();
                                    }
                                    ArrayList<RedPacketListBean> objects = new ArrayList<>();
                                    for (RedPacketListBean redPacketListBean : directPacketList) {
                                        if (redPacketListBean != null) {
                                            redPacketListBean.setCountdownTime(redPacketListBean.getStartTime() - redPacketListBean.getCurrentTime());
                                            redPacketListBean.setRemainingTime(redPacketListBean.getStartTime() - redPacketListBean.getCurrentTime());
                                            objects.add(redPacketListBean);
                                        }
                                    }
                                    RoomDataManager.getInstance().addRedPackets(objects);
                                }
                                break;
                            case PRESIDE_OVER:
                                handleCustomMsgListener.presideOver(JSONUtils.getNoteJson(data, "user_id"), JSONUtils.getNoteJson(data, "presideOver"));
                                break;
                            case TRUMPET_MSG:
                                DMBean danmuBean = GsonUtils.fromJson(data, DMBean.class);
                                danmuBean.setCmd(TRUMPET_MSG);
                                handleCustomMsgListener.trumpetMsg(danmuBean);
                                break;
                            case CLEAR_ALL_INGATE:
                                handleCustomMsgListener.clearMessage();
                                break;
                            case SYNC_WHEAT_INFO:
                                UpWheatBean wheatBean = GsonUtils.fromJson(data, UpWheatBean.class);
                                handleCustomMsgListener.syncWheatInfo(wheatBean.getBarleyList());
                                break;
                            case QUIT_ROOM:
                                UpWheatBean onlineUser = GsonUtils.fromJson(data, UpWheatBean.class);
                                List<RoomDetailsBean.UserDirectVOListDTO> userDirectVOList = onlineUser.getUserDirectVOList();
                                if (userDirectVOList != null) {
                                    handleCustomMsgListener.syncOnlineUser(userDirectVOList);
                                }
                                break;
                            case SYNC_HOT_NUM:
                                String popularityNum = JSONUtils.getNoteJson(data, "popularityNumStr");
                                RoomDataManager.getInstance().setPopularityNum(popularityNum);
                                break;
                            case MESSAGE_INTO_ROOM:
                                IntoRoomBean intoRoomBean = GsonUtils.fromJson(data, IntoRoomBean.class);
                                RoomDataManager.getInstance().addChatMsg(IMUtils.getInstance().getIntoRoomMessageBean(intoRoomBean), intoRoomBean);
                                break;
                            case ATTENTION_USER:
                                CustomChatMsgBean.ChatMsgBean attentionBean = new CustomChatMsgBean.ChatMsgBean();
                                attentionBean.setMessage_type(ATTENTION_USER);
                                attentionBean.setUserId(JSONUtils.getNoteJson(data, "user_id"));
                                attentionBean.setUserName(JSONUtils.getNoteJson(data, "user_name"));
                                attentionBean.setUserAvatar(JSONUtils.getNoteJson(data, "user_avatar"));
                                attentionBean.setReceiveUserId(JSONUtils.getNoteJson(data, "receive_user_id"));
                                attentionBean.setReceiveName(JSONUtils.getNoteJson(data, "receive_user_name"));
                                RoomDataManager.getInstance().addChatMsg(attentionBean, null);
                                break;
                            case START_SUPER:
                                RoomDataManager.getInstance().syncSuperWkStatus(1);
                                break;
                            case END_SUPER:
                                RoomDataManager.getInstance().syncSuperWkStatus(0);
                                break;
                            case ILLEGAL_MSG:
                                String msg = JSONUtils.getNoteJson(data, "msg");
                                handleCustomMsgListener.illEgalMsg(msg, JSONUtils.getNoteJson(data, "userId"));
                                break;
                            case SCREEN_ESTOPPEL:
                                handleCustomMsgListener.screenEstoppel(1, JSONUtils.getNoteJson(data, "user_id"), JSONUtils.getNoteJson(data, "user_nickname"));
                                break;
                            case CANCEL_SCREEN_ESTOPPEL:
                                handleCustomMsgListener.screenEstoppel(0, JSONUtils.getNoteJson(data, "user_id"), JSONUtils.getNoteJson(data, "user_nickname"));
                                break;
                            case UPDATE_WHEAT:
                                SwitchWheatBean switchWheatBean = GsonUtils.fromJson(data, SwitchWheatBean.class);
                                RoomDataManager.getInstance().switchWheat(switchWheatBean.getFromBarley(), switchWheatBean.getToBarley());
                                break;
                            case START_PLAY:
                                RoomMusicListBean roomMusicListBean = GsonUtils.fromJson(data, RoomMusicListBean.class);
                                RoomDataManager.getInstance().setPlayMusic(roomMusicListBean);
                                break;
                            case STOP_PLAY:
                                String playStatus = JSONUtils.getNoteJson(data, "playStatus");
                                if ("2".equals(playStatus)) {
                                    RoomDataManager.getInstance().setPauseMusic();
                                } else {
                                    RoomDataManager.getInstance().setStopMusic();
                                }
                                break;
                            case WHEAT_GIF:
                                String wheatId = JSONUtils.getNoteJson(data, "wheatId");
                                String id = JSONUtils.getNoteJson(data, "userId");
                                String gifUrl = JSONUtils.getNoteJson(data, "gifUrl");
                                RoomDataManager.getInstance().showWheatGif(wheatId, id, gifUrl);
                                break;
                            case BIG_GIFT_MSG_TWO:
                                DMBean dmBean = GsonUtils.fromJson(data, DMBean.class);
                                handleCustomMsgListener.roomBigGiftBanner(dmBean);
                                break;
                            case BEST_APPLY:
                                RoomFriendApplyBean friendApplyBean = GsonUtils.fromJson(data, RoomFriendApplyBean.class);
                                handleCustomMsgListener.bestApply(friendApplyBean);
                                break;
                            case STOP_GAME:
                                RoomDetailsBean stopGameDetails = RoomDataManager.getInstance().getRoomDetails();
                                if (stopGameDetails != null) {
                                    stopGameDetails.setTrigonalGameId("");
                                }
                                RoomGameDataManager.getInstance().setGameId("");
                                RoomGameDataManager.getInstance().setStartUserId("");
                                String wheatList = JsonUtils.getString(data, "barleyList");
                                if (ObjectUtils.isNotEmpty(wheatList)) {
                                    Type arrayType = GsonUtils.getListType(RoomSeatBean.class);
                                    List<RoomSeatBean> barleyListBean = GsonUtils.fromJson(wheatList, arrayType);
                                    RoomDataManager.getInstance().setRoomSeatBeans(barleyListBean, true);
                                }
                                RoomGameDataManager.getInstance().stopGame();
                                break;
                            case START_GAME:
                                RoomDetailsBean startGameDetails = RoomDataManager.getInstance().getRoomDetails();
                                if (startGameDetails != null) {
                                    startGameDetails.setTrigonalGameId(JsonUtils.getString(data, "trigonalGameId"));
                                }
                                RoomGameDataManager.getInstance().loadGame(JsonUtils.getString(data, "userId"), JsonUtils.getString(data, "trigonalGameId"));
                                break;
                            case GAME_WHEAT_DATA:
                                String barleyList = JsonUtils.getString(data, "barleyList");
                                if (ObjectUtils.isNotEmpty(barleyList)) {
                                    Type arrayType = GsonUtils.getListType(RoomSeatBean.class);
                                    List<RoomSeatBean> barleyListBean = GsonUtils.fromJson(barleyList, arrayType);
                                    RoomDataManager.getInstance().setGameWheatData(barleyListBean, true);
                                }
                                break;
                            case ROOM_TO_MARRY:
                                UpWheatBean marryBean = GsonUtils.fromJson(data, UpWheatBean.class);
                                RoomDataManager.getInstance().changeWheatData(marryBean.getBarleyList(), 99);
                                break;
                            case ROOM_TO_PAT:
                                UpWheatBean patWheatData = GsonUtils.fromJson(data, UpWheatBean.class);
                                RoomDataManager.getInstance().changeWheatData(patWheatData.getBarleyList(), 100);
                                break;
                            case UPDATE_SEEDING_TYPE:
                            case ROOM_TO_REGULAR:
                                UpWheatBean regularWheatData = GsonUtils.fromJson(data, UpWheatBean.class);
                                RoomDataManager.getInstance().changeWheatData(regularWheatData.getBarleyList(), regularWheatData.getRoomType());
                                break;
                            case START_PAT:
                                StartPatBean startPatBean = GsonUtils.fromJson(data, StartPatBean.class);
                                RoomDataManager.getInstance().startAuction(startPatBean);
                                break;
                            case STOP_PAT:
                                PatEndDetailsBean patEndDetailsBean = GsonUtils.fromJson(data, PatEndDetailsBean.class);
                                RoomDataManager.getInstance().endAuction(patEndDetailsBean);
                                break;
                            case PAT_USER_LIST:
                                String patUserList = JsonUtils.getString(data, "patUserList");
                                if (ObjectUtils.isNotEmpty(patUserList)) {
                                    Type arrayType = GsonUtils.getListType(PatUserBean.class);
                                    List<PatUserBean> barleyListBean = GsonUtils.fromJson(patUserList, arrayType);
                                    RoomDataManager.getInstance().setPatUserList(barleyListBean);
                                }
                                break;
                            case LAY_GAME_WHEAT:
                                UpWheatBean layGameWheat = GsonUtils.fromJson(data, UpWheatBean.class);
                                RoomDataManager.getInstance().downGameWheat(layGameWheat);
                                break;
                            case UP_GAME_WHEAT:
                                UpWheatBean upGameWheat = GsonUtils.fromJson(data, UpWheatBean.class);
                                RoomDataManager.getInstance().upGameWheat(upGameWheat);
                                break;
                            case EMCEE_DOWN:
                                UpWheatBean allWheat = GsonUtils.fromJson(data, UpWheatBean.class);
                                RoomDataManager.getInstance().emceeDown(allWheat.getBarleyList());
                                break;
                            case SET_HEART_RATE:
                                PlanetSetBean heartRateBean = GsonUtils.fromJson(data, PlanetSetBean.class);
                                RoomDataManager.getInstance().setHeartRate(heartRateBean);
                                PlanetStatusBean statusBean = new PlanetStatusBean();
                                statusBean.setStage(1);
                                RoomDataManager.getInstance().changePlanetState(statusBean);
                                break;
                            case GAME_RESIDUE:
                                PlanetStatusBean planetStatusBean = GsonUtils.fromJson(data, PlanetStatusBean.class);
                                RoomDataManager.getInstance().changePlanetState(planetStatusBean);
                                break;
                            case REFRESH_ROOM_RARLEY:
                                PlanetStatusBean refreshWheat = GsonUtils.fromJson(data, PlanetStatusBean.class);
                                RoomDataManager.getInstance().emceeDown(refreshWheat.getBarleyList());
                                RoomDataManager.getInstance().setCardiacValue(refreshWheat.getHeartRateValue());
                                break;
                            case HAND_IN_HAND_SVGA:
                                PlanetStatusBean planetResult = GsonUtils.fromJson(data, PlanetStatusBean.class);
                                RoomDataManager.getInstance().setPlanetResult(planetResult);
                                break;
                            case HAND_IN_HAND_RESULT:
                                break;
                            case SET_BACKDROP:
                                // has 区分「未下发 effects」与「明确空串」；同 id 缺字段时保留乐观写入的动效
                                String backdropImg = JsonUtils.getString(data, "backdropImg");
                                String backdropId = JsonUtils.getString(data, "backdropId");
                                if (ObjectUtils.isEmpty(backdropId)) {
                                    backdropId = JsonUtils.getString(data, "directBackdropId");
                                }
                                String backdropEffects;
                                try {
                                    JSONObject backdropObj = new JSONObject(data);
                                    if (ObjectUtils.isEmpty(backdropImg) && backdropObj.has("backdropImg")) {
                                        backdropImg = backdropObj.optString("backdropImg", "");
                                    }
                                    if (backdropObj.has("backdropEffects")) {
                                        backdropEffects = backdropObj.optString("backdropEffects", "");
                                    } else {
                                        RoomDetailsBean curDetails = RoomDataManager.getInstance().getRoomDetails();
                                        String curId = curDetails != null ? curDetails.getDirectBackdropId() : null;
                                        String curEffects = curDetails != null ? curDetails.getBackdropEffects() : null;
                                        if (ObjectUtils.isNotEmpty(backdropId)
                                                && backdropId.equals(curId)
                                                && ObjectUtils.isNotEmpty(curEffects)) {
                                            backdropEffects = null; // 保留乐观动效
                                        } else {
                                            backdropEffects = ""; // 换背景且无 effects → 静图
                                        }
                                    }
                                } catch (Exception ignore) {
                                    backdropEffects = "";
                                }
                                RoomDataManager.getInstance().setBackdrop(backdropImg, backdropEffects, backdropId);
                                break;
                            case IN_PK_START:
                            case IN_PENALTY_START:
                                PkInfoBean pkInfoBean = GsonUtils.fromJson(data, PkInfoBean.class);
                                RoomDataManager.getInstance().setPkInfo(pkInfoBean);
                                break;
                            case IN_PK_ADVANCE_STOP:
                                RoomDataManager.getInstance().setPKMode(false);
                                break;
                            case IN_PENALTY_STOP:
                                PkInfoBean pkInfoBean1 = RoomDataManager.getInstance().getPkInfoBean();
                                if (pkInfoBean1 != null) {
                                    pkInfoBean1.setPkStatus(4);
                                    RoomDataManager.getInstance().setPkInfo(pkInfoBean1);
                                }
                                break;
                            case SYNC_PK_DATA:
                                String blueTeamValue = JsonUtils.getString(data, "blueTeamValue");
                                String redTeamValue = JsonUtils.getString(data, "redTeamValue");
                                String redSendUser = JsonUtils.getString(data, "redSendUser");
                                if (ObjectUtils.isNotEmpty(redSendUser)) {
                                    Type arrayType = GsonUtils.getListType(PkInfoBean.PkSendUser.class);
                                    List<PkInfoBean.PkSendUser> sendUserList = GsonUtils.fromJson(redSendUser, arrayType);
                                    RoomDataManager.getInstance().getPkInfoBean().setRedSendUser(sendUserList);
                                }
                                String blueSendUser = JsonUtils.getString(data, "blueSendUser");
                                if (ObjectUtils.isNotEmpty(blueSendUser)) {
                                    Type arrayType = GsonUtils.getListType(PkInfoBean.PkSendUser.class);
                                    List<PkInfoBean.PkSendUser> sendUserList = GsonUtils.fromJson(blueSendUser, arrayType);
                                    RoomDataManager.getInstance().getPkInfoBean().setBlueSendUser(sendUserList);
                                }
                                RoomDataManager.getInstance().syncPkData(blueTeamValue, redTeamValue);
                                break;
                            case INVITE_ROOM_PK:
                                InviteRoomPkBean inviteRoomPkBean = GsonUtils.fromJson(data, InviteRoomPkBean.class);
                                RoomDataManager.getInstance().invitePk(inviteRoomPkBean);
                                break;
                            case AGREE_ROOM_PK:
                                InviteRoomPkBean agreeRoomPk = GsonUtils.fromJson(data, InviteRoomPkBean.class);
                                RoomDataManager.getInstance().agreeRoomPk(agreeRoomPk);
                                break;
                            case REFUSE_ROOM_PK:
                                String inviteDirectId = JsonUtils.getString(data, "inviteDirectId");
                                RoomDataManager.getInstance().refuseRoomPk(inviteDirectId);
                                break;
                            case CANCEL_ROOM_PK:
                                RoomDataManager.getInstance().cancelInvitePk();
                                break;
                            case SYNC_CAT_WATCH:
                                String winType = JsonUtils.getString(data, "winType");
                                RoomGameDataManager.getInstance().syncCatWatch(winType);
                                break;
                            case WIN_FINSH_NUM:
                                String fishNum = JsonUtils.getString(data, "fishNum");
                                String windUserId = JsonUtils.getString(data, "userId");
                                RoomGameDataManager.getInstance().winFishNum(windUserId, fishNum);
                                break;
                            case SYNC_GUIZI_NUM:
                                GhostBloodBean ghostBloodBean = GsonUtils.fromJson(data, GhostBloodBean.class);
                                RoomGameDataManager.getInstance().syncGuiziNum(ghostBloodBean);
                                break;
                            case CLOSE_CAMERA:
                                UpWheatBean closeCamera = GsonUtils.fromJson(data, UpWheatBean.class);
                                RoomDataManager.getInstance().setCameraStatus(0, closeCamera.getUser_id());
                                break;
                            case OPEN_CAMERA:
                                UpWheatBean openCamera = GsonUtils.fromJson(data, UpWheatBean.class);
                                RoomDataManager.getInstance().setCameraStatus(1, openCamera.getUser_id());
                                break;
                            case APPLY_WHEAT:
                                UserApplyWheatListBean userApplyWheatListBean = GsonUtils.fromJson(data, UserApplyWheatListBean.class);
                                RoomDataManager.getInstance().setUserApplyWheatList(userApplyWheatListBean);
                                break;
                            case TO_DUET, TO_KTV:
                                UpWheatBean duetBean = GsonUtils.fromJson(data, UpWheatBean.class);
                                RoomDataManager.getInstance().changeWheatData(duetBean.getBarleyList(), 4);
                                break;
                            case SYNC_HOUR_RANKING_PUSH:
                                SyncHourRankingPushBean syncHourRankingPushBean = GsonUtils.fromJson(data, SyncHourRankingPushBean.class);
                                RoomDataManager.getInstance().syncHourRankingPush(syncHourRankingPushBean);
                                break;
                            case OPEN_PEERAGE:
                                // 开通爵位横幅：与大礼物横幅同槽（enter_view + EffectView）
                                DMBean openPeerageBean = GsonUtils.fromJson(data, DMBean.class);
                                if (openPeerageBean != null) {
                                    if (ObjectUtils.isEmpty(openPeerageBean.getMessageType())) {
                                        openPeerageBean.setMessageType(OPEN_PEERAGE);
                                    }
                                    handleCustomMsgListener.roomBigGiftBanner(openPeerageBean);
                                }
                                break;
                            case GAME_SEABED:
                                // 房间群推送的海洋游戏横幅 → game_view（图示「游戏通知」），勿与爵位 enter_view 混槽
                                DMBean gameSeabed = GsonUtils.fromJson(data, DMBean.class);
                                if (gameSeabed != null) {
                                    if (ObjectUtils.isEmpty(gameSeabed.getMessageType())) {
                                        gameSeabed.setMessageType(GAME_SEABED);
                                    }
                                    handleCustomMsgListener.roomGameBanner(gameSeabed);
                                }
                                break;
                        }
                        break;
                }
            } catch (JSONException e) {
                LogUtils.e(e.getLocalizedMessage());
            }
        }
    };

    /**
     * 组装基本消息
     *
     * @param content
     * @return
     */
    private CustomChatMsgBean getMessageBean(String messageType, String content, UserModel userModel, String wheatId, String gifUrl) {
        CustomChatMsgBean bean = new CustomChatMsgBean();
        bean.setCmd("CustomCmdMsg");
        CustomChatMsgBean.ChatMsgBean dataBean = new CustomChatMsgBean.ChatMsgBean();
        dataBean.setMessage_type(messageType);
        if (CHAT_MSG_IMG.equals(messageType)) {
            dataBean.setImgUrl(content);
        } else if (WHEAT_GIF.equals(messageType)) {
            dataBean.setWheatId(wheatId);
            dataBean.setGifUrl(gifUrl);
        } else {
            dataBean.setContent(content);
        }
        dataBean.setUserId(AccountManger.getInstance().getUserId());
        dataBean.setUserName(AccountManger.getInstance().getUserName());
        if (userModel != null) {
            dataBean.setTargetUserId(userModel.getUser_id());
            dataBean.setTargetUserName(userModel.getUser_name());
        }
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        dataBean.setUserIdentity(roomDetails != null ? String.valueOf(roomDetails.getUserIdentity()) : "2");
        UserInfo userInfo = AccountManger.getInstance().getUserInfo();
        String bubbleImage = userInfo != null ? userInfo.getChatBubbleImage() : null;
        dataBean.setBubble(bubbleImage);
        // 发送时仅在有特效时写入缓存；无特效由佩戴同步显式记空，避免资料缺字段误清空 VIP 映射
        if (userInfo != null) {
            DynamicBubbleEffectsHelper.rememberBubbleEffectsIfPresent(
                    bubbleImage,
                    userInfo.getChatBubbleEffects()
            );
        }
        String wealthImage = userInfo != null ? userInfo.getWealthImage() : null;
        dataBean.setWealthImage(wealthImage);
        dataBean.setNameplateName(AccountManger.getInstance().getUserInfo().getNameplateName());
        dataBean.setNameplateImage(AccountManger.getInstance().getUserInfo().getNameplateImage());
        dataBean.setKingName(AccountManger.getInstance().getUserInfo().getKingName());
        dataBean.setPeerageImage(AccountManger.getInstance().getUserInfo().getPeerageImage());
        dataBean.setCharmImage(AccountManger.getInstance().getUserInfo().getCharmImage());
        dataBean.setUserAvatar(AccountManger.getInstance().getUserInfo().getAvatar());
        dataBean.setAvatarFrameImage(AccountManger.getInstance().getUserInfo().getAvatarFrameImage());
        bean.setData(dataBean);
        return bean;
    }

    /**
     * 进场消息
     *
     * @param bean
     * @return
     */
    public CustomChatMsgBean.ChatMsgBean getIntoRoomMessageBean(IntoRoomBean bean) {
        CustomChatMsgBean.ChatMsgBean dataBean = new CustomChatMsgBean.ChatMsgBean();
        dataBean.setMessage_type(ObjectUtils.isNotEmpty(bean.getFollow_user_id()) ? MESSAGE_INTO_ROOM_FOLLOW : MESSAGE_INTO_ROOM);
        dataBean.setUserId(bean.getUser_id());
        dataBean.setUserName(bean.getUser_name());
        dataBean.setUserIdentity(bean.getUser_identity() + "");
        String nameplateImage = bean.getNameplate_image();
        dataBean.setNameplateImage(nameplateImage);
        dataBean.setNameplateName(bean.getNameplate_name());
        String wealthImage = bean.getWealth_image();
        dataBean.setKingName(bean.getKing_name());
        dataBean.setWealthImage(wealthImage);
        dataBean.setReceiveName(bean.getFollow_user_name());
        dataBean.setReceiveUserId(bean.getFollow_user_id());
        dataBean.setCharmImage(bean.getCharm_image());
        return dataBean;
    }

    /**
     * 发送带@的消息
     *
     * @param messageType
     * @param content
     * @param userModel
     */
    public void sendChatMessage(String messageType, String content, UserModel userModel, String wheatId, String gifUrl) {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails == null || TextUtils.isEmpty(roomDetails.getId())) {
            return;
        }
        String id = String.format("%s%s", groupIM, roomDetails.getId());
        if (roomDetails.getIsScreenBanned() == 1) {
            ToastUtils.showShort("您已被平台限制发言");
            return;
        }
        if (roomDetails.getIsBanned() == 1) {
            ToastUtils.showShort("您已被限制发言");
            return;
        }
        CustomChatMsgBean messageBean = getMessageBean(messageType, content, userModel, wheatId, gifUrl);
        Gson gson = new Gson();
        String data = gson.toJson(messageBean);
        V2TIMManager.getInstance().sendGroupCustomMessage(data.getBytes(), id, V2TIMMessage.V2TIM_PRIORITY_HIGH, new V2TIMSendCallback<V2TIMMessage>() {
            @Override
            public void onProgress(int i) {
            }

            @Override
            public void onSuccess(V2TIMMessage v2TIMMessage) {
                if (id.equals(v2TIMMessage.getGroupID())) {
                    RoomDataManager.getInstance().addChatMsg(messageBean.getData(), null);
                    // 同步一份到后端，其他人进房时能看到最近 1 分钟的聊天
                    if (roomDetails != null && !TextUtils.isEmpty(roomDetails.getId())) {
                        recordChatToServer(roomDetails.getId(), data);
                    }
                }
            }

            @Override
            public void onError(int i, String s) {
                Log.e("ywh", "i==== " + i + s);
            }
        });
    }

    /**
     * 发送群聊消息
     *
     * @param messageType
     * @param content
     */
    public void sendChatMessage(String messageType, String content) {
        sendChatMessage(messageType, content, null);
    }

    public void sendChatMessage(String messageType, String content, UserModel userModel) {
        sendChatMessage(messageType, content, userModel, "", "");
    }

    /**
     * 发送麦位表情
     *
     * @param wheatId
     * @param gifUrl
     */
    public void sendWheatGif(String wheatId, String gifUrl) {
        sendChatMessage(WHEAT_GIF, "", null, wheatId, gifUrl);
    }

    /**
     * 仅应由当前活跃 BaseRoomView 持有；销毁时务必置 null，避免切房/退房串消息。
     */
    private HandleCustomMsgListener handleCustomMsgListener;

    public void setHandleCustomMsgListener(HandleCustomMsgListener handleCustomMsgListener) {
        IMUtils.this.handleCustomMsgListener = handleCustomMsgListener;
    }

    /**
     * 统一 user_id / userId、wheatList / barleyList 字段，避免服务端字段不一致导致空座位刷新。
     */
    private void normalizeWheatBean(UpWheatBean bean) {
        if (bean == null) {
            return;
        }
        if (TextUtils.isEmpty(bean.getUser_id()) && !TextUtils.isEmpty(bean.getUserId())) {
            bean.setUser_id(bean.getUserId());
        } else if (TextUtils.isEmpty(bean.getUserId()) && !TextUtils.isEmpty(bean.getUser_id())) {
            bean.setUserId(bean.getUser_id());
        }
        if (ObjectUtils.isEmpty(bean.getWheatList()) && ObjectUtils.isNotEmpty(bean.getBarleyList())) {
            bean.setWheatList(bean.getBarleyList());
        } else if (ObjectUtils.isEmpty(bean.getBarleyList()) && ObjectUtils.isNotEmpty(bean.getWheatList())) {
            bean.setBarleyList(bean.getWheatList());
        }
    }

    public void exitGroup(String groupId) {
        V2TIMManager.getInstance().quitGroup(groupId, new V2TIMCallback() {
            @Override
            public void onSuccess() {
                LogUtils.e("IM退出群组成功");
            }

            @Override
            public void onError(int code, String desc) {
                LogUtils.e("IM退出群组失败", desc);
            }
        });
    }

    public void onDestroy(String groupId) {
        if (!TextUtils.isEmpty(groupId)) {
            V2TIMManager.getInstance().quitGroup(groupId, new V2TIMCallback() {
                @Override
                public void onSuccess() {
                    LogUtils.e("IM退出群组成功");
                }

                @Override
                public void onError(int code, String desc) {
                    LogUtils.e("IM退出群组失败", desc);
                }
            });
        }
        // 只清业务 listener，禁止 instance=null：
        // 单例置空后 V2TIM 仍持有旧 SimpleMsgListener，再进房 getInstance 新建实例却未 addListener，导致踢人/上下麦等全失效。
        handleCustomMsgListener = null;
    }

    public void logOut() {
        removePushListener();
        TIMPushManager.getInstance().unRegisterPush(null);
        V2TIMManager.getInstance().removeSimpleMsgListener(v2TIMSimpleMsgListener);
        V2TIMManager.getInstance().logout(new V2TIMCallback() {
            @Override
            public void onSuccess() {
                LogUtils.e("IM退出成功");
            }

            @Override
            public void onError(int i, String s) {
                LogUtils.e("IM退出失败" + s + i);
            }
        });
    }

    public void initPush(Context context) {
        addSimpleMsgListener();
        TIMPushManager.getInstance().removePushListener(pushListener);
        TIMPushManager.getInstance().addPushListener(pushListener);
        TIMPushManager.getInstance().disablePostNotificationInForeground(true);
        TIMPushManager.getInstance().registerPush(context, GenerateTestUserSig.SDKAPPID, GenerateTestUserSig.SDK_APP_KEY, new TIMPushCallback() {
            @Override
            public void onSuccess(Object data) {
                LogUtils.e("推送注册成功");
            }

            @Override
            public void onError(int errCode, String errMsg, Object data) {
                LogUtils.e("推送注册失败，错误码" + errCode + "-" + errMsg);
            }
        });

    }

    public static final TIMPushListener pushListener = new TIMPushListener() {
        @Override
        public void onRecvPushMessage(TIMPushMessage message) {
            super.onRecvPushMessage(message);
            String ext = message.getExt();
            LogUtils.e("onRecvPushMessage" + ext);
            if (ObjectUtils.isNotEmpty(ext) && RoomDataManager.getInstance().isShowDanMu()) {
                DMBean dmBean = GsonUtils.fromJson(ext, DMBean.class);
                if (ObjectUtils.isNotEmpty(dmBean.getCmd())) {
                    dmBean.setType("1");
                    RoomWindowManager.getInstance(ActivityUtils.getTopActivity()).addDanmu(dmBean);
                }
            }
        }

        @Override
        public void onRevokePushMessage(String messageID) {
            super.onRevokePushMessage(messageID);
        }

        @Override
        public void onNotificationClicked(String ext) {
            super.onNotificationClicked(ext);
        }
    };

    public void removePushListener() {
        TIMPushManager.getInstance().removePushListener(pushListener);
    }

    /**
     * 拉取指定直播间最近一段时间的群聊天记录。
     * <p>
     * 进房时公屏只有公告，看不到刚才别人聊了什么。这里从 IM 漫游消息里取最近的
     * 群自定义消息，按时间过滤后交给调用方，用于补齐「进房前一分钟」的聊天记录。
     *
     * @param roomId     直播间 id
     * @param sinceMsAgo 只保留这个时间范围内（毫秒）的消息
     * @param callback   结果回调（主线程）
     */
    public void loadRecentGroupChatMsg(String roomId, long sinceMsAgo,
                                       final java.util.function.Consumer<java.util.List<CustomChatMsgBean.ChatMsgBean>> callback) {
        if (TextUtils.isEmpty(roomId) || callback == null) {
            return;
        }
        final long seconds = Math.max(1L, sinceMsAgo / 1000L);
        try {
            com.benben.network.ProRequest.get(com.blankj.utilcode.util.ActivityUtils.getTopActivity())
                    .addParam("directId", roomId)
                    .addParam("seconds", seconds)
                    .setUrl("direct/directSeeding/recentRoomChat")
                    .build()
                    .postAsync(new com.benben.network.noHttp.core.ICallback<java.util.List<String>>(false) {
                        @Override
                        public void onSuccess(java.util.List<String> response) {
                            java.util.List<CustomChatMsgBean.ChatMsgBean> result = new java.util.ArrayList<>();
                            if (response != null) {
                                for (String raw : response) {
                                    CustomChatMsgBean.ChatMsgBean bean = parseCachedChatMsg(raw);
                                    if (bean != null) {
                                        result.add(bean);
                                    }
                                }
                            }
                            new Handler(Looper.getMainLooper()).post(() -> callback.accept(result));
                        }

                        @Override
                        public void onFail(String code, String msg) {
                            LogUtils.e("IM_GROUP", "拉取最近公屏聊天失败 code=" + code + " msg=" + msg);
                            new Handler(Looper.getMainLooper()).post(() -> callback.accept(new java.util.ArrayList<>()));
                        }
                    });
        } catch (Exception error) {
            error.printStackTrace();
            callback.accept(new java.util.ArrayList<>());
        }
    }

    /**
     * 解析后端缓存的聊天条目 {"ts":123,"msg":{...}}。
     */
    private CustomChatMsgBean.ChatMsgBean parseCachedChatMsg(String raw) {
        try {
            if (TextUtils.isEmpty(raw)) {
                return null;
            }
            JSONObject wrapper = new JSONObject(raw);
            JSONObject msgObj = wrapper.optJSONObject("msg");
            if (msgObj == null) {
                return null;
            }
            return new Gson().fromJson(msgObj.toString(), CustomChatMsgBean.ChatMsgBean.class);
        } catch (Exception error) {
            return null;
        }
    }

    /**
     * 把刚发出去的公屏消息同步一份到后端，供其他用户进房回放最近一分钟的聊天。
     * 直播群（AVChatRoom）不支持漫游消息，只能靠这条链路补历史。
     */
    private void recordChatToServer(String roomId, String msgJson) {
        if (TextUtils.isEmpty(roomId) || TextUtils.isEmpty(msgJson)) {
            return;
        }
        try {
            com.benben.network.ProRequest.get(com.blankj.utilcode.util.ActivityUtils.getTopActivity())
                    .addParam("directId", roomId)
                    .addParam("msg", msgJson)
                    .setUrl("direct/directSeeding/recordRoomChat")
                    .build()
                    .postAsync(new com.benben.network.noHttp.core.ICallback<String>(false) {
                        @Override
                        public void onSuccess(String response) {
                        }

                        @Override
                        public void onFail(String code, String msg) {
                        }
                    });
        } catch (Exception error) {
            error.printStackTrace();
        }
    }

    private CustomChatMsgBean.ChatMsgBean parseGroupCustomChatMsg(V2TIMMessage msg) {
        try {
            if (msg.getElemType() != V2TIMMessage.V2TIM_ELEM_TYPE_CUSTOM || msg.getCustomElem() == null) {
                return null;
            }
            byte[] dataBytes = msg.getCustomElem().getData();
            if (dataBytes == null) {
                return null;
            }
            JSONObject message = new JSONObject(new String(dataBytes));
            if (!"CustomCmdMsg".equals(message.optString("cmd"))) {
                return null;
            }
            Object dataObj = message.opt("data");
            String data = (dataObj instanceof JSONObject) ? dataObj.toString() : message.optString("data", "");
            String cmd = JSONUtils.getNoteJson(data, "message_type");
            if (TextUtils.isEmpty(cmd)) {
                return null;
            }
            switch (cmd) {
                case CHAT_MSG:
                case CHAT_MSG_AT:
                case CHAT_MSG_IMG:
                case SEND_GIFT:
                case SEND_GIFT_PAOPAO:
                    return new Gson().fromJson(data, CustomChatMsgBean.ChatMsgBean.class);
                default:
                    return null;
            }
        } catch (Exception error) {
            error.printStackTrace();
            return null;
        }
    }
}
