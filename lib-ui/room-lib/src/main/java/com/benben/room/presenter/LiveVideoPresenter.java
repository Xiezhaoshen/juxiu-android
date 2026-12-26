package com.benben.room.presenter;

import android.app.Activity;
import android.content.Context;
import android.widget.PopupWindow;

import com.benben.adapter.ListBean;
import com.benben.bean.BannerItemBean;
import com.benben.bean.PatUserBean;
import com.benben.bean.RelationListBean;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.StartPatBean;
import com.benben.bean.UserDetailsBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.gift.GiftCategory;
import com.benben.frame.base.manager.AccountManger;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.bean.CloseLiveBean;
import com.benben.room.bean.FreeBlindDateCardBean;
import com.benben.room.bean.GameBannerBean;
import com.benben.room.bean.GameListBean;
import com.benben.room.bean.LotteryResultBean;
import com.benben.room.bean.NewTurntableListBean;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.PlanetStatusBean;
import com.benben.room.bean.RedPacketListBean;
import com.benben.room.bean.RedPacketResultBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.RoomGiftRecordsBean;
import com.benben.room.bean.RoomMusicListBean;
import com.benben.room.bean.RoomResultDetails;
import com.benben.room.bean.RoomStockListBean;
import com.benben.room.bean.TurntableListBean;
import com.benben.room.bean.TurntableLotteryListBean;
import com.benben.room.bean.TurntableRecordListBean;
import com.benben.room.bean.WishListBean;
import com.benben.room.pop.TurntablePop;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.RoomGameDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.qcloud.tuicore.util.ToastUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Map;

public class LiveVideoPresenter {

    private Context context;
    private ILiveVideoView mView;

    public LiveVideoPresenter(Context context, ILiveVideoView liveVideoView) {
        this.context = context;
        this.mView = liveVideoView;
    }

    /**
     * 进房/切房请求宿主：优先用本页 Activity，避免切房时 getTopActivity 仍是旧页，
     * AutoDispose 随旧页 destroy 把麦位等请求取消导致「页面不刷新」。
     */
    private Activity requestHost() {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                return activity;
            }
        }
        return ActivityUtils.getTopActivity();
    }

    /**
     * 主播关闭语聊房
     *
     * @param directSeedingId 房间id
     */
    public void closeLive(String directSeedingId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_CLOSE))
                .addParam("directSeedingId", directSeedingId)
                .build().postAsync(new ICallback<CloseLiveBean>(true, false) {
                    @Override
                    public void onSuccess(CloseLiveBean response) {
                        mView.closeLive(response, directSeedingId);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.closeLive(null, directSeedingId);
                    }
                });

    }

    /**
     * 常用语列表
     */
    public void getStockList() {
        ProRequest.get(requestHost()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_STOCK_WORD_LIST))
                .build().getAsync(new ICallback<List<RoomStockListBean>>(false) {
                    @Override
                    public void onSuccess(List<RoomStockListBean> response) {
                        mView.getRoomStockWordSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 删除常用语
     *
     * @param stockId
     * @param item
     */
    public void deleteStock(String stockId, RoomStockListBean item) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("stockId", stockId)
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_DELETE_STOCK))
                .build().postAsync(new ICallback<List<RoomStockListBean>>(true) {
                    @Override
                    public void onSuccess(List<RoomStockListBean> response) {
                        mView.deleteStockSuccess(item);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 添加常用语
     *
     * @param word
     */
    public void addStock(String word) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("word", word)
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ADD_STOCK))
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        mView.addStockSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void updateStock(String stockId, String word, RoomStockListBean item) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("stockId", stockId)
                .addParam("word", word)
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_EDIT_STOCK))
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        mView.updateStockSuccess(item);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    /**
     * 退出房间
     *
     * @param id
     */
    public void exitLive(String id) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_EXIT))
                .addParam("directSeedingId", id)
                .build().postAsync(new ICallback<CloseLiveBean>(true) {
                    @Override
                    public void onSuccess(CloseLiveBean response) {
                        mView.exitLiveSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.exitLiveSuccess();
                    }

                });
    }

    /**
     * 打开关闭麦克风
     */
    public void userMicrophone() {
        RoomSeatBean myRoomSeatBean = RoomDataManager.getInstance().getMyRoomSeatBean();
        if (myRoomSeatBean == null) {
            // 单人直播主播无麦位：本地切换，对称摄像
            if (RoomDataManager.getInstance().isSingleLiveRoomHost()) {
                RoomDataManager.getInstance().toggleSelfMicAsLiveHost();
            }
            return;
        }
        // 被管理端禁麦后禁止本人自行开麦，须等管理端取消禁麦
        if (RoomDataManager.getInstance().isMicBannedSelf()) {
            ToastUtils.showShort("您已被禁麦，暂时无法开启麦克风");
            return;
        }
        String wheatId = myRoomSeatBean.getId();
        RoomDataManager.getInstance().markSelfMicTogglePending();
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USER_CLOSED_MICROPHONE))
                .addParam("wheatId", wheatId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        mView.userMicrophoneSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        RoomDataManager.getInstance().clearSelfMicTogglePending();
                    }
                });
    }

    public void getRoomGiftRecords() {
        ProRequest.get(requestHost())
                .addParam("pageNum", 1)
                .addParam("pageSize", 10)
                .addParam("directSeedingId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_SEND_GIFT_RECORDS_LIST)
                .build().postAsync(new ICallback<ListBean<RoomGiftRecordsBean>>(false) {
                    @Override
                    public void onSuccess(ListBean<RoomGiftRecordsBean> response) {
                        List<RoomGiftRecordsBean> records = response.getRows();
                        if (records == null) {
                            records = new ArrayList<>();
                        }
                        if (!records.isEmpty()) {
                            RoomGiftRecordsBean roomGiftRecordsBean = records.get(0);
                            mView.getRoomGiftRecordsSuccess(roomGiftRecordsBean);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void clearAllWheatValue() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directSeedingId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_CLEAR_ALL_GIFT_NUM)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("清除成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getPlayDetail() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_DETAIL_PLAY)
                .build()
                .getAsync(new ICallback<RoomMusicListBean>(false) {
                    @Override
                    public void onSuccess(RoomMusicListBean response) {
                        RoomDataManager.getInstance().setMusicBean(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void getAgreementConfig(String configGroup, String configName) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GET_AGREEMENT))
                .addParam("configName", configName)
                .addParam("configGroup", configGroup)
                .build().getAsync(new ICallback<ConfigByGroupBean>() {
                    @Override
                    public void onSuccess(ConfigByGroupBean response) {
                        mView.getAgreementConfigSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }

    public void toRegular() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_ROOM_TO_REGULAR)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("操作成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void toPat() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_ROOM_TO_PAT)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("操作成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    //设置管理员
    public void setManager(String userId, String roomId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_SET_MANAGER))
                .addParam("directId", roomId)
                .addParam("othUserId", userId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        mView.setManagerSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });

    }

    //取消管理员
    public void cancelManager(String userId, String roomId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_CANCEL_MANAGER))
                .addParam("directId", roomId)
                .addParam("othUserId", userId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        mView.cancelManagerSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    //踢人
    public void KickOutUser(String userId, String roomId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_KICK_OUT))
                .addParam("directId", roomId)
                .addParam("outUserId", userId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        mView.KickOutUserSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    //禁言 	0-禁言 1-解除禁言
    public void muteUser(String userId, String roomId, int type) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_MUTE))
                .addParam("directSeedingId", roomId)
                .addParam("outUserId", userId)
                .addParam("type", type)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        mView.muteUserSuccess(type);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void addAttention(String userId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.URL_ADD_ATTENTION)
                .addParam("followUserId", userId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
                        String roomDetailsUserId = roomDetails.getUserId();
                        if (userId.equals(roomDetailsUserId)) {
                            RoomDataManager.getInstance().setAttention(1);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void cancelAttention(String userId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_CANCEL_ATTENTION)
                .addParam("followUserId", userId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
                        String roomDetailsUserId = roomDetails.getUserId();
                        if (userId.equals(roomDetailsUserId)) {
                            RoomDataManager.getInstance().setAttention(0);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void addAttention(String userId, String roomId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ADD_ATTENTION))
                .addParam("followUserId", userId)
                .addParam("directId", roomId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        mView.addAttentionSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }


    /**
     * 房间麦位
     *
     * @param id
     */
    public void getRoomSeatList(String id) {
        final String requestRoomId = id;
        ProRequest.get(requestHost()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_SEAT_LIST))
                .addParam("directId", id)
                .build().postAsync(new ICallback<List<RoomSeatBean>>(false) {
                    @Override
                    public void onSuccess(List<RoomSeatBean> list) {
                        // 快速连切时丢弃旧房回调，避免麦位串房
                        RoomDetailsBean current = RoomDataManager.getInstance().getRoomDetails();
                        if (current == null || ObjectUtils.isEmpty(requestRoomId)
                                || !requestRoomId.equals(current.getId())) {
                            return;
                        }
                        if (list == null) {
                            list = new ArrayList<>();
                        }
                        mView.setRoomSeatList(list);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getGameWheatList() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GAME_WHEAT))
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .build().getAsync(new ICallback<List<RoomSeatBean>>(false) {
                    @Override
                    public void onSuccess(List<RoomSeatBean> list) {
                        if (list == null) {
                            list = new ArrayList<>();
                        }
                        RoomDataManager.getInstance().setGameWheatData(list, true);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 游戏内上麦
     */
    public void upGameWheat(String barleyNum) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_UP_GAME_WHEAT))
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("barleyNum", barleyNum)
                .build().getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object object) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 游戏内上麦
     */
    public void downGameWheat(String barleyNum, String userId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_DOWN_GAME_WHEAT))
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("barleyNum", barleyNum)
                .build().getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object object) {
                        mView.downGameWheatSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void openGameMic(String barleyNum) {
        // 被管理端禁麦后禁止本人自行开麦，须等管理端取消禁麦
        if (RoomDataManager.getInstance().isMicBannedSelf()) {
            ToastUtils.showShort("您已被禁麦，暂时无法开启麦克风");
            return;
        }
        RoomDataManager.getInstance().markSelfMicTogglePending();
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_OPEN_GAME_WHEAT))
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("barleyNum", barleyNum)
                .build().getAsync(new ICallback<Object>(false) {
                    @Override
                    public void onSuccess(Object object) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        RoomDataManager.getInstance().clearSelfMicTogglePending();
                    }
                });
    }

    public void closeGameMic(String barleyNum) {
        RoomDataManager.getInstance().markSelfMicTogglePending();
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_SHUT_GAME_WHEAT))
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("barleyNum", barleyNum)
                .build().getAsync(new ICallback<Object>(false) {
                    @Override
                    public void onSuccess(Object object) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        RoomDataManager.getInstance().clearSelfMicTogglePending();
                    }
                });

    }

    /**
     * 解，封麦位
     *
     * @param wheatId
     */
    public void closedWheat(String wheatId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CLOSE_SEAT))
                .addParam("wheatId", wheatId)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object data) {
                        ToastUtils.showShort("操作成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void clearUserGiftNum(String userId) {
        String directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CLEAR_USER_GIFT_NUM))
                .addParam("directSeedingId", directSeedingId)
                .addParam("toUserId", userId)
                .setLoading(true)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("操作成功");

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void overGame() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GAME_OVER))
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtil.toastShortMessage("操作成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void applyUpWheat(String id, int position) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("directId", id);
        if (position != -1) {
            map.put("barleyNum", position);
        }
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_APPLY_SEAT))
                .addParams(map)
                .setLoading(true)
                .build().postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String list) {
                        ToastUtil.toastShortMessage("操作成功");
                        mView.applyUpWheatSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getRedPacketList(String id) {
        getRedPacketList(id, false);
    }

    /**
     * 获取直播间红包列表
     *
     * @param id
     * @param isOpen 是否打开红包弹窗
     */
    public void getRedPacketList(String id, boolean isOpen) {
        ProRequest.get(requestHost()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_RED_PACKET_LIST))
                .addParam("directId", id)
                .setLoading(false)
                .build().getAsync(new ICallback<List<RedPacketListBean>>(false) {
                    @Override
                    public void onSuccess(List<RedPacketListBean> list) {
                        if (ObjectUtils.isNotEmpty(list)) {
                            for (RedPacketListBean redPacketListBean : list) {
                                redPacketListBean.setCountdownTime(redPacketListBean.getStartTime() - redPacketListBean.getCurrentTime());
                                redPacketListBean.setRemainingTime(redPacketListBean.getStartTime() - redPacketListBean.getCurrentTime());
                            }
                        }
                        mView.setRedPacketList(list, isOpen);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 主播发红包
     *
     * @param popupWindow
     * @param id
     * @param amount
     * @param peopleNum
     * @param type
     * @param command
     * @param countdown
     * @param exclusiveUserId
     */
    public void sendRedPacket(PopupWindow popupWindow, String id, String amount, String peopleNum, String type, String command, String countdown, String exclusiveUserId) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", id);
        params.put("integralNum", amount);
        params.put("quantity", peopleNum);
        params.put("participation", type);
        params.put("command", command);
        params.put("countDown", countdown);
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_SEND_RED_PACKET))
                .addParams(params)
                .setLoading(true)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object list) {
                        popupWindow.dismiss();
                        ToastUtils.showShort("发送成功");
                        mView.sendRedPacketSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    /**
     * 抢红包结果
     *
     * @param item
     */
    public void getRedPacket(RedPacketListBean item) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_RED_PACKET_GET))
                .addParam("redEnvelopeId", item.getId())
                .setLoading(true)
                .build().getAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        mView.getRedPacketSuccess(response, item);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    /**
     * 红包领取记录列表
     *
     * @param id
     * @param pageNum
     */
    public void getRedPacketResult(String id, int pageNum) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_ROOM_GET_LIST)
                .addParam("envelopeId", id)
                .setLoading(true)
                .build().getAsync(new ICallback<RedPacketResultBean>() {
                    @Override
                    public void onSuccess(RedPacketResultBean response) {
                        List<RedPacketResultBean.DirectRedEnvelopeListDTO> directRedEnvelopeList = response.getDirectRedEnvelopeList();
                        if (directRedEnvelopeList == null) {
                            directRedEnvelopeList = new ArrayList<>();
                        }
                        mView.getRedPacketResultSuccess(id, directRedEnvelopeList);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mView.getRedPacketResultError();
                    }
                });

    }

    public void sendTrumpetMsg(String text) {
        String directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_SEND_TRUMPET_MSG))
                .addParam("directSeedingId", directSeedingId)
                .addParam("data", text)
                .setLoading(true)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("发送成功");

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }


    /**
     * 连抽次数列表
     *
     * @param turntableListBean
     */
    public void getLotteryCount(TurntableListBean turntableListBean) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GOLD_COUNT_LIST))
                .setLoading(true)
                .build().getAsync(new ICallback<List<TurntableLotteryListBean>>() {
                    @Override
                    public void onSuccess(List<TurntableLotteryListBean> response) {
                        mView.getTurnplateSuccess(turntableListBean, response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getUserInfo(String toUserId) {
        Map<String, Object> params = new HashMap<>();
        params.put("toUserId", toUserId);
        params.put("directId", RoomDataManager.getInstance().getRoomDetails().getId());
        ProRequest.get(ActivityUtils.getTopActivity()).addParams(params).setUrl(BaseRequestApi.URL_INDIVIDUALCENTER_PERSONALCENTER).build().getAsync(new ICallback<UserDetailsBean>() {
            @Override
            public void onSuccess(UserDetailsBean bean) {
                mView.getUserInfoSuccess(bean);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    /**
     * 主播管理员上麦
     *
     * @param directId
     * @param seatNum
     */
    public void houseSeat(String directId, int seatNum) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", directId);
        if (seatNum >= 0) {
            params.put("seatNum", seatNum);
        }
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_HOUSE_SEAT))
                .addParams(params)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 奖品-是否开启大转盘相关
     */
    public void getTurnplate() {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_GET_TURNPLATE))
                .setLoading(true)
                .build().getAsync(new ICallback<TurntableListBean>() {
                    @Override
                    public void onSuccess(TurntableListBean response) {
                        getLotteryCount(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getTurnplateData() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_ROOM_GET_TURNPLATE_NEW)
                .build().getAsync(new ICallback<List<NewTurntableListBean>>() {
                    @Override
                    public void onSuccess(List<NewTurntableListBean> response) {
                        mView.getNewTurnplateSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    /**
     * 获取心愿单礼物
     *
     * @param roomId
     */
    public void getWishList(String roomId) {
        ProRequest.get(requestHost()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_WISH_LIST))
                .addParam("directSeedingId", roomId)
                .build().postAsync(new ICallback<ListBean<WishListBean>>(false) {
                    @Override
                    public void onSuccess(ListBean<WishListBean> response) {
                        List<WishListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        mView.getWishListSuccess(rows);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    /**
     * 申请上麦
     *
     * @param directId
     */
    public void userSeat(String directId, int barleyNum) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", directId);
        if (barleyNum > -1) {
            params.put("barleyNum", barleyNum);
        }
        RoomDataManager.getInstance().syncApplyWheatStatus(true);
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USER_SEAT))
                .addParams(params)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("已发送申请");
                        mView.userSeatSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        RoomDataManager.getInstance().syncApplyWheatStatus(false);
                    }
                });
    }

    /**
     * 切换麦位
     */
    public void updateWheat(int barleyNum) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", RoomDataManager.getInstance().getRoomDetails().getId());
        params.put("seatNum", barleyNum);
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_UPDATE_WHEAT))
                .addParams(params)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("操作成功");

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    /**
     * 取消上麦申请
     *
     * @param directId
     */
    public void cancelUserSeat(String directId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.URL_CANCEL_USER_SEAT)
                .addParam("directId", directId)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("已取消申请");
                        mView.cancelUserSeatSuccess();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    /**
     * 下麦
     *
     * @param directId
     * @param userId
     * @param type     0:主动下麦,1:被动下麦
     */
    public void initiativeSeat(String userId, String directId, int type) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USER_WHEAT_DOWN)
                .addParam("directId", directId)
                .addParam("othUserId", userId)
                .addParam("type", type)
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void emceeDown() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_EMCEE_DOWN)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void getConfigValueRequest(String configGroup, String configKey) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                .addParam("configGroup", configGroup).addParam("configName", configKey)
                .build()
                .getAsync(new ICallback<ConfigValueBean>(false, false) {
                    @Override
                    public void onSuccess(ConfigValueBean response) {
                        if (response != null) {
                            String configValue = response.getConfigValue();
                            if (ObjectUtils.isNotEmpty(configValue)) {
                                mView.getConfigSuccess(configGroup, configKey, configValue);
                            }
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void startGame() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("trigonalGameId", RoomGameDataManager.getInstance().getGameId())
                .setUrl(BaseRequestApi.URL_START_GAME)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void stopGame() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_STOP_GAME)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    /**
     * 邀请PK
     *
     * @param toDirectId
     * @param status     状态（1.同意 2.拒绝）
     */
    public void auditRoomPK(String toDirectId, int status) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_INVITE_PK_AUDIT))
                .addParam("directId", toDirectId)
                .addParam("invitedDirectId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("status", status)
                .build().postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort(status == 1 ? "已同意邀请,请等待对方开始PK" : "已拒绝邀请");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    /**
     * 取消pk邀请
     *
     * @param invitedDirectId
     */
    public void cancelInvite(String invitedDirectId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("invitedDirectId", invitedDirectId)
                .setUrl(BaseRequestApi.URL_PK_CANCEL_INVITE)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("已取消PK");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 礼物列表
     *
     * @param type （0.无，1.普通礼物，3.贵族礼物，4.挚友礼物，5.结婚房专属礼物）
     */
    public void getGiftList(String type, UserDetailsBean userDetailsBean) {
        List<RoomSeatBean> roomSeatBeans;
        if (ObjectUtils.isEmpty(RoomDataManager.getInstance().getRoomDetails().getTrigonalGameId())) {
            roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
        } else {
            roomSeatBeans = RoomDataManager.getInstance().getGameSeatBeans();
        }
        List<RoomSeatBean> roomSeatBeanList = new ArrayList<>();
        if (ObjectUtils.isNotEmpty(userDetailsBean)) {
            if (isOpponentPkUser(userDetailsBean.getId())) {
                ToastUtils.showShort("PK中不可给对方送礼");
                return;
            }
            RoomSeatBean roomSeatBean = new RoomSeatBean();
            roomSeatBean.setAvatar(userDetailsBean.getAvatar());
            roomSeatBean.setUserId(userDetailsBean.getId());
            roomSeatBean.setNickname(userDetailsBean.getNickname());
            roomSeatBeanList.add(roomSeatBean);
        } else {
            for (RoomSeatBean roomSeatBean : roomSeatBeans) {
                String id = roomSeatBean.getUserId();
                if (ObjectUtils.isNotEmpty(id) && !AccountManger.getInstance().getUserInfo().getUserId().equals(id)) {
                    roomSeatBean.setSelect(false);
                    roomSeatBean.setRoomFriendStatusBean(null);
                    roomSeatBeanList.add(roomSeatBean);
                }
            }
            appendRoomGiftUsers(roomSeatBeanList);
        }
        getGiftList(type, roomSeatBeanList);
    }

    private void appendRoomGiftUsers(List<RoomSeatBean> roomSeatBeanList) {
        String selfId = AccountManger.getInstance().getUserInfo().getUserId();
        Set<String> existIds = new HashSet<>();
        for (RoomSeatBean seat : roomSeatBeanList) {
            if (ObjectUtils.isNotEmpty(seat.getUserId())) {
                existIds.add(seat.getUserId());
            }
        }
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        String hostId = roomDetails.getUserId();
        // 单人直播房主播不在麦位中，PK 结束清空 pkInfoBean 后仍需保留房主播。
        if (ObjectUtils.isNotEmpty(hostId) && !hostId.equals(selfId) && existIds.add(hostId)) {
            RoomSeatBean host = new RoomSeatBean();
            host.setUserId(hostId);
            host.setAvatar(roomDetails.getUserAvatar());
            host.setNickname(roomDetails.getUserName());
            host.setSelect(false);
            host.setRoomFriendStatusBean(null);
            roomSeatBeanList.add(host);
        }
        // PK 收礼人仅本房成员；禁止把对方房主/对端阵容塞进礼物面板。
        PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
        if (pkInfoBean == null || ObjectUtils.isEmpty(pkInfoBean.getDirectPkUserList())) {
            return;
        }
        String roomId = roomDetails.getId();
        for (PkInfoBean.DirectPkUserListDTO pkUser : pkInfoBean.getDirectPkUserList()) {
            if (pkUser == null) {
                continue;
            }
            if (ObjectUtils.isEmpty(roomId) || !roomId.equals(pkUser.getDirectId())) {
                continue;
            }
            String uid = pkUser.getUserId();
            if (ObjectUtils.isEmpty(uid) || uid.equals(selfId) || existIds.contains(uid)) {
                continue;
            }
            RoomSeatBean seat = new RoomSeatBean();
            seat.setUserId(uid);
            seat.setAvatar(pkUser.getUserAvatar());
            seat.setNickname(pkUser.getUserName());
            seat.setSelect(false);
            seat.setRoomFriendStatusBean(null);
            roomSeatBeanList.add(seat);
            existIds.add(uid);
        }
    }

    /** PK 中目标是否为对端房间成员（不可作为本房礼物接收人）。 */
    private boolean isOpponentPkUser(String userId) {
        if (ObjectUtils.isEmpty(userId)) {
            return false;
        }
        PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
        if (pkInfoBean == null || ObjectUtils.isEmpty(pkInfoBean.getDirectPkUserList())) {
            return false;
        }
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails == null || ObjectUtils.isEmpty(roomDetails.getId())) {
            return false;
        }
        String roomId = roomDetails.getId();
        for (PkInfoBean.DirectPkUserListDTO pkUser : pkInfoBean.getDirectPkUserList()) {
            if (pkUser == null || !userId.equals(pkUser.getUserId())) {
                continue;
            }
            return !roomId.equals(pkUser.getDirectId());
        }
        return false;
    }

    public void getGiftList(String type, List<RoomSeatBean> roomSeatBeanList) {
        String directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_GIFT_LIST))
                .addParam("directSeedingId", directSeedingId)
                .addParam("giftType", type)
                .setLoading(true)
                .build().postAsync(true, new ICallback<ListBean<GiftCategory.GiftItem>>() {

                    @Override
                    public void onSuccess(ListBean<GiftCategory.GiftItem> response) {
                        List<GiftCategory.GiftItem> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        mView.onGiftInfoSuccess(rows, roomSeatBeanList);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void auditRoomAgainPK(String directId, String toDirectId, int status, String pkId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.AGAIN_INVITE_PK))
                .addParam("directId", directId)
                .addParam("invitedDirectId", toDirectId)
                .addParam("status", status)
                .addParam("pkId", pkId)
                .build().postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("操作成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void getPkInfo() {

        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.URL_PK_INFO)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .build().postAsync(new ICallback<PkInfoBean>(false, false) {
                    @Override
                    public void onSuccess(PkInfoBean response) {
                        mView.getPkInfoSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    /**
     * 亮灯 - 关灯
     *
     * @param wheatId
     */
    public void onLightsChanged(String wheatId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_LIGHT_LAMP))
                .addParam("wheatId", wheatId)
                .build().postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void stopPat() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_ROOM_PAT_STOP)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("操作成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getPatDetails() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_PAT_DETAIL)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .build()
                .postAsync(new ICallback<StartPatBean.PatDetailDTO>(false, false) {
                    @Override
                    public void onSuccess(StartPatBean.PatDetailDTO response) {
                        if (response != null) {
                            getPatUserList(response);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void getPatUserList(StartPatBean.PatDetailDTO patDetailDTO) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", 1)
                .addParam("pageSize", 10)
                .addParam("patApplyId", patDetailDTO.getId())
                .setUrl(BaseRequestApi.URL_PAT_USER_LIST)
                .build()
                .postAsync(new ICallback<ListBean<PatUserBean>>(false, false) {
                    @Override
                    public void onSuccess(ListBean<PatUserBean> response) {
                        List<PatUserBean> rows = response.getRows();
                        if (ObjectUtils.isNotEmpty(rows)) {
                            List<PatUserBean> patUserBeans = rows.subList(0, Math.min(rows.size(), 2));
                            patDetailDTO.setPatUserBeans(patUserBeans);
                        }
                        RoomDataManager.getInstance().setPatDetails(patDetailDTO);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void getRadio(int barleyNum, String wheatId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("barleyNum", barleyNum)
                .addParam("wheatId", wheatId)
                .setUrl(BaseRequestApi.URL_USER_RADIO_INFO)
                .build()
                .postAsync(new ICallback<Map<String, String>>() {
                    @Override
                    public void onSuccess(Map<String, String> response) {
                        if (response != null) {
                            String wheatDuration = response.get("wheatDuration");//购买时长
                            String wheatPrice = response.get("wheatPrice");//价格
                            mView.getRadioSuccess(barleyNum, wheatId, wheatPrice, wheatDuration);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public void buyWheat(String wheatId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("wheatId", wheatId)
                .addParam("directSeedingId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_USER_RADIO_BUY_WHEAT)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("购买成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void startHeartConnect(String opType, String status) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("opType", opType)
                .addParam("roomId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("status", status)
                .setUrl(BaseRequestApi.URL_START_HEART_CONNECT)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void queryDirectOtherInfo(int stage) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_QUERY_DIRECT_INFO)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .build()
                .postAsync(new ICallback<PlanetStatusBean>(false, false) {
                    @Override
                    public void onSuccess(PlanetStatusBean response) {
                        response.setStage(stage);
                        RoomDataManager.getInstance().changePlanetState(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 关系列表
     */
    public void getRelationList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("type", 3)
                .setUrl(BaseRequestApi.URL_RELATION_LIST)
                .build()
                .getAsync(new ICallback<List<RelationListBean>>() {
                    @Override
                    public void onSuccess(List<RelationListBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        mView.getRelationListSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void handFail() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("roomId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_HEART_FAIL)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 游戏列表
     */
    public void getRoomGameList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_ROOM_GAME_LIST)
                .build()
                .getAsync(new ICallback<List<GameListBean>>() {
                    @Override
                    public void onSuccess(List<GameListBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        mView.getGameListSuccess(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 是否显示大转盘
     */
    public void isShowZp() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_IS_SHOW_GAME)
                .build()
                .getAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        RoomDataManager.getInstance().setShowTurntable("1".equals(response));
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    public void getGameBannerList() {
        ProRequest.get(requestHost())
                .setUrl(BaseRequestApi.URL_RIGHT_GAME_LIST)
                .build()
                .getAsync(new ICallback<List<GameBannerBean>>() {

                    @Override
                    public void onSuccess(List<GameBannerBean> response) {
                        RoomDataManager.getInstance().showGameBanner(response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public void closedCamera(String wheatId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("wheatId", wheatId)
                .setUrl(BaseRequestApi.URL_ROOM_CLOSED_CAMERA)
                .build()
                .postAsync(new ICallback<Object>() {

                    @Override
                    public void onSuccess(Object response) {
                        // 单人直播常无 OPEN/CLOSE_CAMERA IM，HTTP 成功即本地落态
                        RoomDataManager.getInstance().applyCameraAfterHttp();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        RoomDataManager.getInstance().clearPendingCameraToggle();
                        if (ObjectUtils.isNotEmpty(errorMsg)) {
                            ToastUtils.showShort(errorMsg);
                        }
                    }
                });
    }

    public interface ILiveVideoView {

        //关闭直播
        default void closeLive(CloseLiveBean response, String directSeedingId) {
        }

        //退出直播
        default void exitLiveSuccess() {
        }

        //结束后获取的房间结果
        default void roomDetailsResult(RoomResultDetails roomResultDetails) {
        }

        //设置管理员
        default void setManagerSuccess() {
        }

        //取消管理员
        default void cancelManagerSuccess() {
        }

        //踢人
        default void KickOutUserSuccess() {
        }

        default void addAttentionSuccess() {
        }

        default void cancelAttentionSuccess() {
        }

        default void muteUserSuccess(int type) {
        }

        default void addBlackSuccess(int type) {
        }

        default void setRoomSeatList(List<RoomSeatBean> list) {
        }

        //设置红包列表
        default void setRedPacketList(List<RedPacketListBean> list, boolean isOpen) {
        }

        default void sendRedPacketSuccess() {
        }

        default void getRedPacketSuccess(String response, RedPacketListBean item) {
        }

        default void getRedPacketResultSuccess(String id, List<RedPacketResultBean.DirectRedEnvelopeListDTO> data) {
        }

        default void getRedPacketResultError() {
        }

        default void setBannerList(List<BannerItemBean> list) {
        }

        default void getTurnplateSuccess(TurntableListBean data, List<TurntableLotteryListBean> response) {
        }

        default void getNewTurnplateSuccess(List<NewTurntableListBean> data) {
        }

        default void lotteryResultSuccess(TurntablePop turntablePop, List<LotteryResultBean> data) {
        }

        default void getTurntableRecordSuccess(int pageNum, List<TurntableRecordListBean> data) {
        }

        default void getMyBalanceSuccess(String data) {
        }

        default void getTipsSuccess(String tips) {
        }

        default void getRoomDetailsSuccess(RoomDetailsBean data) {
        }

        default void getRoomDetailsError(String roomId) {
        }

        default void getWishListSuccess(List<WishListBean> data) {
        }

        default void getPkInfoSuccess(PkInfoBean response) {
        }

        default void setRoomSettingsSuccess(Map<String, Object> map, int position, String key) {
        }

        default void getFreeBlindDateCardNum(FreeBlindDateCardBean response, boolean isShowToast) {
        }

        ;

        default void getMySaleStatusSuccess(String response) {
        }

        ;

        default void applyUpWheatSuccess() {
        }

        default void upWheatIsRosePaySuccess(boolean isRosePay, String payRoseNum, String mRoomId, int position, String directTypeId, boolean isInvite) {
        }

        default void getHideRoomStatus(int isShowHideRoom, int isShowExclusiveRoom) {
        }

        default void toBeExclusiveSuccess(int type) {
        }

        default void cancelRandomPkSuccess() {
        }

        default void getRoomStockWordSuccess(List<RoomStockListBean> data) {

        }

        default void deleteStockSuccess(RoomStockListBean item) {

        }

        default void addStockSuccess() {

        }

        default void updateStockSuccess(RoomStockListBean item) {

        }

        default void getUserInfoSuccess(UserDetailsBean bean) {

        }

        default void userSeatSuccess() {
        }

        default void cancelUserSeatSuccess() {

        }

        default void userMicrophoneSuccess() {

        }

        default void onGiftInfoSuccess(List<GiftCategory.GiftItem> response, List<RoomSeatBean> roomSeatBeanList) {

        }

        default void getRoomGiftRecordsSuccess(RoomGiftRecordsBean data) {

        }

        default void getConfigSuccess(String group, String name, String value) {

        }

        default void startGameSuccess(String userId, String gameId) {

        }

        default void downGameWheatSuccess() {
        }

        default void getAgreementConfigSuccess(ConfigByGroupBean response) {

        }

        default void getRadioSuccess(int barleyNum, String wheatId, String wheatPrice, String wheatDuration) {

        }

        default void getRelationListSuccess(List<RelationListBean> data) {

        }

        default void getGameListSuccess(List<GameListBean> response) {

        }
    }
}
