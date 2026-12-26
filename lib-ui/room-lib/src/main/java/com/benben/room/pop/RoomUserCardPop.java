package com.benben.room.pop;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.SvgaGiftBean;
import com.benben.bean.UserDetailsBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.UserCardManagerAdapter;
import com.benben.room.bean.BannedDurationTimeBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.SettingItemBean;
import com.benben.room.databinding.PopUserDetailsCardBinding;
import com.benben.room.utils.RoomNavigator;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.RoomGameDataManager;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ClipboardUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.enums.PopupPosition;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户详情卡片弹窗
 */
public class RoomUserCardPop extends BottomPopupView {

    private final OnUserCardListener onUserCardListener;
    private final UserDetailsBean userDetailsBean;
    private com.benben.room.databinding.PopUserDetailsCardBinding mBinding;
    private String myUserId;
    private RoomSeatBean roomSeatBean;
    private UserCardManagerAdapter userCardManagerAdapter;

    public RoomUserCardPop(@NonNull Context context, UserDetailsBean userDetailsBean, OnUserCardListener onUserCardListener) {
        super(context);
        this.userDetailsBean = userDetailsBean;
        this.onUserCardListener = onUserCardListener;
        if (userDetailsBean != null) {
            List<RoomSeatBean> roomSeatBeans = RoomDataManager.getInstance().getRoomSeatBeans();
            if (roomSeatBeans != null) {
                for (RoomSeatBean roomSeatBean : roomSeatBeans) {
                    String userId = roomSeatBean.getUserId();
                    if (userId.equals(userDetailsBean.getId())) {
                        this.roomSeatBean = roomSeatBean;
                        break;
                    }
                }
            }
        }
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_user_details_card;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopUserDetailsCardBinding.bind(getPopupImplView());
        myUserId = AccountManger.getInstance().getUserInfo().getUserId();
        initView();
        initAdapter();
        initData();
    }

    private void initData() {
        if (userDetailsBean != null) {
            mBinding.llUserCardProgram.setVisibility(GONE);
            String avatar = userDetailsBean.getAvatar();
            int isAtt = userDetailsBean.getIsAtt();
            mBinding.tvAttention.setText(isAtt == 1 ? "已关注" : "关注");
            mBinding.tvAttention.setSelected(isAtt == 1);
            ImageLoader.loadNetImage(getContext(), avatar, mBinding.ivAvatar);
            String avatarFrameEffects = userDetailsBean.getAvatarFrameEffects();
            if (ObjectUtils.isNotEmpty(avatarFrameEffects)) {
                mBinding.ivAvatarFrame.setVisibility(VISIBLE);
                mBinding.ivAvatarFrame.loadEffect(new SvgaGiftBean(avatarFrameEffects, ""));
            } else {
                mBinding.ivAvatarFrame.stopPlayAnim();
                mBinding.ivAvatarFrame.setVisibility(INVISIBLE);
            }
            String nickname = userDetailsBean.getNickname();
            mBinding.tvNickName.setText(nickname);
            int sex = userDetailsBean.getSex();
            mBinding.ivSex.setVisibility(sex == 0 ? View.GONE : View.VISIBLE);
            mBinding.ivSex.setImageResource(sex == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
            mBinding.tvUserId.setText(String.format("ID：%s", userDetailsBean.getShowId()));
            mBinding.tvStartSign.setText(userDetailsBean.getStarSign());
            mBinding.tvSign.setVisibility(ObjectUtils.isEmpty(userDetailsBean.getSignature()) ? View.GONE : View.VISIBLE);
            mBinding.tvSign.setText(userDetailsBean.getSignature());
            ImageLoader.loadNetImage(getContext(), userDetailsBean.getStarSignImage(), mBinding.iv);
            ImageLoader.loadNetImage(getContext(), userDetailsBean.getWealthImage(), mBinding.ivWealthLevel);
            ImageLoader.loadNetImage(getContext(), userDetailsBean.getCharmImage(), mBinding.ivCharmLevel);
            mBinding.tvWealthLevel.setText(userDetailsBean.getWealthName());
            mBinding.tvCharmLevel.setText(userDetailsBean.getCharmName());
            RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
            int userIdentity = roomDetails.getUserIdentity();
            if (userIdentity == 2) {
                String userId = roomDetails.getUserId();
                //普通用户查看主播名片
                if (userId.equals(userDetailsBean.getId())) {
                    mBinding.ivUserCardMore.setVisibility(VISIBLE);
                    mBinding.ivUserCardMore.setTag(2);
                    mBinding.ivUserCardMore.setImageResource(R.mipmap.img_user_card_report);
                    mBinding.llUser.setVisibility(VISIBLE);
//                    mBinding.llUserCardSong.setVisibility(VISIBLE);
                } else {
                    //普通用户查看其他人
                    if (!myUserId.equals(userDetailsBean.getId())) {
                        mBinding.ivUserCardMore.setVisibility(VISIBLE);
                        mBinding.ivUserCardMore.setTag(1);
                        mBinding.ivUserCardMore.setImageResource(R.mipmap.img_user_card_more);
                        mBinding.llUser.setVisibility(VISIBLE);
                    } else {
                        mBinding.ivUserCardMore.setVisibility(INVISIBLE);
                    }
                }
            } else if (userIdentity == 0 || userIdentity == 1) {
                //主播管理员点击其他用户并且不是主播
                if (!myUserId.equals(userDetailsBean.getId())) {
                    if (userDetailsBean.getUserIdentity() >= 1) {
                        mBinding.ivUserCardMore.setTag(1);
                        mBinding.ivUserCardMore.setVisibility(VISIBLE);
                        mBinding.ivUserCardMore.setImageResource(R.mipmap.img_user_card_more);
                        mBinding.llUser.setVisibility(VISIBLE);
                        mBinding.clUserManager.setVisibility(VISIBLE);
                    } else {
                        mBinding.ivUserCardMore.setVisibility(INVISIBLE);
                        mBinding.llUser.setVisibility(VISIBLE);
                    }
                }
            }
            ArrayList<UserDetailsLabelView.LabelItem> imageList = new ArrayList<>();
            if (ObjectUtils.isNotEmpty(userDetailsBean.getUnionName())) {
                imageList.add(new UserDetailsLabelView.LabelItem(false, userDetailsBean.getUnionName(),
                        ColorUtils.getColor(R.color.color_063A52), 10, 10, 10,
                        R.drawable.shape_main_8radius, SizeUtils.dp2px(2), SizeUtils.dp2px(2)));
            }
            if (ObjectUtils.isNotEmpty(userDetailsBean.getKingName())) {
                imageList.add(new UserDetailsLabelView.LabelItem(false, userDetailsBean.getKingName(),
                        ColorUtils.getColor(R.color.color_063A52), 10, 10, 10,
                        R.drawable.shape_main_8radius, SizeUtils.dp2px(2), SizeUtils.dp2px(2)));
            }
            //爵位
            if (ObjectUtils.isNotEmpty(userDetailsBean.getPeerageImage())) {
                String peerageImage = userDetailsBean.getPeerageImage();
                imageList.add(new UserDetailsLabelView.LabelItem(false, true, peerageImage));
            }
            //财富等级
            if (ObjectUtils.isNotEmpty(userDetailsBean.getWealthImage())) {
                String consumeImage = userDetailsBean.getWealthImage();
                imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
            }
            //魅力等级
            if (ObjectUtils.isNotEmpty(userDetailsBean.getCharmImage())) {
                String consumeImage = userDetailsBean.getCharmImage();
                imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
            }
            //铭牌
            if (ObjectUtils.isNotEmpty(userDetailsBean.getNameplateName())) {
                String nameplateImage = userDetailsBean.getNameplateImage();
                String nameplateName = userDetailsBean.getNameplateName();
                imageList.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, nameplateName,
                        ColorUtils.getColor(R.color.color_FFFFFF), 7, 0, 0));
            }
            if (ObjectUtils.isNotEmpty(imageList)) {
                mBinding.llUserLabel.setVisibility(VISIBLE);
                mBinding.llUserLabel.refreshItems(imageList);
            } else {
                mBinding.llUserLabel.setVisibility(GONE);
            }
            //对方不在本直播间时（如 PK 对方主播），隐藏送礼/@/更多/管理，按主播身份控制进入直播间入口
            RoomDetailsBean currentRoom = RoomDataManager.getInstance().getRoomDetails();
            String currentRoomId = currentRoom == null ? "" : currentRoom.getId();
            String userRoomId = ObjectUtils.isEmpty(userDetailsBean.getDirectId()) ? "" : userDetailsBean.getDirectId();
            boolean inCurrentRoom = ObjectUtils.isNotEmpty(currentRoomId) && currentRoomId.equals(userRoomId);
            boolean inOtherRoom = ObjectUtils.isNotEmpty(userRoomId) && !inCurrentRoom;
            //本房主播不允许通过名片进入他人直播间
            boolean isRoomAnchor = currentRoom != null && (currentRoom.getUserIdentity() == 0
                    || (ObjectUtils.isNotEmpty(myUserId) && myUserId.equals(currentRoom.getUserId())));
            boolean isAnchorOfCurrentRoom = currentRoom != null
                    && ObjectUtils.isNotEmpty(currentRoom.getUserId())
                    && currentRoom.getUserId().equals(userDetailsBean.getId());
            mBinding.tvEnterLiveRoom.setVisibility(inOtherRoom && !isRoomAnchor && !isAnchorOfCurrentRoom ? VISIBLE : GONE);
            if (!inCurrentRoom) {
                mBinding.llSendGift.setVisibility(GONE);
                mBinding.llAt.setVisibility(GONE);
                mBinding.llMoreUser.setVisibility(GONE);
                mBinding.clUserManager.setVisibility(GONE);
            }
//            String unionName = userDetailsBean.getUnionName();
//            if (ObjectUtils.isNotEmpty(unionName)) {
//                mBinding.tvUnitName.setVisibility(VISIBLE);
//                mBinding.tvUnitName.setText(unionName);
//            } else {
//                mBinding.tvUnitName.setVisibility(GONE);
//            }
        }
    }

    private void initAdapter() {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        userCardManagerAdapter = new UserCardManagerAdapter(roomDetails.getUserIdentity(), roomSeatBean, userDetailsBean);
        mBinding.rvUserManager.setAdapter(userCardManagerAdapter);
        /**
         * 用户管理
         * case 1://禁麦
         * case 2://禁言
         * case 3://清除礼物值
         * case 4://设为管理员
         * case 5://抱TA上下麦
         * case 6://踢出房间
         */
        userCardManagerAdapter.setOnItemClickListener((adapter, view, position) -> {
            SettingItemBean item = userCardManagerAdapter.getItem(position);
            int id = item.getId();
            switch (id) {
                case 1:
                    userMicrophone();
                    break;
                case 2://禁言
                    int value1 = item.getValue();
                    if (value1 == 0) {
                        bannedDurationList(userDetailsBean.getId(), position, item);
                    } else {
                        bannedDirect(userDetailsBean.getId(), position, item, "");
                    }
                    break;
                case 3://清除礼物值
                    AppDialogUtils.showTwoBTDialog("", "确认清除用户礼物值吗？", "取消", "确定", () -> clearUserGiftNum());
                    break;
                case 4://设为管理员
                    if (userDetailsBean.getUserIdentity() == 2) {
                        AppDialogUtils.showTwoBTDialog("", "确定设为管理员吗？", "取消", "确定", () -> addEmcee(1));
                    } else {
                        AppDialogUtils.showTwoBTDialog("", "是否取消管理员身份？", "取消", "确定", () -> {
                            addEmcee(0);
                        });
                    }
                    break;
                case 5://抱TA下麦
                    RoomGameDataManager.getInstance().setGameStart(userDetailsBean.getId(), "");
                    int value = item.getValue();
                    if (value == 0) {
                        //邀请上麦
                        AppDialogUtils.showTwoBTDialog("", "是否邀请该用户上麦？", "取消", "确定", () -> naplesSeat());
                    } else {
                        //强制下麦
                        AppDialogUtils.showTwoBTDialog("", "确认强制该用户下麦？", "取消", "确定", () -> initiativeSeat());
                    }
                    break;
                case 6://踢出房间
                    AppDialogUtils.showTwoBTDialog("", "确认踢出该用户？", "取消", "确定", () -> kickOutRoom());
                    break;
            }
        });
    }

    private void initView() {
        //赠送礼物
        mBinding.llSendGift.setOnClickListener(v -> {
            if (onUserCardListener != null) {
                onUserCardListener.onSendGift(userDetailsBean);
                dismiss();
            }
        });
        //私聊
        mBinding.llChat.setOnClickListener(v -> {
            if (onUserCardListener != null) {
                if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                    ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                    return;
                }
                onUserCardListener.onPrivateChat(userDetailsBean.getId(), userDetailsBean.getNickname());
                dismiss();
            }
        });
        //@TA
        mBinding.llAt.setOnClickListener(v -> {
            if (onUserCardListener != null) {
                onUserCardListener.onAtUser(userDetailsBean.getNickname(), userDetailsBean.getId());
                dismiss();
            }
        });
        //进入该用户所在直播间
        mBinding.tvEnterLiveRoom.setOnClickListener(v -> {
            if (userDetailsBean == null) {
                return;
            }
            String directId = userDetailsBean.getDirectId();
            if (ObjectUtils.isEmpty(directId)) {
                ToastUtils.showShort("该用户暂未在直播间");
                return;
            }
            dismiss();
            RoomNavigator.jumpToRoom(directId, userDetailsBean.getId(), "", true);
        });
        //关注或者取关注
        mBinding.llAttention.setOnClickListener(v -> {
            if (onUserCardListener != null) {
                onUserCardListener.onAttach();
            }
        });
        //节目单
        mBinding.llUserCardProgram.setOnClickListener(v -> {
            if (RoomDataManager.getInstance().getRoomDetails().getUserId().equals(AccountManger.getInstance().getUserId())) {
                ProgramListPop programListPop = new ProgramListPop(v.getContext(), userDetailsBean.getId());
                new XPopup.Builder(v.getContext()).enableDrag(false).asCustom(programListPop).show();
                return;
            }
            UserProgramListPop userProgramListPop = new UserProgramListPop(v.getContext(), userDetailsBean.getId());
            new XPopup.Builder(v.getContext()).enableDrag(false).asCustom(userProgramListPop).show();
        });
        //音乐单
        mBinding.llUserCardSong.setOnClickListener(v -> {
            UserProgramListPop userProgramListPop = new UserProgramListPop(v.getContext(), userDetailsBean.getId());
            new XPopup.Builder(v.getContext()).enableDrag(false).asCustom(userProgramListPop).show();
        });
        mBinding.clFriend.setOnClickListener(v -> {
            if (userDetailsBean == null) {
                return;
            }
        });
        mBinding.clSale.setOnClickListener(v -> {

        });
        //举报
        mBinding.ivUserCardMore.setOnClickListener(v -> {
            int tag = (int) mBinding.ivUserCardMore.getTag();
            if (tag == 2) {
                Bundle bundle1 = new Bundle();
                bundle1.putInt("type", 1);
                bundle1.putString("userID", RoomDataManager.getInstance().getRoomDetails().getId());
                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_REPORT)
                        .with(bundle1)
                        .navigation();
            } else if (tag == 1) {
                RoomUserCardMorePop roomUserCardMorePop = new RoomUserCardMorePop(v.getContext(), userDetailsBean);
                new XPopup.Builder(v.getContext()).atView(mBinding.llMoreUser).hasShadowBg(false).popupPosition(PopupPosition.Bottom).asCustom(roomUserCardMorePop).show();
            }
        });
        //关注
        mBinding.llAttention.setOnClickListener(v -> {
            if (userDetailsBean != null) {
                int isAtt = userDetailsBean.getIsAtt();
                String userId = userDetailsBean.getId();
                if (isAtt == 0) {
                    addAttention(userId);
                } else {
                    cancelAttention(userId);
                }
            }
        });
        mBinding.llUserId.setOnClickListener(v -> {
            if (userDetailsBean != null) {
                ClipboardUtils.copyText(userDetailsBean.getShowId());
                ToastUtils.showShort("复制成功");
            }
        });
        View.OnClickListener avatarClickListener = v -> {
            if (userDetailsBean != null) {
                String id = userDetailsBean.getId();
                Bundle bundle = new Bundle();
                bundle.putString("userId", id);
                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_USER_DETAILS)
                        .with(bundle)
                        .navigation();
            }
        };
        mBinding.ivAvatar.setOnClickListener(avatarClickListener);
        mBinding.ivAvatarFrame.setOnClickListener(avatarClickListener);
    }

    public void setMicrophone(int isOpen) {
        if (userCardManagerAdapter != null) {
            for (int i = 0; i < userCardManagerAdapter.getData().size(); i++) {
                SettingItemBean settingItemBean = userCardManagerAdapter.getData().get(i);
                int id = settingItemBean.getId();
                if (id == 1) {
                    settingItemBean.setSelected(isOpen == 1);
                    settingItemBean.setTitle(isOpen == 1 ? "禁麦" : "取消禁麦");
                    settingItemBean.setValue(isOpen);
                    userCardManagerAdapter.notifyItemChanged(i, "update");
                    break;
                }
            }
        }
    }

    public void setBanned(int isOpen) {
        if (userCardManagerAdapter != null) {
            for (int i = 0; i < userCardManagerAdapter.getData().size(); i++) {
                SettingItemBean settingItemBean = userCardManagerAdapter.getData().get(i);
                int id = settingItemBean.getId();
                if (id == 2) {
                    settingItemBean.setSelected(isOpen == 1);
                    settingItemBean.setTitle(isOpen == 1 ? "取消禁言" : "禁言");
                    settingItemBean.setValue(isOpen);
                    userCardManagerAdapter.notifyItemChanged(i, "update");
                    break;
                }
            }
        }
    }

    public void setAdmin(int isAdmin) {
        if (userCardManagerAdapter != null) {
            for (int i = 0; i < userCardManagerAdapter.getData().size(); i++) {
                SettingItemBean settingItemBean = userCardManagerAdapter.getData().get(i);
                int id = settingItemBean.getId();
                if (id == 4) {
                    settingItemBean.setSelected(isAdmin == 1);
                    settingItemBean.setTitle(isAdmin == 1 ? "取消管理员" : "设为管理员");
                    settingItemBean.setValue(isAdmin);
                    userCardManagerAdapter.notifyItemChanged(i, "update");
                    break;
                }
            }
        }
    }

    private void addAttention(String userId) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.URL_ADD_ATTENTION)
                .addParam("followUserId", userId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        mBinding.tvAttention.setText("已关注");
                        mBinding.tvAttention.setSelected(true);
                        if (userDetailsBean != null) {
                            userDetailsBean.setIsAtt(1);
                        }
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

    private void cancelAttention(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_CANCEL_ATTENTION)
                .addParam("followUserId", userId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        mBinding.tvAttention.setText("关注");
                        mBinding.tvAttention.setSelected(false);
                        if (userDetailsBean != null) {
                            userDetailsBean.setIsAtt(0);
                        }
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

    /**
     * 禁言
     *
     * @param userId
     */
    private void bannedDirect(String userId, int position, SettingItemBean item, String time) {
        String directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId();
        int type = item.getValue();
        Map<String, Object> params = new HashMap<>();
        params.put("outUserId", userId);
        params.put("type", type);
        params.put("directSeedingId", directSeedingId);
        if (ObjectUtils.isNotEmpty(time)) {
            params.put("duration", time);
        }
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USER_BANNED_DIRECT)
                .addParams(params)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("设置成功");
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void userMicrophone() {
        if (roomSeatBean == null) {
            return;
        }
        String userId = roomSeatBean.getUserId();
        boolean isSelf = AccountManger.getInstance().getUserInfo().getUserId().equals(userId);
        if (isSelf) {
            // 本人名片上的开关麦与底部麦克风按钮同一门闩：被禁麦时禁止自行开麦
            if (roomSeatBean.getIsOpen() == 0 && RoomDataManager.getInstance().isMicBannedSelf()) {
                ToastUtils.showShort("您已被禁麦，暂时无法开启麦克风");
                return;
            }
            RoomDataManager.getInstance().markSelfMicTogglePending();
        }
        String wheatId = roomSeatBean.getId();
        String trigonalGameId = RoomDataManager.getInstance().getRoomDetails().getTrigonalGameId();
        if (ObjectUtils.isNotEmpty(trigonalGameId)) {
            int barleyNum = roomSeatBean.getBarleyNum();
            gameMic(String.valueOf(barleyNum), roomSeatBean.getIsOpen() == 0);
        } else {
            ProRequest.get(ActivityUtils.getTopActivity())
                    .setUrl(BaseRequestApi.URL_USER_CLOSED_MICROPHONE)
                    .addParam("wheatId", wheatId)
                    .build().postAsync(new ICallback<String>(true) {
                        @Override
                        public void onSuccess(String response) {
                            ToastUtils.showShort("设置成功");
                            dismiss();
                        }

                        @Override
                        public void onFail(String errorCode, String errorMsg) {

                        }
                    });
        }
    }

    public void gameMic(String barleyNum, boolean isOpen) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(isOpen ? BaseRequestApi.URL_OPEN_GAME_WHEAT : BaseRequestApi.URL_SHUT_GAME_WHEAT)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("barleyNum", barleyNum)
                .build().getAsync(new ICallback<Object>(false) {
                    @Override
                    public void onSuccess(Object object) {
                        ToastUtils.showShort("设置成功");
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void kickOutRoom() {
        if (userDetailsBean == null) {
            return;
        }
        String directId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_KICK_OUT_USER)
                .addParam("directId", directId)
                .addParam("outUserId", userDetailsBean.getId())
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("已踢出");
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void naplesSeat() {
        if (userDetailsBean == null) {
            return;
        }
        String directId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USER_NAPLES_SEAT)
                .addParam("directId", directId)
                .addParam("othUserId", userDetailsBean.getId())
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("已发送邀请");
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void initiativeSeat() {
        if (userDetailsBean == null) {
            return;
        }
        String directId = RoomDataManager.getInstance().getRoomDetails().getId();
        RoomSeatBean myGameSeatBean = RoomDataManager.getInstance().getMyGameSeatBean();
        if (myGameSeatBean != null) {
            ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_DOWN_GAME_WHEAT))
                    .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                    .addParam("barleyNum", myGameSeatBean.getBarleyNum())
                    .build().getAsync(new ICallback<Object>() {
                        @Override
                        public void onSuccess(Object object) {
                            dismiss();
                        }

                        @Override
                        public void onFail(String errorCode, String errorMsg) {

                        }
                    });
        } else {
            ProRequest.get(ActivityUtils.getTopActivity())
                    .setUrl(BaseRequestApi.URL_USER_WHEAT_DOWN)
                    .addParam("directId", directId)
                    .addParam("othUserId", userDetailsBean.getId())
                    .addParam("type", 1)
                    .build().postAsync(new ICallback<Object>() {
                        @Override
                        public void onSuccess(Object response) {
                            dismiss();
                        }

                        @Override
                        public void onFail(String errorCode, String errorMsg) {
                        }
                    });

        }

    }

    private void addEmcee(int type) {
        if (userDetailsBean == null) {
            return;
        }
        String directId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USE_ADMIN)
                .addParam("directId", directId)
                .addParam("type", type)
                .addParam("othUserId", userDetailsBean.getId())
                .build().postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("设置成功");
                        setAdmin(1);
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void bannedDurationList(String userId, int position, SettingItemBean item) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_USER_BANNED_DIRECT_TIME)
                .build().getAsync(new ICallback<List<BannedDurationTimeBean>>() {
                    @Override
                    public void onSuccess(List<BannedDurationTimeBean> response) {
                        List<String> times = new ArrayList<>();
                        for (BannedDurationTimeBean bannedDurationTimeBean : response) {
                            int minuteNum = bannedDurationTimeBean.getMinuteNum();
                            if (minuteNum == -1) {
                                times.add("永久禁言");
                            } else {
                                times.add(minuteNum + "分钟");
                            }
                        }
                        SingleColumnPop singleColumnPop = new SingleColumnPop(getContext(), "禁言设置", times);
                        singleColumnPop.setChooseProvinceListener(content -> {
                            String time = "-1";
                            if ("永久禁言".equals(content)) {
                                time = "-1";
                            } else {
                                time = content.replace("分钟", "");
                            }
                            bannedDirect(userId, position, item, time);
                        });
                        new XPopup.Builder(getContext()).enableDrag(false).asCustom(singleColumnPop).show();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void clearUserGiftNum() {
        String directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CLEAR_USER_GIFT_NUM))
                .addParam("directSeedingId", directSeedingId)
                .addParam("toUserId", userDetailsBean.getId())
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

    public interface OnUserCardListener {
        /**
         * 赠送礼物
         */
        void onSendGift(UserDetailsBean id);

        /**
         * 私聊
         */
        void onPrivateChat(String id, String nickname);

        /**
         * @TA
         */
        void onAtUser(String nickName, String userId);

        /**
         * 关注
         */
        void onAttach();

        /**
         * 用户管理
         * case 1://禁麦
         * case 2://禁言
         * case 3://清除礼物值
         * case 4://设为管理员
         * case 5://抱TA下麦
         * case 6://踢出房间
         */
        void onManagerItemClick(String id, SettingItemBean item);
    }
}
