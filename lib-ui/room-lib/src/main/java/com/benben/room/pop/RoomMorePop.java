package com.benben.room.pop;

import static com.benben.frame.base.app.BaseRequestApi.URL_TO_DET;
import static com.benben.frame.base.app.BaseRequestApi.URL_TO_KTV;

import android.content.Context;
import android.os.Bundle;
import android.widget.PopupWindow;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.activity.AdminManagerActivity;
import com.benben.room.activity.ChangeRoomActivity;
import com.benben.room.activity.ManagerRoomActivity;
import com.benben.room.activity.PlanetRelationListActivity;
import com.benben.room.adapter.SettingMoreAdapter;
import com.benben.room.bean.GameListBean;
import com.benben.room.bean.SettingItemBean;
import com.benben.room.databinding.PopAnchorChatMoreBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.RoomGameDataManager;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.interfaces.SimpleCallback;

import java.util.ArrayList;
import java.util.List;

/**
 * 房间更多设置弹窗
 */
public class RoomMorePop extends BottomPopupView {

    private final OnMoreSettingListener onMoreSettingListener;
    private com.benben.room.databinding.PopAnchorChatMoreBinding mBinding;

    public RoomMorePop(@NonNull Context context, OnMoreSettingListener onMoreSettingListener) {
        super(context);
        this.onMoreSettingListener = onMoreSettingListener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_anchor_chat_more;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopAnchorChatMoreBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        initAdapter();
    }

    private void initAdapter() {
        mBinding.rvTools.setLayoutManager(new GridLayoutManager(getContext(), 5));
        mBinding.rvTools.addItemDecoration(new EqualSpacingItemDecoration(5, 10, true));
        SettingMoreAdapter settingMoreAdapter = new SettingMoreAdapter(RoomDataManager.getInstance().getRoomDetails().getUserIdentity(),
                RoomDataManager.getInstance().getRoomDetails().getDirectType());
        mBinding.rvTools.setAdapter(settingMoreAdapter);
        settingMoreAdapter.setOnItemClickListener((adapter, view, position) -> {
            SettingItemBean item = settingMoreAdapter.getItem(position);
            int id = item.getId();
            switch (id) {
                case 1://房间管理
                    ManagerRoomActivity.start(view.getContext());
                    break;
                case 2://心愿单
                    if (ObjectUtils.isNotEmpty(RoomGameDataManager.getInstance().getGameId())) {
                        ToastUtils.showShort("正在游戏中，暂不能使用该功能");
                        return;
                    }
                    WishPop wishPop = new WishPop(getContext());
                    new XPopup.Builder(getContext()).asCustom(wishPop).show();
                    break;
                case 3://发红包
                    if (ObjectUtils.isNotEmpty(RoomGameDataManager.getInstance().getGameId())) {
                        ToastUtils.showShort("正在游戏中，暂不能使用该功能");
                        return;
                    }
                    SendRedPacketPop pop = new SendRedPacketPop(ActivityUtils.getTopActivity());
                    pop.setOnSendRedPacketListener(onMoreSettingListener::onSendRedPacket);
                    pop.show();
                    dismiss();
                    break;
                case 4://转盘
                    if (onMoreSettingListener != null) {
                        onMoreSettingListener.onGetLotteryCount();
                    }
                    break;
                case 5://管理员
                    ActivityUtils.startActivity(AdminManagerActivity.class);
                    break;
                case 6://房间弹幕
                    RoomDataManager.getInstance().setShowDanMu(!RoomDataManager.getInstance().isShowDanMu());
                    item.setSelected(RoomDataManager.getInstance().isShowDanMu());
                    settingMoreAdapter.setItemStatus(6, RoomDataManager.getInstance().isShowDanMu());
                    break;
                case 7://发起pk
                    if (RoomDataManager.getInstance().isPKMode()) {
                        ToastUtils.showShort("正在PK中");
                        return;
                    }
                    if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 2) {
                        // 音频单人直播直接邀请另一位主播进行 1 对 1 跨房 PK。
                        InviteRoomPkPop roomPkPop = new InviteRoomPkPop(getContext(), null, 1);
                        new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(roomPkPop).show();
                    } else {
                        InvitePkPop invitePkPop = new InvitePkPop(getContext());
                        new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(invitePkPop).show();
                    }
                    dismiss();
                    break;
                case 8://游戏
                    getRoomGameList();
                    break;
                case 9://节目单
                    ProgramListPop programListPop = new ProgramListPop(getContext(), AccountManger.getInstance().getUserId());
                    new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(programListPop).show();
                    break;
                case 10://歌单
                    ProgramListPop songListPop = new ProgramListPop(getContext(),AccountManger.getInstance().getUserId());
                    new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(songListPop).show();
                    break;
                case 11://一键清屏
                    clearMessage();
                    break;
                case 12://分享房间
                    ARouter.getInstance().build(RoutePathCommon.ACTIVITY_SHARE_ACTIVITY)
                            .navigation();
                    break;
                case 13://举报
                    Bundle bundle1 = new Bundle();
                    bundle1.putInt("type", 3);
                    bundle1.putString("userID", "");
                    bundle1.putString("ID", RoomDataManager.getInstance().getRoomDetails().getId());
                    ARouter.getInstance().build(RoutePathCommon.ACTIVITY_REPORT)
                            .with(bundle1)
                            .navigation();
                    break;
                case 14://转拍卖房
                    if (ObjectUtils.isNotEmpty(RoomGameDataManager.getInstance().getGameId())) {
                        ToastUtils.showShort("正在游戏中，暂不能使用该功能");
                        return;
                    }
                    if (onMoreSettingListener != null) {
                        onMoreSettingListener.switchAuctionRoom();
                        dismiss();
                    }
                    break;
                case 15://转换房间类型
                    if (ObjectUtils.isNotEmpty(RoomGameDataManager.getInstance().getGameId())) {
                        ToastUtils.showShort("正在游戏中，暂不能使用该功能");
                        return;
                    }
                    ActivityUtils.startActivity(ChangeRoomActivity.class);
                    dismiss();
                    break;
                case 16://礼物特效开关
                    RoomDataManager.getInstance().setOpenGiftEffect(!RoomDataManager.getInstance().isOpenGiftEffect());
                    item.setSelected(RoomDataManager.getInstance().isOpenGiftEffect());
                    settingMoreAdapter.setItemStatus(16, RoomDataManager.getInstance().isOpenGiftEffect());
                    break;
                case 17://一键清除魅力值
                    if (onMoreSettingListener != null) {
                        AppDialogUtils.showTwoBTDialog("提示", "是否清除？", "取消", "确定", onMoreSettingListener::clearCharmValue);
                    }
                    break;
                case 18://转结婚房
                    if (ObjectUtils.isNotEmpty(RoomGameDataManager.getInstance().getGameId())) {
                        ToastUtils.showShort("正在游戏中，暂不能使用该功能");
                        return;
                    }
                    if (onMoreSettingListener != null) {
                        onMoreSettingListener.switchMarriageRoom();
                        dismiss();
                    }
                    break;
                case 19://牵手关系
                    if (onMoreSettingListener != null) {
                        ActivityUtils.startActivity(PlanetRelationListActivity.class);
                        dismiss();
                    }
                case 20:
                    //相机翻转
                    RoomDataManager.getInstance().switchCamera();
                    break;
                case 21:
                    //礼物记录
                    RoomGiftRecodsPop roomGiftRecodsPop = new RoomGiftRecodsPop(view.getContext());
                    new XPopup.Builder(getContext()).enableDrag(false).asCustom(roomGiftRecodsPop).show();
                    break;
                case 22:
                    //一键静音
                    RoomDataManager.getInstance().setOpenMute(!RoomDataManager.getInstance().isOpenMute());
                    item.setSelected(RoomDataManager.getInstance().isShowDanMu());
                    settingMoreAdapter.setItemStatus(22, RoomDataManager.getInstance().isOpenMute());
                    break;
                case 23://开启关闭摄像头
                    RoomDataManager.getInstance().openCamera("-1");
                    break;
                case 24:
                    //KTV房间人数转换
                    List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
                    if (roomSeatBeans.size() > 2) {
                        toDet();
                    } else {
                        toKtv();
                    }
                    break;
                default:
                    break;
            }
        });
    }

    private void clearMessage() {
        String directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CLEAR_ALL_INGATE))
                .addParam("directSeedingId", directSeedingId)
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

    /**
     * 游戏列表
     */
    private void getRoomGameList() {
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
                        GamePop gamePop = new GamePop(getContext(), response);
                        new XPopup.Builder(ActivityUtils.getTopActivity()).setPopupCallback(new SimpleCallback() {
                            @Override
                            public void onShow(BasePopupView popupView) {
                                super.onShow(popupView);
                                dismiss();
                            }
                        }).enableDrag(true).asCustom(gamePop).show();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void toDet() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(URL_TO_DET)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void toKtv() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(URL_TO_KTV)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    public interface OnMoreSettingListener {
        //发红包设置弹窗
        void onSendRedPacket(PopupWindow popupWindow, String amount, String peopleNum, String type, String command, String countdown, String exclusiveUserId);

        //抽奖获取抽奖次数
        void onGetLotteryCount();

        void updateSetting(String key, String value);

        //一键清除魅力值
        void clearCharmValue();

        //切换拍卖房
        void switchAuctionRoom();

        //转换结婚房
        void switchMarriageRoom();

        //牵手关系
        void relation();
    }
}
