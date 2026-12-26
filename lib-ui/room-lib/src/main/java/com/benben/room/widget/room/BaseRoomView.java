package com.benben.room.widget.room;

import static com.benben.widget.effect.RoomCustomMessage.BIG_GIFT_MSG_TWO;
import static com.benben.widget.effect.RoomCustomMessage.CHAT_MSG;
import static com.benben.widget.effect.RoomCustomMessage.MESSAGE_INTO_ROOM;
import static com.benben.widget.effect.RoomCustomMessage.MESSAGE_INTO_ROOM_FOLLOW;
import static com.benben.widget.effect.RoomCustomMessage.SEND_BIG_GIFT;
import static com.benben.widget.effect.RoomCustomMessage.SEND_GIFT;
import static com.benben.widget.effect.RoomCustomMessage.SEND_GIFT_PAOPAO;
import static com.benben.widget.effect.RoomCustomMessage.WHEAT_GIF;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.PatEndDetailsBean;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.StartPatBean;
import com.benben.bean.SvgaGiftBean;
import com.benben.bean.UserDetailsBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.permission.PermissionInterceptor;
import com.benben.room.R;
import com.benben.room.activity.PatListActivity;
import com.benben.room.activity.RoomRankActivity;
import com.benben.room.adapter.GameBannerAdapter;
import com.benben.room.adapter.OnlineUserAdapter;
import com.benben.room.adapter.RoomChatMessageAdapter;
import com.benben.room.adapter.RoomShortcutAdapter;
import com.benben.room.bean.CustomChatMsgBean;
import com.benben.room.bean.GameBannerBean;
import com.benben.room.bean.IntoRoomBean;
import com.benben.room.bean.InviteRoomPkBean;
import com.benben.room.bean.InviteUpWheatBean;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.PlanetStatusBean;
import com.benben.room.bean.RedPacketListBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.RoomFriendApplyBean;
import com.benben.room.bean.RoomMusicListBean;
import com.benben.room.bean.RoomOnlineBean;
import com.benben.room.bean.RoomStockListBean;
import com.benben.room.bean.SettingItemBean;
import com.benben.room.bean.UpWheatBean;
import com.benben.room.bean.UserApplyWheatListBean;
import com.benben.room.bean.WishListBean;
import com.benben.room.databinding.LayoutBaseRoomBinding;
import com.benben.room.inter.HandleCustomMsgListener;
import com.benben.room.inter.LiveRoomListener;
import com.benben.room.pop.AddAuctionPop;
import com.benben.room.pop.AddShortcutPop;
import com.benben.room.pop.ChangeMarriagePop;
import com.benben.room.pop.EndPkPop;
import com.benben.room.pop.FriendApplyPop;
import com.benben.room.pop.InviteConnectPkPop;
import com.benben.room.pop.InviteLivePkPop;
import com.benben.room.pop.InvitePkWaitPop;
import com.benben.room.pop.InviteRoomPkPop;
import com.benben.room.pop.InviteWheatPop;
import com.benben.room.pop.OceanGamePop;
import com.benben.room.pop.PatFailPop;
import com.benben.room.pop.PatStartPop;
import com.benben.room.pop.PatSuccessPop;
import com.benben.room.pop.RoomChangeModePop;
import com.benben.room.pop.RoomGiftRecodsPop;
import com.benben.room.pop.RoomHourRankPop;
import com.benben.room.pop.RoomMorePop;
import com.benben.room.pop.RoomNoticePop;
import com.benben.room.pop.RoomRedPackagePop;
import com.benben.room.pop.RoomUserCardPop;
import com.benben.room.pop.SelectPkRoomPop;
import com.benben.room.pop.ShortcutTipsPop;
import com.benben.room.pop.UserWheatSubmitPop;
import com.benben.room.pop.UserWishPop;
import com.benben.room.pop.WishPop;
import com.benben.room.utils.IMUtils;
import com.benben.room.utils.RoomNavigator;
import com.benben.room.utils.TRTCAudioManagerUtils;
import com.benben.room.widget.RoomBackdropController;
import com.benben.room.widget.RoomVideoView;
import com.benben.room.widget.clearscreen.ClearScreenLayout;
import com.benben.room.widget.clearscreen.SlideDirection;
import com.benben.room.widget.pk.NewPKLayout;
import com.benben.room.widget.pk.OnPkVideoListener;
import com.benben.room.widget.room.danmu.DMBean;
import com.benben.room.widget.room.danmu.DanmuView;
import com.benben.room.widget.room.interfaces.PlanetListener;
import com.benben.room.widget.room.interfaces.RoomWheatListener;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.effect.RoomCustomMessage;
import com.benben.widget.giftview.GiftComboBean;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.interfaces.SimpleCallback;
import com.tencent.imsdk.v2.V2TIMConversationListener;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatActivity;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.youth.banner.indicator.RectangleIndicator;

import org.greenrobot.eventbus.EventBus;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 房间基础控件
 */
public class BaseRoomView extends FrameLayout implements RoomMorePop.OnMoreSettingListener,
        RoomUserCardPop.OnUserCardListener,
        LifecycleOwner {
    private LayoutBaseRoomBinding mBinding;
    private OnlineUserAdapter onlineUserAdapter;
    private RoomChatMessageAdapter roomChatMessageAdapter;
    private RoomShortcutAdapter roomShortcutAdapter;
    private LiveRoomListener listener;
    private final String[] audioPermissionList = new String[]{Manifest.permission.RECORD_AUDIO};
    private RoomUserCardPop roomUserCardPop;
    private final RotationAnimator rotationAnimator = new RotationAnimator();
    /**
     * 红包入口最小剩余倒计时：唯一 tick 所有者
     */
    private final Handler redPacketCountdownHandler = new Handler(Looper.getMainLooper());
    private final Runnable redPacketCountdownRunnable = new Runnable() {
        @Override
        public void run() {
            if (tickAndRefreshRedPacketMinCountdown()) {
                redPacketCountdownHandler.postDelayed(this, 1000);
            }
        }
    };
    private boolean isPlayEffects = true;//是否接受动效开关
    private final LifecycleRegistry mLifecycleRegistry = new LifecycleRegistry(this);
    private boolean isPatPlaying = false;
    private BlindRoomView blindRoomView;
    private NewPKLayout newPKLayout;
    private GameBannerAdapter gameBannerAdapter;
    private RoomVideoView videoRoomView;
    private InvitePkWaitPop invitePkWaitPop;
    private RoomBackdropController backdropController;

    public BaseRoomView(@NonNull Context context) {
        super(context);
        initView(context);
    }

    public BaseRoomView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }

    public BaseRoomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context);
    }

    public BaseRoomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context);
    }

    private void initView(Context context) {
        mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        mBinding = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_base_room, this, true);
        backdropController = new RoomBackdropController(mBinding.ivBackground, mBinding.flBackdropAnim);
        initAdapter();
        initClick();
        initListener();
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
        mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    private void initListener() {
        RoomDataManager.getInstance().setDataStateListener(new RoomDataManager.DataStateListener() {
            @Override
            public void syncHourRankingPush(String syncHourRankingPushBean) {
                if (ObjectUtils.isNotEmpty(syncHourRankingPushBean)) {
                    mBinding.tvHourRanking.setText("小时榜 第" + syncHourRankingPushBean + "名");
                } else {
                    mBinding.tvHourRanking.setText("小时榜");
                }
            }

            @Override
            public void startLocalVideo() {
                if (RoomDataManager.getInstance().isLocalPreviewInPk()) {
                    // PK 期间只重绑监听/座位，不重建主画面，避免抢回本地预览
                    if (videoRoomView != null) {
                        videoRoomView.rebindLiveRoomListener();
                        videoRoomView.refreshSeatData(RoomDataManager.getInstance().getRoomSeatBeans());
                    }
                    return;
                }
                if (videoRoomView != null && videoRoomView.getParent() != null) {
                    // 最小化回房：必须重绑 roomListener，并按当前座位刷新连麦条
                    videoRoomView.rebindLiveRoomListener();
                    videoRoomView.refreshSeatData(RoomDataManager.getInstance().getRoomSeatBeans());
                    videoRoomView.startMainVideo();
                } else {
                    mBinding.flVideoContent.removeAllViews();
                    videoRoomView = new RoomVideoView(getContext());
                    videoRoomView.setRoomWheatListener(roomWheatListener);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                    mBinding.flVideoContent.addView(videoRoomView, layoutParams);
                    // 切房后 TRTC enter 可能尚未完成，post 再拉一次主流
                    videoRoomView.post(() -> {
                        if (videoRoomView != null) {
                            videoRoomView.startMainVideo();
                        }
                    });
                }
                mBinding.ivCarme.setSelected(!RoomDataManager.getInstance().isOpenCamera());
                syncBottomWheatButtons();
            }

            @Override
            public void onUserVideoAvailable(String userId, boolean available) {
                RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
                if (details == null || details.getRoomType() != 1 || ObjectUtils.isEmpty(userId)) {
                    return;
                }
                // 仅处理本房主播主流；切房后进房完成时补拉，避免黑屏无视频
                if (!userId.equals(details.getUserId())) {
                    return;
                }
                if (!available) {
                    return;
                }
                // PK 宫格已接管本地预览，主画面不能再订流抢回主播画面
                if (RoomDataManager.getInstance().isLocalPreviewInPk()) {
                    return;
                }
                if (videoRoomView == null || videoRoomView.getParent() == null) {
                    RoomDataManager.getInstance().startLocalVideo();
                }
                if (videoRoomView != null) {
                    videoRoomView.startMainVideo();
                }
            }

            @Override
            public void openCamera(String wheatId) {
                if (listener != null) {
                    listener.openCamera(wheatId);
                }
            }

            @Override
            public void setCameraStatus(int isOpenCamera, String userId) {
                // 以 PK 宫格是否真的在屏幕上为准；isPKMode 由 pkStatus 派生，可能滞后
                boolean pkGridActive = RoomDataManager.getInstance().isLocalPreviewInPk()
                        && newPKLayout != null && newPKLayout.getParent() != null;
                if (pkGridActive) {
                    RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
                    if (roomDetails != null && roomDetails.getUserIdentity() == 0) {
                        newPKLayout.setCameraStatus(isOpenCamera, userId);
                    }
                }
                if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                    mBinding.ivCarme.setSelected(isOpenCamera != 1);
                }
            }

            @Override
            public void onOnlineUsersChanged() {
                onlineUserAdapter.setList(RoomDataManager.getInstance().getOnlineUsers());
            }

            @Override
            public void onRedPacketUpdate(boolean isOpen) {
                setRedPacketList();
                if (isOpen) {
                    RoomRedPackagePop roomRedPackagePop = new RoomRedPackagePop(getContext(), new RoomRedPackagePop.onGetRedPackageListener() {
                        @Override
                        public void onGetRedResultPackage(RedPacketListBean bean) {
                            listener.getRedPackageResult(bean.getId());
                        }

                        @Override
                        public void onGetRedPackage(BasePopupView popupWindow, RedPacketListBean bean) {
                            getRedPacked(popupWindow, bean);
                        }
                    });
                    new XPopup.Builder(getContext()).enableDrag(false).asCustom(roomRedPackagePop).show();
                }
            }

            @Override
            public void onShortcutWordsChanged(int changeType) {

            }

            @Override
            public void onShortcutWords(List<RoomStockListBean> items) {
                setStockData(items);
            }

            @Override
            public void onRefreshUI(RoomDetailsBean roomDetailsBean) {
                joinGroup();
                refreshUI(roomDetailsBean);
            }

            @Override
            public void sendGiftSvgaUrl(String svga, String md5) {
                if (RoomDataManager.getInstance().isOpenGiftEffect() && isPlayEffects) {
                    SvgaGiftBean svgaGiftBean = new SvgaGiftBean(svga, md5);
                    mBinding.svga.addEffect(svgaGiftBean, false);
                }
            }

            @Override
            public void onWishList(List<WishListBean> data) {
                setWishList(data);
            }

            @Override
            public void onApplyWheatStatus(boolean isApplyWheat) {
                mBinding.tvSubmitWheat.setText(isApplyWheat ? "申请中" : "上麦");
                RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
                if (isApplyWheat && details != null && "0".equals(details.getAutomatic())) {
                    invitePkWaitPop = new InvitePkWaitPop(ActivityUtils.getTopActivity(), 1, () -> RoomDataManager.getInstance().syncApplyWheatStatus(false));
                    new XPopup.Builder(ActivityUtils.getTopActivity()).enableDrag(false).setPopupCallback(new SimpleCallback() {
                        @Override
                        public boolean onBackPressed(BasePopupView popupView) {
                            AppDialogUtils.showTwoBTDialog("", "是否取消申请？", "取消", "确定", () -> {
                                if (listener != null) {
                                    listener.onCancelApplyWheat();
                                }
                                invitePkWaitPop.dismiss();
                            });
                            return true;
                        }
                    }).dismissOnTouchOutside(false).asCustom(invitePkWaitPop).show();
                } else {
                    if (invitePkWaitPop != null) {
                        invitePkWaitPop.dismiss();
                        invitePkWaitPop = null;
                    }
                }
            }

            @Override
            public void onMicStatus(boolean isOpen) {
                mBinding.ivMic.setSelected(!isOpen);
                if (RoomDataManager.getInstance().getCloud() != null) {
                    if (isOpen) {
                        getMyPermissions();
                    } else {
                        RoomDataManager.getInstance().getCloud().stopLocalAudio();
                    }
                }
            }

            @Override
            public void onAttention(int isAtt) {
                updateFollowButton(isAtt);
            }

            @Override
            public void onMuteStatus(boolean isMute) {
                RoomDataManager.getInstance().getCloud().muteAllRemoteAudio(isMute);
                mBinding.svga.setEffectMute(isMute);
            }

            @Override
            public void onAutomatic(boolean isAutomatic) {
//                int roomType = RoomDataManager.getInstance().getRoomDetails().getRoomType();
//                if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0) {
//                    if (roomType > 2) {
//                        mBinding.tvApplyWheat.setVisibility(isAutomatic ? View.GONE : View.VISIBLE);
//                    } else {
//                        mBinding.tvApplyWheat.setVisibility(View.GONE);
//                    }
//                }
            }


            @Override
            public void onAnnouncement(String announcement) {
                if (ObjectUtils.isNotEmpty(announcement)) {
                    RoomDataManager.getInstance().addRoomNotice(announcement, RoomCustomMessage.ROOM_NOTIFY);
                }
            }

            @Override
            public void onTitle(String newTitle) {
                if (ObjectUtils.isNotEmpty(newTitle)) {
                    mBinding.tvName.setText(newTitle);
                }
            }

            @Override
            public void onImage(String newImage) {
                if (ObjectUtils.isNotEmpty(newImage)) {
                    ImageLoader.loadNetImage(mBinding.ivAvatar.getContext(), newImage, mBinding.ivAvatar);
                }
            }

            @Override
            public void setAdmin(String userId, String isAdmin) {
                if (ObjectUtils.isNotEmpty(RoomDataManager.getInstance().getRoomDetails().getTrigonalGameId())) {
                    mBinding.tvEndGame.setVisibility(RoomDataManager.getInstance().getRoomDetails().getUserIdentity() != 2 ? VISIBLE : GONE);
                } else {
                    isShowWheatBt();
                    isShowPatBt();
                }
            }

            @Override
            public void onSyncPopularityNum(String popularityNum) {
                mBinding.tvHot.setText(formatHotNum(popularityNum));
            }

            @Override
            public void onOpenGiftEffect(boolean openGiftEffect) {
                mBinding.svga.setShowEffectSwitch(openGiftEffect);
            }

            @Override
            public void onShowTurntable(boolean showTurntable) {
                boolean notEmpty = ObjectUtils.isNotEmpty(RoomDataManager.getInstance().getRoomDetails().getTrigonalGameId());
//                if (notEmpty) {
//                    mBinding.ivTurntable.setVisibility(GONE);
//                } else {
//                    mBinding.ivTurntable.setVisibility(showTurntable ? VISIBLE : GONE);
//                }
            }

            @Override
            public void onGameWheatData(List<RoomSeatBean> roomSeatBeans) {
            }

            @Override
            public void setMicShow(boolean isShow) {
                syncBottomWheatButtons();
            }

            @Override
            public void onCapturedAudioData(ByteBuffer wrap, int length) {
            }

            @Override
            public void downWheat(String userId) {
                BaseRoomView.this.downWheat(userId);
            }

            @Override
            public void changeWheatData(List<RoomSeatBean> data) {
                setWheatData(data);
                isShowPatBt();
            }

            @Override
            public void startAuction(StartPatBean startPatBean) {
                PatStartPop patStartPop = new PatStartPop(ActivityUtils.getTopActivity());
                new XPopup.Builder(ActivityUtils.getTopActivity()).enableDrag(false).asCustom(patStartPop).show();
                if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() != 2) {
                    mBinding.tvEndPk.setText("结束竞拍");
                    mBinding.tvEndPk.setVisibility(VISIBLE);
                }
            }

            @Override
            public void endAuction(PatEndDetailsBean patEndDetailsBean) {
                int status = patEndDetailsBean.getStatus();
                if (status == 1) {
                    PatFailPop patFailPop = new PatFailPop(ActivityUtils.getTopActivity());
                    new XPopup.Builder(getContext()).enableDrag(false).asCustom(patFailPop).show();
                } else {
                    PatSuccessPop patSuccessPop = new PatSuccessPop(ActivityUtils.getTopActivity(), patEndDetailsBean);
                    new XPopup.Builder(getContext()).enableDrag(false).asCustom(patSuccessPop).show();
                }
                mBinding.tvEndPk.setVisibility(GONE);
            }

            @Override
            public void setPatDetails(StartPatBean.PatDetailDTO response) {
                if (response != null && RoomDataManager.getInstance().getRoomDetails().getUserIdentity() != 2) {
                    mBinding.tvEndPk.setText("结束竞拍");
                    mBinding.tvEndPk.setVisibility(VISIBLE);
                } else {
                    mBinding.tvEndPk.setText("结束pk");
                    mBinding.tvEndPk.setVisibility(GONE);
                }
            }

            @Override
            public void onShowWheatAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumeInfo) {
            }

            @Override
            public void onRefreshWheat(List<RoomSeatBean> data) {
                setWheatData(data);
            }

            @Override
            public void setPlanetResult(PlanetStatusBean planetResult) {
                String svga = planetResult.getSvga();
                if (ObjectUtils.isNotEmpty(svga)) {
                    mBinding.svga.addEffect(new SvgaGiftBean(svga, ""), true);
                }
            }

            @Override
            public void setBackdropImg() {
                applyRoomBackdrop();
            }

            @Override
            public void setPkInfo() {
                boolean pkMode = RoomDataManager.getInstance().isPKMode();
                RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
                int userIdentity = RoomDataManager.getInstance().getRoomDetails().getUserIdentity();
                if (roomDetails.getRoomType() == 1) {
                    startRoomPk();
                } else {
                    mBinding.layoutPkProgress.setExpandedMode(roomDetails.getRoomType() == 2);
                    if (pkMode) {
                        mBinding.flSubContent.setVisibility(VISIBLE);
                        mBinding.tvGiftMessage.setVisibility(GONE);
                        mBinding.tvEndPk.setVisibility(userIdentity == 0 ? VISIBLE : GONE);
                        mBinding.tvInvitePkAnchor.setVisibility(canInviteMoreAnchors() ? VISIBLE : GONE);
                        mBinding.layoutPkProgress.setVisibility(View.VISIBLE);
                        mBinding.layoutPkProgress.setPkInfo();
                    } else {
                        mBinding.flSubContent.setVisibility(GONE);
                        mBinding.tvGiftMessage.setVisibility(VISIBLE);
                        mBinding.tvEndPk.setVisibility(GONE);
                        mBinding.tvInvitePkAnchor.setVisibility(GONE);
                        mBinding.layoutPkProgress.setVisibility(View.GONE);
                        isShowWheatBt();
                    }
                }
            }

            @Override
            public void syncPkGiftData() {
                PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
                if (pkInfoBean != null) {
                    if (RoomDataManager.getInstance().getRoomDetails().getRoomType() != 1) {
                        mBinding.layoutPkProgress.updateProgress();
                    } else {
                        if (newPKLayout != null) {
                            newPKLayout.updateGiftUser();
                        }
                    }
                }
            }

            @Override
            public void invitePk(InviteRoomPkBean inviteRoomPkBean) {
                String inviteDirectId = inviteRoomPkBean.getInviteDirectId();
                if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0) {
                    if (RoomDataManager.getInstance().getRoomDetails().getId().equals(inviteDirectId)) {
                        InviteConnectPkPop inviteConnectPkPop = new InviteConnectPkPop(ActivityUtils.getTopActivity(), inviteRoomPkBean);
                        new XPopup.Builder(ActivityUtils.getTopActivity()).enableDrag(false).setPopupCallback(new SimpleCallback() {
                            @Override
                            public boolean onBackPressed(BasePopupView popupView) {
                                AppDialogUtils.showTwoBTDialog("", "是否同意邀请？", "拒绝", "接受", new CommonDialog.OnClickListener() {
                                    @Override
                                    public void leftOnClick() {
                                        if (listener != null) {
                                            listener.auditRoomPK(inviteRoomPkBean.getDirectId(), 2);
                                        }
                                        inviteConnectPkPop.dismiss();
                                    }

                                    @Override
                                    public void rightOnClick() {
                                        if (listener != null) {
                                            listener.auditRoomPK(inviteRoomPkBean.getDirectId(), 1);
                                        }
                                        inviteConnectPkPop.dismiss();
                                    }
                                });
                                return true;
                            }
                        }).dismissOnTouchOutside(false).asCustom(inviteConnectPkPop).show();
                    } else {
                        if (inviteRoomPkBean.isMultiPk()) {
                            return;
                        }
                        InvitePkWaitPop invitePkWaitPop = new InvitePkWaitPop(ActivityUtils.getTopActivity(), inviteRoomPkBean, 0);
                        new XPopup.Builder(ActivityUtils.getTopActivity()).enableDrag(false).setPopupCallback(new SimpleCallback() {
                            @Override
                            public boolean onBackPressed(BasePopupView popupView) {
                                AppDialogUtils.showTwoBTDialog("", "是否取消邀请？", "取消", "确定", () -> {
                                    if (listener != null) {
                                        listener.cancelInvite(inviteRoomPkBean.getInviteDirectId());
                                    }
                                    invitePkWaitPop.dismiss();
                                });
                                return true;
                            }
                        }).dismissOnTouchOutside(false).asCustom(invitePkWaitPop).show();
                    }
                }
            }

            @Override
            public void agreeRoomPk(InviteRoomPkBean inviteRoomPkBean) {
                //如果是房主
                if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0 && RoomDataManager.getInstance().getRoomDetails().getId().equals(inviteRoomPkBean.getDirectId())) {
                    //如果是邀请方
                    ToastUtils.showShort("对方已同意了您的pk邀请");
                    if (inviteRoomPkBean.isMultiPk()) {
                        return;
                    }
                    InviteRoomPkPop inviteRoomPkPop = new InviteRoomPkPop(ActivityUtils.getTopActivity(), inviteRoomPkBean, 1);
                    new XPopup.Builder(ActivityUtils.getTopActivity()).setPopupCallback(new SimpleCallback() {
                        @Override
                        public boolean onBackPressed(BasePopupView popupView) {
                            AppDialogUtils.showTwoBTDialog("", "是否取消pk？", "取消", "确定", () -> {
                                if (listener != null) {
                                    listener.cancelInvite(inviteRoomPkBean.getInviteDirectId());
                                }
                                inviteRoomPkPop.dismiss();
                            });
                            return true;
                        }
                    }).dismissOnTouchOutside(false).enableDrag(false).asCustom(inviteRoomPkPop).show();
                }
            }

            @Override
            public void refuseRoomPk(String inviteDirectId) {
                ToastUtils.showShort(RoomDataManager.getInstance().getRoomDetails().getId().equals(inviteDirectId) ? "已拒绝邀请" : "对方拒绝了您的pk邀请");
            }

            @Override
            public void showGameBanner(List<GameBannerBean> gameBannerBeans) {
                if (gameBannerBeans == null) {
                    gameBannerBeans = new ArrayList<>();
                }
                if (ObjectUtils.isEmpty(gameBannerBeans)) {
                    mBinding.ivGameBanner.setVisibility(GONE);
                } else {
                    mBinding.ivGameBanner.setVisibility(VISIBLE);
                    initGameBanner(gameBannerBeans);
                }
            }

            @Override
            public void setUserApplyWheatList(UserApplyWheatListBean userApplyWheatListBean) {
                if (ObjectUtils.isNotEmpty(userApplyWheatListBean) && RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0) {
                    InviteWheatPop inviteWheatPop = new InviteWheatPop(ActivityUtils.getTopActivity(), userApplyWheatListBean);
                    new XPopup.Builder(getContext()).enableDrag(false).asCustom(inviteWheatPop).show();
                }
            }
        });
        RoomDataManager.getInstance().setMusicListener(new RoomDataManager.RoomMusicListener() {
            @Override
            public void onMusicPlay(RoomMusicListBean bean) {
                if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0) {
                    RoomMusicListBean musicBean = RoomDataManager.getInstance().getMusicBean();
                    if (musicBean == null) {
                        TRTCAudioManagerUtils.getInstance().startMusic(bean);
                    } else if (musicBean.getId().equals(bean.getId())) {
                        TRTCAudioManagerUtils.getInstance().resumeMusic();
                    } else {
                        TRTCAudioManagerUtils.getInstance().startMusic(bean);
                    }
                }
                RoomDataManager.getInstance().setMusicBean(bean);
                boolean pause = rotationAnimator.isPause();
                if (pause) {
                    rotationAnimator.resumeRotate();
                } else {
                    rotationAnimator.startRotate(mBinding.ivRoomMusic);
                }
            }

            @Override
            public void onMusicPause() {
                if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0) {
                    TRTCAudioManagerUtils.getInstance().pauseMusic();
                }
                if (ObjectUtils.isNotEmpty(RoomDataManager.getInstance().getMusicBean())) {
                    RoomDataManager.getInstance().getMusicBean().setPlayStatus(2);
                }
                rotationAnimator.pauseRotate();
            }

            @Override
            public void onMusicStop() {
                if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0) {
                    TRTCAudioManagerUtils.getInstance().stopMusic();
                }
                RoomDataManager.getInstance().setMusicBean(null);
                rotationAnimator.pauseRotate();
            }
        });
    }

    /**
     * 是否显示申请上麦或者审核上麦按钮（统一走 syncBottomWheatButtons）
     */
    private void isShowWheatBt() {
        syncBottomWheatButtons();
    }

    /**
     * 底部麦位/直播按钮唯一同步入口
     */
    private void syncBottomWheatButtons() {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails == null) {
            return;
        }
        int roomType = roomDetails.getRoomType();
        boolean inWheat = RoomDataManager.getInstance().isInWheat();
        boolean liveHost = RoomDataManager.getInstance().isSingleLiveRoomHost();
        boolean openMic = RoomDataManager.getInstance().isOpenMic();
        boolean openCamera = RoomDataManager.getInstance().isOpenCamera();

        mBinding.ivPk.setVisibility(GONE);
        mBinding.ivMic.setSelected(!openMic);
        mBinding.ivCarme.setSelected(!openCamera);
        mBinding.tvSubmitWheat.setText(inWheat ? "下麦" : "上麦");

        if (liveHost) {
            // 单人直播主播：摄像/邀请/美颜/PK 常显；勿用 inWheat 控制；主播不挂断自己
            mBinding.llSubmitWheat.setVisibility(GONE);
            mBinding.tvApplyWheat.setVisibility(GONE);
            mBinding.flMusic.setVisibility(GONE);
            mBinding.ivMusic.setVisibility(GONE);
            mBinding.ivVoice.setVisibility(VISIBLE);
            mBinding.ivBeauty.setVisibility(VISIBLE);
            mBinding.ivCarme.setVisibility(VISIBLE);
            mBinding.ivPk.setVisibility(VISIBLE);
            mBinding.ivVoiceChat.setVisibility(GONE);
            mBinding.ivMic.setVisibility(VISIBLE);
            mBinding.ivSendGift.setVisibility(GONE);
            return;
        }

        if (roomDetails.getUserIdentity() != 0) {
            mBinding.tvApplyWheat.setVisibility(GONE);
            if (roomType == 1) {
                mBinding.llSubmitWheat.setVisibility(GONE);
                mBinding.ivVoice.setVisibility(inWheat ? GONE : VISIBLE);
                mBinding.ivMusic.setVisibility(GONE);
                mBinding.ivCarme.setVisibility(inWheat ? VISIBLE : GONE);
                mBinding.ivVoiceChat.setVisibility(inWheat ? VISIBLE : GONE);
                mBinding.ivMic.setVisibility(inWheat ? VISIBLE : GONE);
                mBinding.ivBeauty.setVisibility(GONE);
                mBinding.ivPk.setVisibility(GONE);
                mBinding.flMusic.setVisibility(GONE);
            } else {
                // Audio rooms support microphone connection for both host and audience.
                mBinding.llSubmitWheat.setVisibility(View.VISIBLE);
                mBinding.ivMusic.setVisibility(VISIBLE);
                mBinding.ivMic.setVisibility(inWheat ? VISIBLE : GONE);
                mBinding.flMusic.setVisibility(GONE);
            }
        } else {
            mBinding.llSubmitWheat.setVisibility(GONE);
            mBinding.flMusic.setVisibility(VISIBLE);
            mBinding.ivMic.setVisibility(inWheat ? VISIBLE : GONE);
            if (roomType == 2) {
                // A single audio-room host needs the "连麦列表" entry to invite viewers on mic.
                mBinding.tvApplyWheat.setVisibility(View.VISIBLE);
                mBinding.ivPk.setVisibility(VISIBLE);
            } else {
                mBinding.tvApplyWheat.setVisibility(View.VISIBLE);
            }
        }
    }

    private void isShowPatBt() {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails.getRoomType() == 100) {
            mBinding.tvAuctionList.setVisibility(View.VISIBLE);
            mBinding.ivWish.setVisibility(GONE);
            mBinding.tvStartAuction.setVisibility(roomDetails.getUserIdentity() != 0 ? VISIBLE : GONE);
        } else {
            mBinding.tvAuctionList.setVisibility(View.GONE);
            mBinding.tvStartAuction.setVisibility(GONE);
//            List<WishListBean> wishListBeans = RoomDataManager.getInstance().getWishListBeans();
//            mBinding.ivWish.setVisibility(ObjectUtils.isEmpty(wishListBeans) ? GONE : VISIBLE);
        }
    }

    /**
     * 清屏
     */
    private void initClear() {
        for (int i = 0; i < mBinding.llContent.getChildCount(); i++) {
            View view = mBinding.llContent.getChildAt(i);
            if (!view.equals(mBinding.ivRoomClose) && !view.equals(mBinding.flRoomContent) && !view.equals(mBinding.flGameContent)) {
                mBinding.clearLayout.addClearView(view);
            }
        }
        mBinding.clearLayout.addClearView(mBinding.svga);
        mBinding.clearLayout.setSlideDirection(SlideDirection.RIGHT);
        mBinding.clearLayout.setOnSlideListener(new ClearScreenLayout.OnSlideClearListener() {
            @Override
            public void onCleared() {
            }

            @Override
            public void onRestored() {
            }
        });
    }


    private void initClick() {
        // PK 主播头像：统一弹出主播资料卡，卡片内自带「关注 / 进入直播间」入口，
        // 与视频 PK 点击头像的行为保持一致，不再直接跳转房间。
        mBinding.layoutPkProgress.setOnAnchorClickListener((pkUser, isRight) -> {
            if (pkUser == null || ObjectUtils.isEmpty(pkUser.getUserId())) {
                return;
            }
            listener.getUserInfo(pkUser.getUserId());
        });
        // 弹幕/全服横幅「去围观」：房内切房带确认
        DanmuView.OnDanMuClickListener goRoomClickListener =
                directId -> RoomNavigator.jumpToRoom(directId, true);
        mBinding.dmView.setOnDanMuClickListener(goRoomClickListener);
        mBinding.enterView.setOnDanMuClickListener(goRoomClickListener);
        mBinding.gameView.setOnDanMuClickListener(goRoomClickListener);
        if (mBinding.topBannerView != null) {
            mBinding.topBannerView.setOnDanMuClickListener(goRoomClickListener);
        }

        //pk说明
        mBinding.llPkRule.setOnClickListener(view -> AgreementUtils.getConfigByGroup(ActivityUtils.getTopActivity(), "PK规则", "pkRule", "directPk"));
        //前后摄像头切换
        mBinding.llRanking2.setOnClickListener(view -> {
            RoomHourRankPop roomHourRankPop = new RoomHourRankPop(view.getContext());
            new XPopup.Builder(view.getContext()).popupHeight((int) (ScreenUtils.getScreenHeight() * 0.8)).asCustom(roomHourRankPop).show();
        });
        //直播-pk
        mBinding.ivPk.setOnClickListener(view -> {
            boolean pkMode = RoomDataManager.getInstance().isPKMode();
            if (pkMode) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
                if (pkInfoBean != null) {
                    List<PkInfoBean.DirectPkUserListDTO> directPkUserList = pkInfoBean.getDirectPkUserList();
                    if (ObjectUtils.isNotEmpty(directPkUserList)) {
                        for (PkInfoBean.DirectPkUserListDTO directPkUserListDTO : directPkUserList) {
                            String directId = directPkUserListDTO.getDirectId();
                            if (RoomDataManager.getInstance().getRoomDetails().getId().equals(directId)) {
                                continue;
                            }
                            String userName = directPkUserListDTO.getUserName();
                            spannableStringBuilder.append(userName).append(",");
                        }
                    }
                    if (spannableStringBuilder.length() > 0) {
                        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                    }
                }
                if (spannableStringBuilder.length() > 0) {
                    AppDialogUtils.showTwoBTDialog("", "与[" + spannableStringBuilder + "]PK中", "取消", "结束PK", new CommonDialog.OnClickListener() {
                        @Override
                        public void rightOnClick() {
                            EndPkPop endPkPop = new EndPkPop(getContext());
                            new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(endPkPop).show();
                        }
                    });
                } else {
                    if (RoomDataManager.getInstance().getRoomSeatBeans().size() > 1) {
                        AppDialogUtils.showOneBTDialog("温馨提示", "请先下麦其他用户", "知道了", new CommonDialog.OnClickListener() {
                            @Override
                            public void rightOnClick() {
                            }
                        });
                        return;
                    }
                    InviteLivePkPop inviteLivePkPop = new InviteLivePkPop(view.getContext());
                    new XPopup.Builder(view.getContext()).enableDrag(false).asCustom(inviteLivePkPop).show();
                }
            } else {
                if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 2) {
                    InviteRoomPkPop roomPkPop = new InviteRoomPkPop(view.getContext(), null, 1);
                    new XPopup.Builder(view.getContext()).enableDrag(false).asCustom(roomPkPop).show();
                } else {
                    InviteLivePkPop inviteLivePkPop = new InviteLivePkPop(view.getContext());
                    new XPopup.Builder(view.getContext()).enableDrag(false).asCustom(inviteLivePkPop).show();
                }
            }
        });
        //单人直播-连麦
        mBinding.ivVoice.setOnClickListener(view -> {
            if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() != 0) {
                if (RoomDataManager.getInstance().isPKMode()) {
                    AppDialogUtils.showOneBTDialog("温馨提示", "当前主播正在pk，暂不能申请连麦", "知道了", new CommonDialog.OnClickListener() {
                        @Override
                        public void rightOnClick() {

                        }
                    });
                    return;
                }
                if (listener != null) {
                    listener.onSubmitWheat(-1);
                }
            } else {
                if (listener != null) {
                    listener.onSubmitWheat(-2);
                }
            }
        });
        //单人直播-挂断连麦
        mBinding.ivVoiceChat.setOnClickListener(view -> {
            if (listener != null) {
                listener.onDownWheat(AccountManger.getInstance().getUserId());
            }
        });
        //点歌
        mBinding.ivMusic.setOnClickListener(view -> {
            if (listener != null) {
                listener.showSongPop();
            }
        });
        //切换房间模式
        mBinding.ivRoomType.setOnClickListener(view -> {
            RoomChangeModePop roomChangeModePop = new RoomChangeModePop(getContext());
            new XPopup.Builder(getContext()).asCustom(roomChangeModePop).show();
        });
        //打开关闭摄像头
        mBinding.ivCarme.setOnClickListener(view -> RoomDataManager.getInstance().openCamera("-1"));
        mBinding.ivRoomGame.setOnClickListener(view -> {
            if (listener != null) {
                listener.getGameList();
            }
        });
        mBinding.ivGiftRecords.setOnClickListener(view -> {
            RoomGiftRecodsPop roomGiftRecodsPop = new RoomGiftRecodsPop(view.getContext());
            new XPopup.Builder(getContext()).enableDrag(false).asCustom(roomGiftRecodsPop).show();
        });
        mBinding.ivRoomClose.setOnClickListener(v -> {
            exitRoom();
        });
        //礼物特效开关
        mBinding.llEffectsSwitch.setOnClickListener(v -> {
            RoomDataManager.getInstance().setOpenGiftEffect(!RoomDataManager.getInstance().isOpenGiftEffect());
            mBinding.llEffectsSwitch.setSelected(!RoomDataManager.getInstance().isOpenGiftEffect());
            mBinding.svga.setShowEffectSwitch(RoomDataManager.getInstance().isOpenGiftEffect());
        });
        //更多设置
        mBinding.ivMoreSetting.setOnClickListener(v -> {
            RoomMorePop morePop = new RoomMorePop(getContext(), this);
            new XPopup.Builder(getContext()).asCustom(morePop).show();
        });
        //心愿单-（主播，用户查看弹窗不同）
        mBinding.ivWish.setOnClickListener(v -> {
            int userIdentity = RoomDataManager.getInstance().getRoomDetails().getUserIdentity();
            if (userIdentity > 0) {
                UserWishPop userWishPop = new UserWishPop(getContext());
                new XPopup.Builder(getContext()).asCustom(userWishPop).show();
            } else {
                WishPop wishPop = new WishPop(getContext());
                new XPopup.Builder(getContext()).asCustom(wishPop).show();
            }
        });
        //添加快捷回复语
        mBinding.ivAddMessage.setOnClickListener(v -> {
            AddShortcutPop addShortcutPop = new AddShortcutPop(getContext(), null, content -> {
                if (listener != null) {
                    listener.addShort(content);
                }
            });
            new XPopup.Builder(getContext()).asCustom(addShortcutPop).show();
        });
        //音乐
        mBinding.flMusic.setOnClickListener(v -> {
            if (listener != null) {
                listener.getPlayMusicList();
            }
        });
        //提前结束pk
        mBinding.tvEndPk.setOnClickListener(v -> {
            if (RoomDataManager.getInstance().isPKMode()) {
                EndPkPop endPkPop = new EndPkPop(v.getContext());
                new XPopup.Builder(getContext()).enableDrag(false).autoFocusEditText(false).asCustom(endPkPop).show();
            }
//            else {
//                AppDialogUtils.showTwoBTDialog("", "确认提前结束竞拍？", "取消", "确定", () -> {
//                    if (listener != null) {
//                        listener.stopPat();
//                    }
//                });
//            }
        });
        mBinding.tvInvitePkAnchor.setOnClickListener(v -> showInviteMoreAnchors());
        mBinding.rlChatMessage.setOnClickListener(v -> {
            if (listener != null) {
                listener.showMessagePop();
            }
        });
        //申请上麦
        mBinding.llSubmitWheat.setOnClickListener(v -> {
            boolean applyWheat = RoomDataManager.getInstance().isApplyWheat();
            if (applyWheat) {
                UserWheatSubmitPop userWheatSubmitPop = new UserWheatSubmitPop(v.getContext(), new UserWheatSubmitPop.OnCancelApplyListener() {
                    @Override
                    public void onCancelApply() {
                        if (listener != null) {
                            listener.onCancelApplyWheat();
                        }
                    }

                    @Override
                    public void onUserCard(String userId) {
                        if (listener != null) {
                            listener.getUserInfo(userId);
                        }
                    }
                });
                new XPopup.Builder(getContext()).enableDrag(false).asCustom(userWheatSubmitPop).show();
            } else if (RoomDataManager.getInstance().isInWheat()) {
                if (listener != null) {
                    listener.onDownWheat(AccountManger.getInstance().getUserId(), 0);
                }
            } else {
                if (listener != null) {
                    listener.onSubmitWheat(-1);
                }
            }
        });
        //在线用户
        mBinding.llPeopleCount.setOnClickListener(v -> ActivityUtils.startActivity(RoomRankActivity.class));
        //点击主播头像
        mBinding.ivAvatar.setOnClickListener(v -> {
            if (listener != null) {
                listener.getUserInfo(RoomDataManager.getInstance().getRoomDetails().getUserId());
            }
        });
        //红包
        mBinding.clRedPackage.setOnClickListener(v -> {
            if (listener != null) {
                listener.getRedPackedList();
            }
        });
        //赠送礼物弹窗
        mBinding.ivSendGift.setOnClickListener(v -> {
            if (listener != null) {
                listener.onGiftInfo(null);
            }
        });
        //输入聊天信息
        mBinding.tvChatMessage.setOnClickListener(v -> {
            if (listener != null) {
                listener.showSendTalk(0);
            }
        });
        //表情
        mBinding.ivEmoji.setOnClickListener(v -> {
            if (listener != null) {
                listener.showSendTalk(1);
            }
        });
        //申请上麦列表
        mBinding.tvApplyWheat.setOnClickListener(v -> {
            if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0) {
                if (listener != null) {
                    listener.onSubmitWheat(-2);
                }
            }
//            ApplyWheatPop adminWheatSubmitPop = new ApplyWheatPop(v.getContext(), userId -> {
//                if (listener != null) {
//                    listener.getUserInfo(userId);
//                }
//            });
//            new XPopup.Builder(getContext()).enableDrag(false).asCustom(adminWheatSubmitPop).show();
        });
        //排行榜
        mBinding.llRanking.setOnClickListener(v -> ARouter.getInstance().build(RoutePathCommon.ACTIVITY_RANKING)
                .navigation());
        //房间公告
        mBinding.llRoomNotice.setOnClickListener(v -> {
            RoomNoticePop roomNoticePop = new RoomNoticePop(v.getContext());
            new XPopup.Builder(getContext()).enableDrag(false).asCustom(roomNoticePop).show();
        });
        //麦克风
        mBinding.ivMic.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMicroPhone();
            }
        });
        //静音
//        mBinding.ivMute.setOnClickListener(view -> RoomDataManager.getInstance().setOpenMute(!RoomDataManager.getInstance().isOpenMute()));
        //打赏礼物
        mBinding.tvGiftMessage.setOnClickListener(v -> {
            RoomGiftRecodsPop roomGiftRecodsPop = new RoomGiftRecodsPop(v.getContext());
            new XPopup.Builder(getContext()).enableDrag(false).asCustom(roomGiftRecodsPop).show();
        });
        //关注
        mBinding.tvFlow.setOnClickListener(view -> {
            if (listener != null) {
                listener.flowUser(RoomDataManager.getInstance().getRoomDetails().getUserId());
            }
        });
        updateFollowButton(RoomDataManager.getInstance().getRoomDetails() == null
                ? 0 : RoomDataManager.getInstance().getRoomDetails().getIsAtt());
        //发起拍拍
        mBinding.tvStartAuction.setOnClickListener(view -> {
            AddAuctionPop addAuctionPop = new AddAuctionPop(getContext());
            new XPopup.Builder(getContext()).enableDrag(false)
                    .autoOpenSoftInput(false)
                    .autoFocusEditText(false)
                    .asCustom(addAuctionPop).show();
        });
        //竞拍列表
        mBinding.tvAuctionList.setOnClickListener(view -> PatListActivity.start(getContext()));
    }

    /**
     * 统一刷新顶栏关注按钮的样式。
     * <p>
     * 原来只改文字（关注/已关注），背景和文字色写死在布局里，
     * 点完看起来「按钮没变化」。这里按状态切换底和前景色：
     * 未关注＝实心主色底＋深色字；已关注＝浅主色底＋描边＋主色字。
     */
    private void updateFollowButton(int isAtt) {
        if (mBinding == null || mBinding.tvFlow == null) {
            return;
        }
        boolean followed = isAtt != 0;
        mBinding.tvFlow.setText(followed ? "已关注" : "关注");
        if (followed) {
            mBinding.tvFlow.setBackgroundResource(R.drawable.shape_followed_14);
            mBinding.tvFlow.setTextColor(
                    androidx.core.content.ContextCompat.getColor(getContext(), R.color.space_accent));
        } else {
            mBinding.tvFlow.setBackgroundResource(R.drawable.shape_main_14);
            mBinding.tvFlow.setTextColor(
                    androidx.core.content.ContextCompat.getColor(getContext(), R.color.color_063A52));
        }
    }

    private void initAdapter() {
        //在线用户头像列表
        mBinding.rvOnlineUser.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                int position = parent.getChildAdapterPosition(view);
                if (position > 0) {
                    outRect.left = SizeUtils.dp2px(-12);
                }
            }
        });
        onlineUserAdapter = new OnlineUserAdapter();
        mBinding.rvOnlineUser.setAdapter(onlineUserAdapter);
        onlineUserAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                ActivityUtils.startActivity(RoomRankActivity.class);
            }
        });
        //快捷回复语列表
        mBinding.recyclerShortcut.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        roomShortcutAdapter = new RoomShortcutAdapter();
        mBinding.recyclerShortcut.setAdapter(roomShortcutAdapter);
        mBinding.recyclerShortcut.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    outRect.left = SizeUtils.dp2px(12);
                } else {
                    outRect.left = SizeUtils.dp2px(8);
                }
                if (childAdapterPosition == roomShortcutAdapter.getData().size() - 1) {
                    outRect.right = SizeUtils.dp2px(12);
                }
                outRect.top = SizeUtils.dp2px(11);
                outRect.bottom = SizeUtils.dp2px(8);
            }
        });
        mBinding.recyclerShortcut.addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener() {
            @Override
            public boolean onInterceptTouchEvent(@NonNull RecyclerView rv,
                                                 @NonNull MotionEvent e) {
                mBinding.recyclerShortcut.getParent().requestDisallowInterceptTouchEvent(
                        canScrollHorizontally(rv, e)
                );
                return super.onInterceptTouchEvent(rv, e);
            }
        });
        roomShortcutAdapter.setOnTipsClickListener((data, builder, view) -> {
            ShortcutTipsPop shortcutTipsPop = new ShortcutTipsPop(getContext(), data, type -> {
                if (type == 0) {
                    AddShortcutPop addShortcutPop = new AddShortcutPop(getContext(), data, content -> {
                        data.setWord(content);
                        listener.editShort(0, data);
                    });
                    new XPopup.Builder(getContext()).asCustom(addShortcutPop).show();
                } else if (type == 1) {
                    //删除
                    listener.editShort(1, data);
                }
            });
            builder.isDestroyOnDismiss(true)
                    .atView(view)
                    .isViewMode(true)
                    .hasShadowBg(false)
                    .popupPosition(PopupPosition.Top)
                    .asCustom(shortcutTipsPop)
                    .show();
        });
        //聊天消息列表
        mBinding.llBottom.measure(0, 0);
        roomChatMessageAdapter = new RoomChatMessageAdapter();
        mBinding.rvMessage.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        mBinding.rvMessage.setAdapter(roomChatMessageAdapter);
        // 进房后异步补拉的 1 分钟历史聊天，回来后重新绑定公屏并滚到底部
        RoomDataManager.getInstance().setChatHistoryListener(() -> {
            if (roomChatMessageAdapter == null) {
                return;
            }
            roomChatMessageAdapter.setChatData(RoomDataManager.getInstance().getChatMsgBeans());
            scrollChatToBottom();
        });
        roomChatMessageAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            CustomChatMsgBean.ChatMsgBean item = roomChatMessageAdapter.getItem(position);
            if (view.getId() == R.id.iv_message_image) {
                if (listener != null) {
                    listener.showMessageImage(item.getImgUrl());
                }
            } else if (view.getId() == R.id.tv_name || view.getId() == R.id.iv_avatar) {
                if (listener != null) {
                    listener.getUserInfo(item.getUserId());
                }
            }
        });
        roomChatMessageAdapter.setClickMessageUserListener(userId -> {
            if (listener != null) {
                listener.getUserInfo(userId);
            }
        });
        roomShortcutAdapter.setOnItemClickListener((adapter, view, position) -> {
            RoomStockListBean item = roomShortcutAdapter.getItem(position);
            String word = item.getWord();
            IMUtils.getInstance().sendChatMessage(CHAT_MSG, word);
        });
        mBinding.rvMessage.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                outRect.left = SizeUtils.dp2px(8);
                outRect.bottom = SizeUtils.dp2px(5);
            }
        });
    }

    /**
     * 格式化人气值：超长数字转成 w 缩写，已是缩写则原样返回，避免 tv_hot 显示不全。
     * 如 "12345" -> "1.23w"，"986w" -> "986w"，空值 -> "0"
     */
    private String formatHotNum(String num) {
        if (ObjectUtils.isEmpty(num)) {
            return "0";
        }
        String value = num.trim();
        // 已带 w/k 等缩写后缀，直接返回
        if (value.endsWith("w") || value.endsWith("W") || value.endsWith("k") || value.endsWith("K")) {
            return value;
        }
        try {
            long hot = Long.parseLong(value);
            if (hot >= 10000) {
                // divides 内部带 ROUND_DOWN，避免除不尽时 ArithmeticException
                // stripTrailingZeros + toPlainString 去掉尾部 0 且不使用科学计数法
                String w = BigDecimalUtils.divides(value, "10000").stripTrailingZeros().toPlainString();
                return w + "w";
            }
        } catch (NumberFormatException e) {
            // 非纯数字（如已含逗号等），原样返回
            return value;
        }
        return value;
    }

    /**
     * 初始化页面显示
     */
    private void refreshUI(RoomDetailsBean mRoomDetailsBean) {
        if (mRoomDetailsBean != null) {
            setUserIdentity();
            int roomType = mRoomDetailsBean.getRoomType();
            int defaultBg = roomType == 4 ? R.mipmap.ic_default_room_bg_1 : R.mipmap.ic_default_room_bg;
            if (backdropController != null) {
                backdropController.setDefaultRes(defaultBg);
            }
            mBinding.ivBackground.setImageResource(defaultBg);
            String userAvatar = mRoomDetailsBean.getUserAvatar();
            ImageLoader.loadNetImage(mBinding.ivAvatar.getContext(), userAvatar, R.mipmap.ava_default, mBinding.ivAvatar);
            mBinding.tvName.setText(mRoomDetailsBean.getUserName());
            mBinding.tvHot.setText(formatHotNum(mRoomDetailsBean.getPopularityNumStr()));
            mBinding.tvUserId.setText(String.format("房间号：%s", mRoomDetailsBean.getShowId()));
            mBinding.ivSex.setImageResource(mRoomDetailsBean.getSex() == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
            updateFollowButton(mRoomDetailsBean.getIsAtt());
            mBinding.tvFlow.setVisibility(AccountManger.getInstance().getUserInfo().getUserId().equals(mRoomDetailsBean.getUserId()) ? GONE : VISIBLE);
            mBinding.tvRoomNum.setText(mRoomDetailsBean.getOnlineNum());
            onlineUserAdapter.setList(mRoomDetailsBean.getUserDirectVOList());
            String upperMackApplyNum = mRoomDetailsBean.getUpperMackApplyNum();
            mBinding.viewWheatApply.setVisibility("0".equals((ObjectUtils.isEmpty(upperMackApplyNum) ? "0" : upperMackApplyNum)) ? GONE : VISIBLE);

            int hourRank = mRoomDetailsBean.getHourRank();
            if (hourRank == -1) {
                mBinding.tvHourRanking.setText("小时榜");
            } else {
                mBinding.tvHourRanking.setText("小时榜 第" + hourRank + "名");
            }

            isShowPatBt();
//            mBinding.ivMute.setSelected(RoomDataManager.getInstance().isOpenMute());
            List<CustomChatMsgBean.ChatMsgBean> chatMsgBeans = RoomDataManager.getInstance().getChatMsgBeans();
            roomChatMessageAdapter.setChatData(chatMsgBeans);
            String backdropImg = mRoomDetailsBean.getBackdropImg();
            String backdropEffects = mRoomDetailsBean.getBackdropEffects();
            if (ObjectUtils.isNotEmpty(backdropImg) || ObjectUtils.isNotEmpty(backdropEffects)) {
                loadImage(backdropImg, backdropEffects);
            } else if (backdropController != null) {
                // 切房后新房无背景时必须清掉旧房背景
                backdropController.clearToDefault();
            }
        }
    }

    /**
     * 切房前清本页残留 UI（麦位/视频/弹幕/特效/公屏），再由座位接口重建。
     */
    public void resetForRoomSwitch() {
        // 旧 RoomVideoView 已拆掉，禁止 Manager 仍回调已销毁实例
        RoomDataManager.getInstance().setLiveRoomListener(null);
        RoomDataManager.getInstance().setLocalPreviewInPk(false);
        mBinding.flRoomContent.removeAllViews();
        mBinding.flVideoContent.setVisibility(VISIBLE);
        mBinding.flVideoContent.removeAllViews();
        videoRoomView = null;
        newPKLayout = null;
        if (mBinding.dmView != null) {
            mBinding.dmView.clearRunning();
        }
        if (mBinding.enterView != null) {
            mBinding.enterView.clearRunning();
        }
        if (mBinding.gameView != null) {
            mBinding.gameView.clearRunning();
        }
        if (mBinding.topBannerView != null) {
            mBinding.topBannerView.clearRunning();
        }
        if (mBinding.giftComboView != null) {
            mBinding.giftComboView.cleanup();
        }
        if (mBinding.svga != null) {
            boolean openGift = RoomDataManager.getInstance().isOpenGiftEffect();
            mBinding.svga.setShowEffectSwitch(false);
            mBinding.svga.setShowEffectSwitch(openGift);
        }
        if (roomChatMessageAdapter != null) {
            roomChatMessageAdapter.setChatData(new ArrayList<>());
        }
        if (onlineUserAdapter != null) {
            onlineUserAdapter.setList(new ArrayList<>());
        }
        if (backdropController != null) {
            backdropController.clearToDefault();
        }
    }

    /**
     * 公屏聊天列表是否包含该屏幕坐标。
     * <p>
     * 房间 Activity 在 dispatchTouchEvent 里做上下滑切房判定，
     * 需要先知道手势是不是落在公屏上：落在公屏上时应让列表自己滚动，
     * 不能把「翻看聊天记录」误判成「切换到下一个直播间」。
     */
    public boolean isPointInChatList(float screenX, float screenY) {
        if (mBinding == null || mBinding.rvMessage == null) {
            return false;
        }
        int[] location = new int[2];
        mBinding.rvMessage.getLocationOnScreen(location);
        return screenX >= location[0]
                && screenX <= location[0] + mBinding.rvMessage.getWidth()
                && screenY >= location[1]
                && screenY <= location[1] + mBinding.rvMessage.getHeight();
    }

    /** 公屏滚到最新一条 */
    private void scrollChatToBottom() {
        if (mBinding == null || mBinding.rvMessage == null || roomChatMessageAdapter == null) {
            return;
        }
        int last = roomChatMessageAdapter.getItemCount() - 1;
        if (last >= 0) {
            mBinding.rvMessage.scrollToPosition(last);
        }
    }

    private final V2TIMConversationListener unreadListener = new V2TIMConversationListener() {
        @Override
        public void onTotalUnreadMessageCountChanged(long totalUnreadCount) {
            if (totalUnreadCount > 0) {
                mBinding.viewMessageUnread.setVisibility(VISIBLE);
            } else {
                mBinding.viewMessageUnread.setVisibility(GONE);
            }
        }
    };

    /**
     * TRTC 群聊初始化
     */
    private void joinGroup() {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();

        RoomDataManager.getInstance().setChatMsgListener((chatMsgBean, intoRoomBean) -> {
            if (!WHEAT_GIF.equals(chatMsgBean.getMessage_type()) && !BIG_GIFT_MSG_TWO.equals(chatMsgBean.getMessage_type())) {
                roomChatMessageAdapter.addItem(chatMsgBean);
            }
            if (SEND_GIFT.equals(chatMsgBean.getMessage_type()) || SEND_GIFT_PAOPAO.equals(chatMsgBean.getMessage_type())) {
                setGiftRecord(chatMsgBean.getUserName(), chatMsgBean.getReceiveName(),
                        chatMsgBean.getGiftName(), chatMsgBean.getGiftNumber(), chatMsgBean.getUserAvatar(), chatMsgBean.getGiftImage(), chatMsgBean.getGiftId(),
                        chatMsgBean.getUserId(), chatMsgBean.getReceiveUserId(), chatMsgBean.getIsMystery());
            } else if (MESSAGE_INTO_ROOM.equals(chatMsgBean.getMessage_type()) || MESSAGE_INTO_ROOM_FOLLOW.equals(chatMsgBean.getMessage_type())) {
                if (intoRoomBean != null) {
                    String enterArena = intoRoomBean.getEnter_arena();
                    String enterBanner = intoRoomBean.getEnter_banner();
                    String enterArenaName = intoRoomBean.getUser_name();
                    //爵位横幅
                    if (ObjectUtils.isNotEmpty(enterBanner) && isPlayEffects) {
                        DMBean dmBean = getDmBean(intoRoomBean, enterBanner, enterArenaName);
                        mBinding.enterView.addText(dmBean);
                    }
                    //座驾
                    if (RoomDataManager.getInstance().isOpenGiftEffect() && ObjectUtils.isNotEmpty(enterArena) && isPlayEffects) {
                        mBinding.svga.addEffect(new SvgaGiftBean(enterArena, intoRoomBean.getMd5()), true);
                    }
                }
            } else if (WHEAT_GIF.equals(chatMsgBean.getMessage_type())) {
                String userId = chatMsgBean.getUserId();
                String gifUrl = chatMsgBean.getGifUrl();
                String wheatId = chatMsgBean.getWheatId();
                if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                    RoomDataManager.getInstance().showWheatGif(wheatId, userId, gifUrl);
                }
            }
        });
        IMUtils.getInstance().setHandleCustomMsgListener(new HandleCustomMsgListener() {
            @Override
            public void upWheat(UpWheatBean upWheatBean) {
                String userId = upWheatBean.getUser_id();
                RoomDataManager.getInstance().upWheat(upWheatBean);
                BaseRoomView.this.upWheat(userId);
            }

            @Override
            public void downWheat(UpWheatBean upWheatBean) {
                String userId = upWheatBean.getUser_id();
                if (TextUtils.isEmpty(userId)) {
                    userId = upWheatBean.getUserId();
                }
                BaseRoomView.this.downWheat(userId);
                RoomDataManager.getInstance().downWheat(upWheatBean);
            }

            @Override
            public void refuseWheat(String userId, String userName) {
                if (AccountManger.getInstance().getUserId().equals(userId)) {
                    ToastUtils.showShort("拒绝了您的上麦申请");
                    RoomDataManager.getInstance().syncApplyWheatStatus(false);
                }
            }

            @Override
            public void applyWheatCount(String count) {
                mBinding.viewWheatApply.setVisibility("0".equals((ObjectUtils.isEmpty(count) ? "0" : count)) ? GONE : VISIBLE);
            }

            @Override
            public void closeRoom() {
                // 与踢人一致：主线程强制退房，避免 IM 回调线程直接 finish 失败
                post(() -> {
                    ToastUtils.showShort("直播间已关闭");
                    if (listener != null) {
                        listener.exitRoom("-1");
                    }
                });
            }

            @Override
            public void estoppel(int type, String userId, String userName) {
                RoomDataManager.getInstance().addRoomNotice(userName + (type == 1 ? " 已被禁言" : " 已解除禁言"), RoomCustomMessage.ROOM_NOTIFY);
                if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                    ToastUtils.showShort(type == 1 ? "您已被禁言" : "已解除禁言");
                    RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
                    if (details != null) {
                        details.setIsBanned(type);
                    }
                }
            }

            @Override
            public void microphone(int type, String userId, String position, String wheatId) {
                if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                    RoomDataManager dataManager = RoomDataManager.getInstance();
                    if (type == 1) {
                        // 开麦回包：无论是本人开麦还是管理端解禁，都解除禁麦门闩
                        dataManager.setMicBannedSelf(false);
                        dataManager.clearSelfMicTogglePending();
                        ToastUtils.showShort("麦克风已开启");
                    } else if (dataManager.consumeSelfMicTogglePending()) {
                        // 本人主动关麦的回包，不置禁麦门闩
                        ToastUtils.showShort("麦克风已关闭");
                    } else {
                        // 非本人发起的强制关麦 = 被禁麦，解禁前禁止本人再开麦
                        dataManager.setMicBannedSelf(true);
                        // 最小化悬浮窗时 dataListener 已卸载，停流不能依赖 UI 回调，直接停本地音频
                        TRTCCloud cloud = dataManager.getCloud();
                        if (cloud != null) {
                            cloud.stopLocalAudio();
                        }
                        ToastUtils.showShort("您已被禁麦");
                    }
                }
                RoomDataManager.getInstance().setOpenMic(userId, type == 1);
            }

            @Override
            public void sendGiftSvgaUrl(String url, String md5) {

            }

            @Override
            public void closedWheat(int type, String id) {
                RoomDataManager.getInstance().closedWheat(type, id);
            }

            @Override
            public void kickOutRoom(UpWheatBean kickOutRoom) {
                String userId = kickOutRoom.getUser_id();
                if (TextUtils.isEmpty(userId)) {
                    userId = kickOutRoom.getUserId();
                }
                boolean isSelf = AccountManger.getInstance().getUserInfo().getUserId().equals(userId);
                if (!isSelf) {
                    RoomDataManager.getInstance().downWheat(kickOutRoom);
                    return;
                }
                // 自己被踢：必须在主线程 exitRoom。
                // 禁止先发 HIDE_ROOM_WINDOW：hide(true) 会 clearData 退群并清空 roomDetails，
                // 随后 exitRoom 再 clearData 会 NPE，finish 无法执行，页面卡住且 IM 已退群。
                final String selfId = userId;
                Runnable exitTask = () -> {
                    BaseRoomView.this.downWheat(selfId);
                    ToastUtils.showShort("您已被踢出房间");
                    if (listener != null) {
                        listener.exitRoom("-1");
                    }
                };
                post(exitTask);
            }

            @Override
            public void inviteUpWheat(InviteUpWheatBean inviteUpWheatBean) {
                if (ObjectUtils.isNotEmpty(inviteUpWheatBean) && AccountManger.getInstance().getUserInfo().getUserId().equals(inviteUpWheatBean.getUser_id())) {
                    InviteWheatPop inviteWheatPop = new InviteWheatPop(ActivityUtils.getTopActivity(), inviteUpWheatBean);
                    new XPopup.Builder(getContext()).enableDrag(false).asCustom(inviteWheatPop).show();
                }
            }

            @Override
            public void roomOnline(RoomOnlineBean roomOnlineBean) {
                // 进房瞬间的推送可能是"自己加入前"生成的旧数据，忽略以免人数回退
                if (RoomDataManager.getInstance().shouldIgnoreOnlinePush()) {
                    return;
                }
                mBinding.tvRoomNum.setText(roomOnlineBean.getTotalNumber());
                RoomDataManager.getInstance().syncOnlineUsers(roomOnlineBean.getUserDirectVOList());
            }

            @Override
            public void changeWishNum(String finishWishNum, String wishNum) {
                setWishList(finishWishNum, wishNum);
            }

            @Override
            public void presideOver(String userId, String isAdmin) {
                RoomDataManager.getInstance().setAdmin(userId, isAdmin);
            }

            @Override
            public void trumpetMsg(DMBean dmBean) {
                if (RoomDataManager.getInstance().isShowDanMu()) {
                    dmBean.setType("1");
                    mBinding.dmView.addText(dmBean);
                }
            }

            @Override
            public void clearMessage() {
                ToastUtils.showShort("房主已清空公屏消息");
                RoomDataManager.getInstance().clearChatMsg();
                if (roomChatMessageAdapter != null) {
                    roomChatMessageAdapter.setChatData(RoomDataManager.getInstance().getChatMsgBeans());
                }
            }

            @Override
            public void syncWheatInfo(List<RoomSeatBean> wheatList) {
                if (ObjectUtils.isNotEmpty(wheatList)) {
                    RoomDataManager.getInstance().updateWheatData(wheatList);
                }
            }

            @Override
            public void syncOnlineUser(List<RoomDetailsBean.UserDirectVOListDTO> userDirectVOList) {
                if (userDirectVOList != null) {
                    RoomDataManager.getInstance().syncOnlineUsers(userDirectVOList);
                } else {
                    RoomDataManager.getInstance().syncOnlineUsers(new ArrayList<>());
                }
            }

            @Override
            public void intoRoom(IntoRoomBean intoRoomBean) {

            }

            @Override
            public void illEgalMsg(String msg, String userId) {
                if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId) || RoomDataManager.getInstance().getRoomDetails().getUserIdentity() != 2) {
                    AppDialogUtils.showOneBTDialog("温馨提示", msg, "已知晓", () -> {

                    });
                }
                RoomDataManager.getInstance().addRoomNotice(String.format("平台通知：%s", msg), RoomCustomMessage.ROOM_NOTIFY_ANNOUNCEMENT);
            }

            @Override
            public void screenEstoppel(int status, String userId, String userName) {
                if (!AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                    return;
                }
                if (status == 1) {
                    ToastUtils.showShort("您已被限制发言，请遵守社区规则");
                } else {
                    ToastUtils.showShort("您已解除限制发言");
                }
                RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
                if (details != null) {
                    details.setIsScreenBanned(status);
                }
            }

            @Override
            public void roomBigGiftBanner(DMBean dmBean) {
                if (ObjectUtils.isNotEmpty(dmBean) && isPlayEffects) {
                    dmBean.setCmd(dmBean.getMessageType());
                    // send_big_gift：顶部固定槽；open_peerage / big_gift：中间 enter_view
                    if (SEND_BIG_GIFT.equals(dmBean.getCmd()) && mBinding.topBannerView != null) {
                        mBinding.topBannerView.addText(dmBean);
                    } else {
                        mBinding.enterView.addText(dmBean);
                    }
                }
            }

            @Override
            public void roomGameBanner(DMBean dmBean) {
                if (ObjectUtils.isEmpty(dmBean) || mBinding.gameView == null) {
                    return;
                }
                // IM 回调线程不确定，统一切主线程再改 View
                post(() -> {
                    if (mBinding.gameView == null) {
                        return;
                    }
                    dmBean.setCmd(dmBean.getMessageType());
                    // 游戏横幅固定挂 game_view（图示「游戏通知」），勿与爵位 enter_view 混槽
                    mBinding.gameView.addText(dmBean);
                });
            }

            @Override
            public void bestApply(RoomFriendApplyBean friendApplyBean) {
                if (ObjectUtils.isNotEmpty(friendApplyBean) &&
                        friendApplyBean.getToUserId().equals(AccountManger.getInstance().getUserInfo().getUserId())) {
                    FriendApplyPop friendApplyPop = new FriendApplyPop(ActivityUtils.getTopActivity(), friendApplyBean);
                    new XPopup.Builder(getContext()).enableDrag(false).asCustom(friendApplyPop).show();
                }
            }
        });
        V2TIMManager.getConversationManager().addConversationListener(unreadListener);
    }

    private @NonNull DMBean getDmBean(IntoRoomBean intoRoomBean, String enterBanner, String enterArenaName) {
        DMBean dmBean = new DMBean();
        dmBean.setType("2");
        dmBean.setCmd(MESSAGE_INTO_ROOM);
        dmBean.setUserName(intoRoomBean.getUser_name());
        dmBean.setUserId(intoRoomBean.getUser_id());
        dmBean.setImageEffects(enterBanner);
        dmBean.setWealthImage(intoRoomBean.getWealth_image());
        dmBean.setPeerageImage(intoRoomBean.getPeerage_image());
        dmBean.setUserAvatar(intoRoomBean.getUser_head());
        if (ObjectUtils.isNotEmpty(enterArenaName)) {
            dmBean.setContent(" 乘坐" + enterArenaName + " 进入房间");
        } else {
            dmBean.setContent(" 进入房间");
        }
        return dmBean;
    }


    /**
     * 根据用户身份设置界面
     */
    private void setUserIdentity() {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails != null) {
            syncBottomWheatButtons();
            // 进房即挂直播主画面，不依赖麦位接口成功
            if (roomDetails.getRoomType() == 1) {
                RoomDataManager.getInstance().startLocalVideo();
            }
        }
    }


    /**
     * 普通语聊房视图
     *
     * @param item 麦位数
     */
    public void setWheatData(List<RoomSeatBean> item) {
        // PK 宫格承载本地预览时禁止被座位刷新拆掉，否则主画面会抢回主播画面
        boolean pkGridActive = RoomDataManager.getInstance().isLocalPreviewInPk()
                && newPKLayout != null && newPKLayout.getParent() != null;
        if (!pkGridActive) {
            mBinding.flRoomContent.removeAllViews();
            if (newPKLayout != null) {
                newPKLayout = null;
            }
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) mBinding.flRoomContent.getLayoutParams();
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails == null) {
            return;
        }
        if (item == null) {
            item = new ArrayList<>();
        }
        // 统一先写座位再挂/刷 View：退房 clearData 后 Manager 为空；子 View 点击/阶段回调常读 Manager
        RoomDataManager.getInstance().setRoomSeatBeans(item, false);
        if (roomDetails.getRoomType() == 8) {//星球房
            PlanetRoomView planetRoomView = new PlanetRoomView(getContext());
            planetRoomView.setPlanetListener(new PlanetListener() {
                @Override
                public void onPlanetClicked(String opType, String status) {
                    if (listener != null) {
                        listener.onPlanetClicked(opType, status);
                    }
                }

                @Override
                public void openSetRelation() {
                    if (listener != null) {
                        listener.openSetRelation();
                    }
                }

                @Override
                public void handFailed() {
                    if (listener != null) {
                        listener.handFailed();
                    }
                }
            });
            planetRoomView.setRoomListener(roomWheatListener);
            mBinding.flRoomContent.addView(planetRoomView);
            planetRoomView.setWheatData(item);
            if (roomDetails.getStage() == 2 || roomDetails.getStage() == 3) {
                if (listener != null) {
                    listener.queryPlantInfo();
                }
            }
        } else if (roomDetails.getRoomType() == 1) {
            if (!pkGridActive) {
                RoomDataManager.getInstance().startLocalVideo();
            }
            if (videoRoomView != null) {
                videoRoomView.refreshSeatData(item);
                if (!pkGridActive) {
                    // 座位到位后再拉主流（切房后 enterRoom/远端流可能晚于首次 startMainVideo）
                    videoRoomView.startMainVideo();
                }
            }
        } else {
            Room9View room9View = new Room9View(getContext());
            room9View.setRoomListener(roomWheatListener);
            mBinding.flRoomContent.addView(room9View);
            room9View.setWheatData(item);
        }
        if (roomDetails.getRoomType() == 4 || roomDetails.getRoomType() == 1) {
            layoutParams.height = 0;
        } else {
            layoutParams.height = item.size() <= 2 ? 0 : LayoutParams.WRAP_CONTENT;
        }
        if (roomDetails.getRoomType() == 100) {
            layoutParams.topToBottom = mBinding.clRedPackage.getId();
            if (listener != null) {
                listener.getPatDetails();
            }
        } else {
            layoutParams.topToBottom = mBinding.clRedPackage.getId();
            layoutParams.topToTop = ConstraintLayout.LayoutParams.UNSET;
        }
        mBinding.flRoomContent.setLayoutParams(layoutParams);
        if (roomDetails.getUserIdentity() == 0 && roomDetails.getRoomType() != 1) {
            mBinding.ivMusic.setVisibility(VISIBLE);
            mBinding.ivRoomType.setVisibility(VISIBLE);
        }
        syncBottomWheatButtons();
    }

    private final RoomWheatListener roomWheatListener = new RoomWheatListener() {
        @Override
        public void onUserCard(String userId) {
            if (listener != null) {
                listener.getUserInfo(userId);
            }
        }

        @Override
        public void onUserWheat(int barleyNum) {
            if (listener != null) {
                listener.onSubmitWheat(barleyNum);
            }
        }

        @Override
        public void onUserDownWheat(String userId) {
            if (listener != null) {
                listener.onDownWheat(userId);
            }
        }

        @Override
        public void onUserInviteWheat(RoomSeatBean item) {
            if (listener != null) {
                listener.onSubmitWheat(-3);
            }
        }

        @Override
        public void closedSeat(String wheatId) {
            if (listener != null) {
                listener.closedSeat(wheatId);
            }
        }

        @Override
        public void clearGiftValue(String userId) {
            if (listener != null) {
                listener.cleatGiftValue(userId);
            }
        }

        @Override
        public void switchWheat(int barleyNum) {
            if (listener != null) {
                listener.switchWheat(barleyNum);
            }
        }

        @Override
        public void onBlindTips(String tips) {
            if (listener != null) {
                listener.onBlindTips(tips);
            }
        }

        @Override
        public void buyWheat(int barleyNum, String wheatId) {
            if (listener != null) {
                listener.buyWheat(barleyNum, wheatId);
            }
        }

        @Override
        public void sendGift(RoomSeatBean roomSeatBean) {
            if (listener != null) {
                List<RoomSeatBean> roomSeatBeans = new ArrayList<>();
                roomSeatBeans.add(roomSeatBean);
                listener.onGiftInfo(roomSeatBeans, "1");
            }
        }

        @Override
        public void onMicClick(RoomSeatBean roomSeatBean) {
            if (listener != null) {
                listener.onMicroPhone();
            }
        }
    };

    /**
     * 跨房pk
     */
    private boolean canInviteMoreAnchors() {
        RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
        PkInfoBean pkInfo = RoomDataManager.getInstance().getPkInfoBean();
        return details != null
                && details.getUserIdentity() == 0
                && pkInfo != null
                && pkInfo.getPkStatus() == 2
                && pkInfo.getPkType() == 3
                && TextUtils.equals(details.getId(), pkInfo.getDirectId());
    }

    private void showInviteMoreAnchors() {
        if (!canInviteMoreAnchors()) {
            ToastUtils.showShort("只有发起多人PK的主播可以继续邀请");
            mBinding.tvInvitePkAnchor.setVisibility(GONE);
            return;
        }
        PkInfoBean pkInfo = RoomDataManager.getInstance().getPkInfoBean();
        Set<String> excludedDirectIds = new HashSet<>();
        if (ObjectUtils.isNotEmpty(pkInfo.getDirectId())) {
            excludedDirectIds.add(pkInfo.getDirectId());
        }
        if (pkInfo.getDirectPkUserList() != null) {
            for (PkInfoBean.DirectPkUserListDTO user : pkInfo.getDirectPkUserList()) {
                if (user != null && ObjectUtils.isNotEmpty(user.getDirectId())) {
                    excludedDirectIds.add(user.getDirectId());
                }
            }
        }
        SelectPkRoomPop pop = new SelectPkRoomPop(ActivityUtils.getTopActivity(),
                room -> {
                }, excludedDirectIds, InviteRoomPkBean.PLACE_MULTI_PK, 0);
        new XPopup.Builder(ActivityUtils.getTopActivity())
                .enableDrag(false)
                .autoFocusEditText(false)
                .moveUpToKeyboard(false)
                .asCustom(pop)
                .show();
    }

    private void startRoomPk() {
        boolean pkMode = RoomDataManager.getInstance().isPKMode();
        PkInfoBean pkInfoBean = RoomDataManager.getInstance().getPkInfoBean();
        if (pkMode && pkInfoBean != null) {
            if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() == 0) {
                mBinding.tvEndPk.setVisibility(VISIBLE);
            } else {
                mBinding.tvEndPk.setVisibility(GONE);
            }
            mBinding.tvInvitePkAnchor.setVisibility(canInviteMoreAnchors() ? VISIBLE : GONE);
            mBinding.llPkRule.setVisibility(GONE);
            if (newPKLayout == null) {
                // 本地预览宿主切换到 PK 宫格：主画面隐藏并卸预览（保留音频），再订宫格流
                RoomDataManager.getInstance().setLocalPreviewInPk(true);
                mBinding.flVideoContent.setVisibility(GONE);
                if (videoRoomView != null) {
                    videoRoomView.detachMainLocalPreview();
                }
                newPKLayout = new NewPKLayout(getContext());
                mBinding.flRoomContent.removeAllViews();
                mBinding.flRoomContent.addView(newPKLayout);
                mBinding.flSubContent.setVisibility(GONE);
                newPKLayout.setData(RoomDataManager.getInstance().getCloud(),
                        RoomDataManager.getInstance().getRoomDetails(), RoomDataManager.getInstance().getPkInfoBean(), new OnPkVideoListener() {
                            @Override
                            public void onMicClick(PkInfoBean.DirectPkUserListDTO roomPkSeatBean) {

                            }

                            @Override
                            public void onPkUserCardClick(PkInfoBean.DirectPkUserListDTO pkUserBean) {
                                if (listener != null && pkUserBean != null
                                        && ObjectUtils.isNotEmpty(pkUserBean.getUserId())) {
                                    listener.getUserInfo(pkUserBean.getUserId());
                                }
                            }

                            @Override
                            public void toOtherRoom(PkInfoBean.DirectPkUserListDTO videoPkRoomBean) {
                                Map<String, String> params = new HashMap<>();
                                params.put("directId", videoPkRoomBean.getDirectId());
                                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
                            }
                        });
            } else {
                // 宫格已存在时保持“宫格承载本地预览”标记，避免状态复位移回主画面
                RoomDataManager.getInstance().setLocalPreviewInPk(true);
                newPKLayout.updatePkStatus(pkInfoBean);
            }
        } else {
            RoomDataManager.getInstance().setLocalPreviewInPk(false);
            mBinding.flVideoContent.setVisibility(VISIBLE);
            if (newPKLayout != null && newPKLayout.getParent() != null) {
                ((ViewGroup) newPKLayout.getParent()).removeView(newPKLayout);
            }
            newPKLayout = null;
            mBinding.llPkRule.setVisibility(GONE);
            mBinding.tvEndPk.setVisibility(GONE);
            mBinding.tvInvitePkAnchor.setVisibility(GONE);
            List<RoomSeatBean> roomSeatBeans = new ArrayList<>(RoomDataManager.getInstance().getRoomSeatBeans());
            RoomDataManager.getInstance().setRoomSeatBeans(roomSeatBeans, true);
            // 进 PK 时 detachMainLocalPreview() 把主画面的本地预览停掉了，
            // 退出 PK 必须重新拉起来，否则主画面一直停在上一次的静态头像上，
            // 要手动关一次再开摄像头才会恢复实时画面。
            restoreMainLocalPreviewAfterPk();
        }
    }

    /**
     * PK 结束后恢复主画面本地预览。
     * 仅主播（房主）且摄像头处于开启状态时才恢复，避免把用户关掉的摄像头又打开。
     */
    private void restoreMainLocalPreviewAfterPk() {
        if (videoRoomView == null) {
            return;
        }
        if (!RoomDataManager.getInstance().isSingleLiveRoomHost()) {
            return;
        }
        if (!RoomDataManager.getInstance().isOpenCamera()) {
            return;
        }
        // 等主画面重新可见并完成布局后再起预览，避免绑定到不可见视图上
        mBinding.flVideoContent.post(() -> {
            if (videoRoomView != null && !RoomDataManager.getInstance().isLocalPreviewInPk()) {
                videoRoomView.startLocalVideo();
            }
        });
    }

    @Override
    public void onSendRedPacket(PopupWindow popupWindow, String amount, String
            peopleNum, String type, String command, String countdown, String exclusiveUserId) {
        if (listener != null) {
            listener.onSendRedPacket(popupWindow, amount, peopleNum, type, command, countdown, exclusiveUserId);
        }
    }

    @Override
    public void onGetLotteryCount() {
        if (listener != null) {
            listener.onGetLotteryCount();
        }
    }

    @Override
    public void updateSetting(String key, String value) {

    }

    @Override
    public void clearCharmValue() {
        if (listener != null) {
            listener.clearCharmValue();
        }
    }

    @Override
    public void switchAuctionRoom() {
        if (listener != null) {
            listener.toRegular(RoomDataManager.getInstance().getRoomDetails().getRoomType());
        }
    }

    @Override
    public void switchMarriageRoom() {
        int roomType = RoomDataManager.getInstance().getRoomDetails().getRoomType();
        if (roomType == 7) {
            ChangeMarriagePop changeMarriagePop = new ChangeMarriagePop(getContext(), RoomDataManager.getInstance().getRoomSeatBeans());
            new XPopup.Builder(getContext()).enableDrag(false).asCustom(changeMarriagePop).show();
        } else if (roomType == 99) {
            if (listener != null) {
                listener.toRegular(99);
            }
        }
    }

    @Override
    public void relation() {

    }

    @Override
    public void onSendGift(UserDetailsBean userDetailsBean) {
        if (listener != null) {
            listener.onGiftInfo(userDetailsBean);
        }
    }

    @Override
    public void onPrivateChat(String id, String nickname) {
        TUIC2CChatActivity.start(getContext(), id, nickname);
    }

    @Override
    public void onAtUser(String nickName, String userId) {
        if (listener != null) {
            listener.showSendTalk(3, nickName, userId);
        }
    }

    @Override
    public void onAttach() {

    }

    @Override
    public void onManagerItemClick(String userId, SettingItemBean item) {
        /**
         * 用户管理
         * case 1://禁麦
         * case 2://禁言
         * case 3://清除礼物值
         * case 4://设为管理员
         * case 5://抱TA下麦
         * case 6://踢出房间
         */
        if (listener == null) {
            return;
        }

    }

    /**
     * 抢红包
     *
     * @param popupWindow
     * @param item
     */
    public void getRedPacked(BasePopupView popupWindow, RedPacketListBean item) {
        int type = item.getParticipation();
        listener.getRedPacked(popupWindow, item);
    }

    private boolean canScrollHorizontally(RecyclerView rv, MotionEvent e) {
        return rv.canScrollHorizontally(1) || rv.canScrollHorizontally(-1);
    }


    /**
     * 设置常用语数据
     *
     * @param data
     */
    public void setStockData(List<RoomStockListBean> data) {
        if (roomShortcutAdapter != null) {
            roomShortcutAdapter.setList(data);
            mBinding.recyclerShortcut.post(() -> mBinding.recyclerShortcut.scrollToPosition(0));
        }
    }

    /**
     * 删除快捷语
     *
     * @param item
     */
    public void deleteStockSuccess(RoomStockListBean item) {
        if (roomShortcutAdapter != null) {
            roomShortcutAdapter.remove(item);
        }
    }

    /**
     * 更新快捷语
     *
     * @param item
     */
    public void updateStockSuccess(RoomStockListBean item) {
        if (roomShortcutAdapter != null) {
            roomShortcutAdapter.update(item);
        }
    }


    /**
     * 红包入口：数量角标 + 最小剩余倒计时（MM:SS）
     */
    @SuppressLint("SetTextI18n")
    public void setRedPacketList() {
        RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
        if (details != null && ObjectUtils.isNotEmpty(details.getTrigonalGameId())) {
            stopRedPacketMinCountdown();
            return;
        }
        int redPacketCount = RoomDataManager.getInstance().getRedPacketCount();
        if (redPacketCount > 0) {
            mBinding.ivRedPoint.setText(String.valueOf(redPacketCount));
            mBinding.ivRedPoint.setVisibility(VISIBLE);
            mBinding.tvRedPackageTime.setVisibility(VISIBLE);
            mBinding.clRedPackage.setVisibility(VISIBLE);
            startRedPacketMinCountdown();
        } else {
            mBinding.ivRedPoint.setText("0");
            mBinding.tvRedPackageTime.setVisibility(VISIBLE);
            stopRedPacketMinCountdown();
        }
    }

    private void startRedPacketMinCountdown() {
        stopRedPacketMinCountdown();
        refreshRedPacketMinCountdownText();
        if (findMinRedPacketRemainingMs() > 0) {
            redPacketCountdownHandler.postDelayed(redPacketCountdownRunnable, 1000);
        }
    }

    private void stopRedPacketMinCountdown() {
        redPacketCountdownHandler.removeCallbacks(redPacketCountdownRunnable);
    }

    /**
     * @return 是否仍有未结束红包（需继续调度下一秒）
     */
    private boolean tickAndRefreshRedPacketMinCountdown() {
        List<RedPacketListBean> packets = RoomDataManager.getInstance().getRedPackets();
        if (ObjectUtils.isEmpty(packets)) {
            refreshRedPacketMinCountdownText();
            return false;
        }
        for (RedPacketListBean packet : packets) {
            packet.tick();
        }
        refreshRedPacketMinCountdownText();
        return findMinRedPacketRemainingMs() > 0;
    }

    private long findMinRedPacketRemainingMs() {
        List<RedPacketListBean> packets = RoomDataManager.getInstance().getRedPackets();
        if (ObjectUtils.isEmpty(packets)) {
            return 0;
        }
        long min = Long.MAX_VALUE;
        boolean hasActive = false;
        for (RedPacketListBean packet : packets) {
            long remaining = packet.getRemainingTime();
            if (remaining > 0) {
                hasActive = true;
                if (remaining < min) {
                    min = remaining;
                }
            }
        }
        return hasActive ? min : 0;
    }

    private void refreshRedPacketMinCountdownText() {
        if (mBinding == null || mBinding.tvRedPackageTime == null) {
            return;
        }
        mBinding.tvRedPackageTime.setText(formatRedPacketEntryTime(findMinRedPacketRemainingMs()));
    }

    private String formatRedPacketEntryTime(long remainingMs) {
        if (remainingMs <= 0) {
            return "00:00";
        }
        long totalSeconds = remainingMs / 1000;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    /**
     * 设置心愿单数量
     *
     * @param data
     */
    public void setWishList(List<WishListBean> data) {
        if (ObjectUtils.isNotEmpty(RoomDataManager.getInstance().getRoomDetails().getTrigonalGameId())) {
            mBinding.ivWish.setVisibility(GONE);
            return;
        }
//        if (ObjectUtils.isEmpty(data)) {
//            mBinding.ivWish.setVisibility(RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100 ? GONE : VISIBLE);
//        } else {
//            int num = 0;
//            for (WishListBean datum : data) {
//                String nowNum = datum.getNowNum();
//                String wishNum = datum.getWishNum();
//                int compare = BigDecimalUtils.compare(nowNum, wishNum);
//                if (compare > -1) {
//                    num++;
//                }
//            }

//        }
        mBinding.ivWish.setVisibility(RoomDataManager.getInstance().getRoomDetails().getRoomType() == 100 ? GONE : VISIBLE);
    }

    public void setWishList(String finishWishNum, String wishNum) {
        if (ObjectUtils.isEmpty(wishNum)) {
            wishNum = "0";
        }
        int compare = BigDecimalUtils.compare(wishNum, "0");
//        if (RoomDataManager.getInstance().getRoomDetails().getRoomType() != 100) {
//            if (compare > 0) {
//                mBinding.ivWish.setVisibility(VISIBLE);
//            } else {
//                mBinding.ivWish.setVisibility(GONE);
//            }
//        } else {
//            mBinding.ivWish.setVisibility(GONE);
//        }
    }

    public void setLiveRoomListener(LiveRoomListener listener) {
        this.listener = listener;
    }

    public void exitRoom() {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails != null) {
            int userIdentity = roomDetails.getUserIdentity();
            int roomType = roomDetails.getRoomType();
            if (userIdentity == 0) {
                //主播
                if (roomType != 1) {
                    AppDialogUtils.showTwoBTDialog("", "确认结束当前房间直播？", "最小化", "结束房间", true, true, new CommonDialog.OnClickListener() {
                        @Override
                        public void leftOnClick() {
                            listener.exitRoom("");
                        }

                        @Override
                        public void rightOnClick() {
                            listener.closeRoom(RoomDataManager.getInstance().getRoomDetails().getId());
                        }
                    });
                } else {
                    AppDialogUtils.showTwoBTDialog("", "确认结束当前房间直播？", "再想想", "结束房间", true, true, new CommonDialog.OnClickListener() {
                        @Override
                        public void rightOnClick() {
                            listener.closeRoom(RoomDataManager.getInstance().getRoomDetails().getId());
                        }
                    });
                }
            } else {
                if (roomType != 1) {
                    AppDialogUtils.showTwoBTDialog("", "确认退出当前房间直播？", "最小化", "退出房间", true, true, new CommonDialog.OnClickListener() {

                        @Override
                        public void leftOnClick() {
                            listener.exitRoom("");
                        }

                        @Override
                        public void rightOnClick() {
                            listener.exitRoom(RoomDataManager.getInstance().getRoomDetails().getId());
                        }
                    });
                } else {
                    listener.exitRoom("");
                }
            }
        }
    }

    /**
     * 用户名片
     *
     * @param userDetailsBean
     */
    /**
     * 刷新在线人数与右上角头像列表。
     * 进房瞬间用的是预加载缓存（只含主播），必须等服务端返回真实列表后覆盖一次。
     */
    public void refreshOnlineData(String num, java.util.List<RoomDetailsBean.UserDirectVOListDTO> users) {
        android.util.Log.d("ONLINE_REFRESH", "num=" + num + " users=" + (users == null ? 0 : users.size()));
        if (mBinding == null) {
            return;
        }
        if (ObjectUtils.isNotEmpty(num)) {
            mBinding.tvRoomNum.setText(num);
            RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
            if (details != null) {
                details.setOnlineNum(num);
            }
        }
        if (users != null && !users.isEmpty()) {
            if (onlineUserAdapter != null) {
                onlineUserAdapter.setList(users);
            }
            RoomDataManager.getInstance().syncOnlineUsers(users);
        }
    }

    /**
     * 用服务端实时在线人数刷新页面显示（心跳回调使用）。
     */
    public void updateOnlineNum(String num) {
        if (mBinding == null) {
            return;
        }
        mBinding.tvRoomNum.setText(num);
        RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
        if (details != null) {
            details.setOnlineNum(num);
        }
    }

    public void showUserCardPop(UserDetailsBean userDetailsBean) {
        roomUserCardPop = new RoomUserCardPop(getContext(), userDetailsBean, BaseRoomView.this);
        new XPopup.Builder(getContext()).enableDrag(false).setPopupCallback(new SimpleCallback() {
            @Override
            public void onDismiss(BasePopupView popupView) {
                roomUserCardPop = null;
                super.onDismiss(popupView);
            }
        }).asCustom(roomUserCardPop).show();
    }

    @Override
    protected void onDetachedFromWindow() {
        onDestroyView();
        mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        super.onDetachedFromWindow();
    }

    /**
     * 销毁，清理内存
     */
    public void onDestroyView() {
        try {
            stopRedPacketMinCountdown();
            // 防串房：销毁时清空 IM 单例 listener
            IMUtils.getInstance().setHandleCustomMsgListener(null);
            if (mBinding != null) {
                if (mBinding.giftComboView != null) {
                    // cleanup 内已 cancel 回调 + 清 item + GONE；勿对 GiftComboView 本身 removeAllViews（会拆掉 ScrollView 结构）
                    mBinding.giftComboView.cleanup();
                }
                if (mBinding.svga != null) {
                    // 关闭特效开关会 removeAllEffect，销毁路径无需恢复
                    mBinding.svga.setShowEffectSwitch(false);
                }
            }
            if (backdropController != null) {
                backdropController.release();
            }
            if (newPKLayout != null) {
                newPKLayout = null;
            }
            RoomDataManager.getInstance().setLocalPreviewInPk(false);
            rotationAnimator.stopRotate();
            Glide.with(Utils.getApp()).clear(this);
            V2TIMManager.getConversationManager().removeConversationListener(unreadListener);
        } catch (Exception e) {
            LogUtils.e("BaseRoomView cleanup error", e.getMessage());
        }
    }

    private void getMyPermissions() {
        if (RoomDataManager.getInstance().getRoomDetails().getRoomType() == 1) {
            return;
        }
        XXPermissions xxPermissions = XXPermissions.with(getContext());
        xxPermissions.interceptor(new PermissionInterceptor());
        xxPermissions.permission(audioPermissionList);
        xxPermissions.request(new OnPermissionCallback() {
            @Override
            public void onGranted(List<String> permissions, boolean all) {
                if (all) {
                    TRTCCloudDef.TRTCAudioVolumeEvaluateParams params = new TRTCCloudDef.TRTCAudioVolumeEvaluateParams();
                    params.enableSpectrumCalculation = false;
                    params.enableVadDetection = true;
                    params.interval = 600;
                    TRTCCloud cloud = RoomDataManager.getInstance().getCloud();
                    if (cloud != null) {
                        cloud.enableAudioVolumeEvaluation(true, params);
                        cloud.switchRole(TRTCCloudDef.TRTCRoleAnchor);
                        cloud.startLocalAudio(TRTCCloudDef.TRTC_AUDIO_QUALITY_MUSIC);
                    }
                }
            }

            @Override
            public void onDenied(List<String> permissions, boolean never) {
                ToastUtils.showShort("您的语音已被禁止，请到设置中打开语音权限");
            }
        });
    }

    /**
     * 打赏礼物显示
     *
     * @param userName
     * @param receiveName
     * @param giftName
     * @param giftNumber
     */
    public void setGiftRecord(String userName, String receiveName, String giftName, String giftNumber,
                              String userAvatar, String giftImage, String giftId, String userId, String revicedUserId) {
        setGiftRecord(userName, receiveName, giftName, giftNumber, userAvatar, giftImage, giftId, userId, revicedUserId, 0);
    }

    public void setGiftRecord(String userName, String receiveName, String giftName, String giftNumber,
                              String userAvatar, String giftImage, String giftId, String userId,
                              String revicedUserId, int isMystery) {
        GiftComboBean giftComboBean = new GiftComboBean();
        giftComboBean.setUserAvatar(userAvatar);
        giftComboBean.setUserName(userName);
        giftComboBean.setGiftImage(giftImage);
        giftComboBean.setGiftName(giftName);
        giftComboBean.setGiftId(giftId);
        giftComboBean.setUserId(userId);
        int giftNum = 1;
        try {
            if (ObjectUtils.isNotEmpty(giftNumber)) {
                giftNum = Integer.parseInt(giftNumber.trim());
                if (giftNum <= 0) {
                    giftNum = 1;
                }
            }
        } catch (NumberFormatException ignored) {
            giftNum = 1;
        }
        giftComboBean.setGiftNum(giftNum);
        giftComboBean.setRevicedUserName(receiveName);
        giftComboBean.setRevicedUserId(revicedUserId);
        giftComboBean.setIsMystery(isMystery);
        mBinding.giftComboView.addGift(giftComboBean);
    }

    /**
     * 开启接收
     */
    public void onResume() {
        isPlayEffects = true;
        if (backdropController != null) {
            backdropController.setPlaybackEnabled(true);
        }
    }

    public void upWheat(String userId) {
        if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
            if (invitePkWaitPop != null) {
                invitePkWaitPop.dismiss();
                invitePkWaitPop = null;
            }
            syncBottomWheatButtons();
        }
    }

    public void downWheat(String userId) {
        if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
            // 单人直播主播不下麦切 Audience，避免掐主流
            if (!RoomDataManager.getInstance().isSingleLiveRoomHost()) {
                TRTCCloud cloud = RoomDataManager.getInstance().getCloud();
                if (cloud != null) {
                    // 须先停本地音视频再切 Audience：座位刷新会先把人从连麦条移除，
                    // Adapter.onUserDownWheat 再按 userId 找位会 miss，摄像头会一直开着
                    cloud.stopLocalPreview();
                    cloud.stopLocalAudio();
                    cloud.switchRole(TRTCCloudDef.TRTCRoleAudience);
                }
                // 观众下麦后复位本地开关态，避免底部按钮仍显示开着
                RoomDataManager.getInstance().resetGuestAvAfterDownWheat();
            }
            RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
            if (details != null && ObjectUtils.isEmpty(details.getTrigonalGameId())) {
                syncBottomWheatButtons();
            }
        }
    }

    /**
     * 关闭接收
     */
    public void onPause() {
        isPlayEffects = false;
        if (backdropController != null) {
            backdropController.setPlaybackEnabled(false);
        }
    }

    @NonNull
    @Override
    public Lifecycle getLifecycle() {
        return mLifecycleRegistry;
    }


    public void setPlanetState(PlanetStatusBean response) {

    }

    private void applyRoomBackdrop() {
        RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
        if (details == null) {
            return;
        }
        String backdropImg = details.getBackdropImg();
        String backdropEffects = details.getBackdropEffects();
        if (ObjectUtils.isNotEmpty(backdropImg) || ObjectUtils.isNotEmpty(backdropEffects)) {
            loadImage(backdropImg, backdropEffects);
        }
    }

    private void loadImage(String backdropImg) {
        loadImage(backdropImg, null);
    }

    private void loadImage(String backdropImg, String backdropEffects) {
        if (backdropController != null) {
            backdropController.load(backdropImg, backdropEffects);
        }
    }

    private void initGameBanner(List<GameBannerBean> gameBannerBeans) {
        if (gameBannerAdapter == null) {
            mBinding.ivGameBanner.setIndicator(new RectangleIndicator(ActivityUtils.getTopActivity()));
            gameBannerAdapter = new GameBannerAdapter(new ArrayList<>());
            mBinding.ivGameBanner.setAdapter(gameBannerAdapter);
            mBinding.ivGameBanner.addBannerLifecycleObserver(this);
            gameBannerAdapter.setOnBannerListener((data, position) -> {
                String id = data.getId();
                switch (id) {
                    case "1"://转盘
                        if (listener != null) {
                            listener.onGetLotteryCount();
                        }
                        break;
                    case "2"://海洋游戏
                        OceanGamePop oceanGamePop = new OceanGamePop(mBinding.ivGameBanner.getContext());
                        new XPopup.Builder(mBinding.ivGameBanner.getContext()).enableDrag(true).asCustom(oceanGamePop).show();
                        break;
                    case "10":
                        break;
                    case "9":
                        break;
                    case "99":
                        break;
                }
            });
        }
        gameBannerAdapter.setDatas(gameBannerBeans);
        mBinding.ivGameBanner.start();
    }
}
