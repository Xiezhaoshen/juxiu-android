package com.benben.room.activity;

import static com.benben.basecommon.bean.MessageEvent.CLOSE_LIVE_ROOM;
import static com.benben.widget.effect.RoomCustomMessage.CHAT_MSG;
import static com.benben.widget.effect.RoomCustomMessage.CHAT_MSG_AT;
import static com.benben.widget.effect.RoomCustomMessage.CHAT_MSG_IMG;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.adapter.ListBean;
import com.benben.bean.ChatRoomListBean;
import com.benben.bean.RelationListBean;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.UserDetailsBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigByGroupBean;
import com.benben.frame.base.gift.GiftCategory;
import com.benben.frame.base.gift.GiftPop;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.upload.IUploadView;
import com.benben.frame.base.upload.UpLoadPresenter;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.bean.CloseLiveBean;
import com.benben.room.bean.GameListBean;
import com.benben.room.bean.NewTurntableListBean;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.RedPacketListBean;
import com.benben.room.bean.RedPacketResultBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.RoomGiftRecordsBean;
import com.benben.room.bean.RoomStockListBean;
import com.benben.room.bean.TurntableListBean;
import com.benben.room.bean.TurntableLotteryListBean;
import com.benben.room.bean.WishListBean;
import com.benben.room.databinding.ActivityLiveRoomBinding;
import com.benben.room.inter.LiveRoomListener;
import com.benben.room.pop.ApplyWheatManagerPop;
import com.benben.room.pop.BlindTipsPop;
import com.benben.room.pop.GamePop;
import com.benben.room.pop.GetRedPacketResultPop;
import com.benben.room.pop.KSongSettingPop;
import com.benben.room.pop.PlanetRelationPop;
import com.benben.room.pop.RoomMusicPop;
import com.benben.room.pop.SendRedPacketPop;
import com.benben.room.pop.SendTalkPop;
import com.benben.room.pop.TurntablePop;
import com.benben.room.pop.WinningAudiencePop;
import com.benben.room.presenter.LiveVideoPresenter;
import com.benben.room.utils.IMUtils;
import com.benben.room.utils.RoomNavigator;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.RoomGameDataManager;
import com.benben.room.widget.room.ViewLifecycleObserver;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.pictureshow.BigImageUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.NotificationUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.interfaces.SimpleCallback;
import com.shuyu.textutillib.model.UserModel;
import com.tencent.imsdk.v2.V2TIMConversation;
import com.tencent.qcloud.tuicore.TUIConstants;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 房间
 */
public class ChatRoomActivity extends BaseMVPActivity<ActivityLiveRoomBinding> implements LiveRoomListener, LiveVideoPresenter.ILiveVideoView, IUploadView {
    private LiveVideoPresenter mPresenter;
    private UpLoadPresenter upLoadPresenter;
    private ViewLifecycleObserver viewLifecycleObserver;
    /** 本页是否已完成过一次进房 UI 绑定（用于区分 onCreate 与 onNewIntent 同房短路） */
    private boolean roomUiBound;
    private GestureDetector roomSwitchGestureDetector;
    private boolean roomSwitchRequesting;
    /** 本次手势是否起始于公屏：是则不做上下滑切房，交给列表自己滚动 */
    private boolean roomSwitchIgnoreForChatScroll;
    private final List<ChatRoomListBean> swipeRoomCache = new ArrayList<>();
    private final Map<String, RoomDetailsBean> swipeRoomDetailsCache = new LinkedHashMap<>();
    private final Set<String> swipePrefetchingRoomIds = new HashSet<>();
    private int swipeRoomCacheDirectType = Integer.MIN_VALUE;
    private boolean swipeRoomCacheLoading;
    private float roomSwitchTouchStartX;
    private float roomSwitchTouchStartY;
    private long roomSwitchTouchDownTime;
    private boolean roomSwitchGestureTriggered;
    private boolean roomSwitchPreviewShowing;
    private int roomSwitchPreviewVersion;
    private Runnable roomSwitchPreviewHideRunnable;
    private String publishedPreviewRoomId;
    /** 在线状态心跳间隔（服务端观众列表 TTL 为 300 秒，退房乱序时靠心跳快速恢复） */
    private static final long ROOM_HEARTBEAT_INTERVAL_MS = 60_000L;
    /** 在线状态心跳任务，防止异常退出后在线人数残留 */
    private Runnable roomHeartbeatRunnable;
    /** 当前心跳对应的房间 id */
    private String roomHeartbeatRoomId;

    public static void start(Context context, RoomDetailsBean response) {
        if (response == null || ObjectUtils.isEmpty(response.getId())) {
            return;
        }
        Bundle bundle1 = new Bundle();
        bundle1.putSerializable(RoomDetailsBean.ROOM_DETAILS_BEAN, response);
        Intent starter = new Intent(context, ChatRoomActivity.class);
        starter.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        starter.putExtras(bundle1);
        context.startActivity(starter);
    }

    /**
     * 打开或切换到目标房间。
     * <p>
     * 栈内已有本页：页内 {@link #switchToTargetRoom}（清 UI + 重拉座位），避免 finish 旧页导致
     * 麦位请求绑在旧 Activity 上被 AutoDispose 取消、页面不刷新。
     */
    public static void openOrSwitch(Context context, RoomDetailsBean response) {
        if (response == null || ObjectUtils.isEmpty(response.getId())) {
            return;
        }
        ChatRoomActivity existing = findAliveChatRoomActivity();
        if (existing != null) {
            existing.runOnUiThread(() -> {
                if (existing.isFinishing() || existing.isDestroyed()) {
                    start(context, response);
                    return;
                }
                RoomDetailsBean current = RoomDataManager.getInstance().getRoomDetails();
                if (current != null && response.getId().equals(current.getId())) {
                    bringChatRoomToFront(existing);
                    return;
                }
                existing.switchToTargetRoom(response);
                bringChatRoomToFront(existing);
            });
            return;
        }
        start(context, response);
    }

    @Nullable
    private static ChatRoomActivity findAliveChatRoomActivity() {
        List<Activity> list = ActivityUtils.getActivityList();
        if (list == null) {
            return null;
        }
        for (Activity activity : list) {
            if (activity instanceof ChatRoomActivity
                    && !activity.isFinishing()
                    && !activity.isDestroyed()) {
                return (ChatRoomActivity) activity;
            }
        }
        return null;
    }

    /** 仅拉回前台，不带进房 extras，避免误触发 onNewIntent 重进房。 */
    public static void bringChatRoomToFront(ChatRoomActivity room) {
        if (room == null || room.isFinishing() || room.isDestroyed()) {
            return;
        }
        Activity top = ActivityUtils.getTopActivity();
        if (top == room) {
            return;
        }
        Intent intent = new Intent(room, ChatRoomActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
        room.startActivity(intent);
    }

    public static void bringAliveChatRoomToFront() {
        ChatRoomActivity existing = findAliveChatRoomActivity();
        if (existing != null) {
            bringChatRoomToFront(existing);
        }
    }

    /**
     * 页内切房：退旧会话 → 清残留 UI → 灌新详情并重拉麦位等。
     */
    public void switchToTargetRoom(RoomDetailsBean details) {
        if (isFinishing() || isDestroyed() || details == null || ObjectUtils.isEmpty(details.getId())) {
            return;
        }
        RoomDetailsBean current = RoomDataManager.getInstance().getRoomDetails();
        if (current != null && details.getId().equals(current.getId())) {
            return;
        }
        RoomDataManager.getInstance().prepareSwitchRoom();
        if (mBinding != null && mBinding.roomView != null) {
            mBinding.roomView.resetForRoomSwitch();
        }
        applyRoomDetails(details);
        roomUiBound = true;
    }

    @Override
    protected void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);
        RoomDetailsBean roomDetailsBean = (RoomDetailsBean) intent.getSerializableExtra(RoomDetailsBean.ROOM_DETAILS_BEAN);
        if (roomDetailsBean != null && ObjectUtils.isNotEmpty(roomDetailsBean.getId())) {
            setIntent(intent);
            // CLEAR_TOP 切房：与 openOrSwitch 同路径，保证麦位重拉
            switchToTargetRoom(roomDetailsBean);
        }
        // 无 extras 的 REORDER_TO_FRONT：勿 setIntent，避免冲掉进房 extras
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_live_room;
    }

    @Override
    protected void onInitView() {
        mPresenter = new LiveVideoPresenter(this, this);
        mBinding.roomView.setLiveRoomListener(this);
        upLoadPresenter = new UpLoadPresenter();
        upLoadPresenter.setBaseView(this);
        upLoadPresenter.setContext(this);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        initRoomSwitchGesture();
        viewLifecycleObserver = new ViewLifecycleObserver(mBinding.roomView);
        getLifecycle().addObserver(viewLifecycleObserver);
        initData(getIntent());
//        getWindow().getDecorView().post(() -> {
//            boolean granted = PermissionToolUtils.isGranted(this, REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
//            if (!granted) {
//                AppDialogUtils.showTwoBTDialog("温馨提示", "为确保应用稳定运行，请将应用加入电池白名单以确保服务正常运行", "取消", "启用", new CommonDialog.OnClickListener() {
//                    @Override
//                    public void rightOnClick() {
//                        PermissionToolUtils.getInstance().requestPermission(ChatRoomActivity.this, new OnPermissionCallback() {
//                            @Override
//                            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
//                                boolean b = NotificationUtils.areNotificationsEnabled();
//                                if (!b) {
//                                    AppDialogUtils.showTwoBTDialog("温馨提示", "为确保应用稳定运行，请启用通知权限以确保服务正常运行", "取消", "去打开", new CommonDialog.OnClickListener() {
//                                        @Override
//                                        public void rightOnClick() {
//                                            AppUtils.launchAppDetailsSettings();
//                                        }
//                                    });
//                                }
//                            }
//                        }, REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
//                    }
//                });
//            } else {
//            boolean b = NotificationUtils.areNotificationsEnabled();
//            if (!b) {
//                AppDialogUtils.showTwoBTDialog("温馨提示", "为确保应用稳定运行，请启用通知权限以确保服务正常运行", "取消", "去打开", new CommonDialog.OnClickListener() {
//                    @Override
//                    public void rightOnClick() {
//                        AppUtils.launchAppDetailsSettings();
//                    }
//                });
//            }
//            }
//        });
    }

    /**
     * 初始化房间数据。
     * <p>
     * 同房短路仅用于 {@link #onNewIntent}（页已绑定过 UI）；
     * 最小化后冷启动同房必须重新 {@link #applyRoomDetails}，否则白屏/不刷新。
     */
    private void initData(Intent intent) {
        RoomDetailsBean roomDetailsBean = (RoomDetailsBean) intent.getSerializableExtra(RoomDetailsBean.ROOM_DETAILS_BEAN);
        if (roomDetailsBean == null || ObjectUtils.isEmpty(roomDetailsBean.getId())) {
            return;
        }
        RoomDetailsBean current = RoomDataManager.getInstance().getRoomDetails();
        if (roomUiBound
                && current != null
                && roomDetailsBean.getId().equals(current.getId())) {
            return;
        }
        if (current != null && !roomDetailsBean.getId().equals(current.getId())) {
            RoomDataManager.getInstance().prepareSwitchRoom();
        }
        applyRoomDetails(roomDetailsBean);
        roomUiBound = true;
    }

    /**
     * 用服务端真实数据覆盖进房时使用的预加载缓存。
     * <p>
     * 预加载为了秒开用的是 {@code joinRoom=0} 的详情，里面只有主播、没有自己；
     * 这里补一次 {@code joinRoom=1} 的请求，既把自己登记到在线列表，也拿到
     * 最新的在线人数与头像列表，避免"人数少 1"和"头像只有主播"。
     */
    private void refreshRoomDetailsQuietly(String roomId) {
        if (ObjectUtils.isEmpty(roomId)) {
            return;
        }
        ProRequest.get(this)
                .addParam("directSeedingId", roomId)
                .addParam("isAfresh", 0)
                .addParam("joinRoom", 1)
                .setUrl(BaseRequestApi.URL_CHAT_ROOM_DETAILS)
                .build()
                .postAsync(new ICallback<RoomDetailsBean>(false) {
                    @Override
                    public void onSuccess(RoomDetailsBean response) {
                        if (response == null || isFinishing() || isDestroyed() || mBinding == null) {
                            return;
                        }
                        runOnUiThread(() -> {
                            if (isFinishing() || isDestroyed() || mBinding == null) {
                                return;
                            }
                            mBinding.roomView.refreshOnlineData(
                                    response.getOnlineNum(), response.getUserDirectVOList());
                        });
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void applyRoomDetails(RoomDetailsBean roomDetailsBean) {
        roomSwitchRequesting = false;
        String id = roomDetailsBean.getId();
        RoomDataManager.getInstance().initRoom(roomDetailsBean);
        mPresenter.getStockList();
        if (ObjectUtils.isEmpty(roomDetailsBean.getTrigonalGameId())) {
            mPresenter.getRoomSeatList(id);
        }
        mPresenter.getRedPacketList(id);
        mPresenter.getWishList(id);
        mPresenter.getRoomGiftRecords();
//            mPresenter.getPlayDetail();
        mPresenter.getGameBannerList();
        loadSwipeRoomCache(roomDetailsBean.getDirectType());
        startHostLivePreview(roomDetailsBean);
        startRoomHeartbeat(roomDetailsBean.getId());
        // 进房用的是预加载缓存（只含主播），这里异步拉一次真实数据覆盖
        refreshRoomDetailsQuietly(roomDetailsBean.getId());
        completeRoomSwitchPreview();
//            mPresenter.isShowZp();
    }

    /**
     * 启动在线状态心跳。
     * <p>
     * 服务端把房间观众列表放在 Redis 并设置了 300 秒过期，客户端在房间内周期性调用
     * heartbeat 续期；用户被杀死进程 / 断网时心跳自然中断，服务端过期后在线人数自动归零，
     * 避免像以前那样永久残留历史观众。
     */
    private void startRoomHeartbeat(String roomId) {
        if (ObjectUtils.isEmpty(roomId)) {
            return;
        }
        stopRoomHeartbeat();
        roomHeartbeatRoomId = roomId;
        roomHeartbeatRunnable = new Runnable() {
            @Override
            public void run() {
                if (isFinishing() || isDestroyed() || ObjectUtils.isEmpty(roomHeartbeatRoomId)) {
                    return;
                }
                ProRequest.get(ChatRoomActivity.this)
                        .addParam("directSeedingId", roomHeartbeatRoomId)
                        .setUrl(BaseRequestApi.URL_ROOM_HEARTBEAT)
                        .build()
                        .postAsync(new ICallback<Object>(false) {
                            @Override
                            public void onSuccess(Object response) {
                                // 心跳返回最新在线人数，用于刷新页面上的人数显示
                                refreshOnlineNumFromResponse(response);
                            }

                            @Override
                            public void onFail(String errorCode, String errorMsg) {
                            }
                        });
                if (mBinding != null && roomHeartbeatRunnable != null) {
                    mBinding.getRoot().postDelayed(roomHeartbeatRunnable, ROOM_HEARTBEAT_INTERVAL_MS);
                }
            }
        };
        // 立即发一次，保证进入即续期
        if (mBinding != null) {
            mBinding.getRoot().post(roomHeartbeatRunnable);
        }
    }

    /**
     * 从心跳响应中取出 onlineNumber 并刷新页面人数。
     * 心跳是权威数据（服务端实时统计），比进房时缓存的详情更准确。
     */
    private void refreshOnlineNumFromResponse(Object response) {
        if (response == null || mBinding == null) {
            return;
        }
        try {
            com.alibaba.fastjson.JSONObject json = null;
            if (response instanceof java.util.Map) {
                json = new com.alibaba.fastjson.JSONObject((java.util.Map) response);
            } else {
                json = com.alibaba.fastjson.JSONObject.parseObject(String.valueOf(response));
            }
            if (json == null || !json.containsKey("onlineNumber")) {
                return;
            }
            int num = json.getIntValue("onlineNumber");
            // 心跳响应里带完整成员列表时一并刷新头像，避免"人数对了但头像还是旧的"
            com.alibaba.fastjson.JSONArray arr = json.getJSONArray("userDirectVOList");
            java.util.List<RoomDetailsBean.UserDirectVOListDTO> users = null;
            if (arr != null && !arr.isEmpty()) {
                users = arr.toJavaList(RoomDetailsBean.UserDirectVOListDTO.class);
            }
            final java.util.List<RoomDetailsBean.UserDirectVOListDTO> finalUsers = users;
            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed() || mBinding == null) {
                    return;
                }
                mBinding.roomView.refreshOnlineData(String.valueOf(num), finalUsers);
            });
        } catch (Exception ignored) {
        }
    }

    /**
     * 暂停心跳（保留房间 id，回到页面时可恢复）。
     */
    private void stopRoomHeartbeat() {
        if (mBinding != null && roomHeartbeatRunnable != null) {
            mBinding.getRoot().removeCallbacks(roomHeartbeatRunnable);
        }
        roomHeartbeatRunnable = null;
    }

    /**
     * 彻底结束心跳（真正退房时用）。
     */
    private void clearRoomHeartbeat() {
        stopRoomHeartbeat();
        roomHeartbeatRoomId = null;
    }

    private void startHostLivePreview(RoomDetailsBean roomDetails) {
        if (roomDetails == null || roomDetails.getRoomType() != 1
                || roomDetails.getUserIdentity() != 0
                || roomDetails.getPreviewType() != 1
                || ObjectUtils.isEmpty(roomDetails.getLivePushUrl())
                || roomDetails.getId().equals(publishedPreviewRoomId)) {
            return;
        }
        publishedPreviewRoomId = roomDetails.getId();
        mBinding.getRoot().postDelayed(() -> {
            if (isFinishing() || isDestroyed()) {
                return;
            }
            RoomDetailsBean current = RoomDataManager.getInstance().getRoomDetails();
            if (current == null || !current.getId().equals(roomDetails.getId())) {
                return;
            }
            TRTCCloud cloud = RoomDataManager.getInstance().getCloud();
            if (cloud == null) {
                publishedPreviewRoomId = null;
                return;
            }
            try {
                TRTCCloudDef.TRTCPublishTarget target = new TRTCCloudDef.TRTCPublishTarget();
                target.mode = TRTCCloudDef.TRTC_PublishBigStream_ToCdn;
                target.cdnUrlList = new ArrayList<>();
                target.cdnUrlList.add(new TRTCCloudDef.TRTCPublishCdnUrl(
                        roomDetails.getLivePushUrl(), false));

                TRTCCloudDef.TRTCStreamEncoderParam encoder =
                        new TRTCCloudDef.TRTCStreamEncoderParam();
                encoder.videoEncodedWidth = 720;
                encoder.videoEncodedHeight = 1280;
                encoder.videoEncodedFPS = 15;
                encoder.videoEncodedGOP = 2;
                encoder.videoEncodedKbps = 1500;
                encoder.audioEncodedSampleRate = TRTCCloudDef.TRTCAudioSampleRate48000;
                encoder.audioEncodedChannelNum = 1;
                encoder.audioEncodedKbps = 48;

                cloud.startPublishMediaStream(target, encoder, null);
            } catch (Exception error) {
                publishedPreviewRoomId = null;
            }
        }, 1200);
    }

    @Override
    protected void onEvent() {
    }

    private void initRoomSwitchGesture() {
        roomSwitchGestureDetector = new GestureDetector(this,
                new GestureDetector.SimpleOnGestureListener() {
                    @Override
                    public boolean onDown(MotionEvent e) {
                        return true;
                    }

                    @Override
                    public boolean onFling(MotionEvent e1, MotionEvent e2,
                                           float velocityX, float velocityY) {
                        if (e1 == null || e2 == null || roomSwitchRequesting) {
                            return false;
                        }
                        float distanceX = Math.abs(e2.getX() - e1.getX());
                        float distanceY = e2.getY() - e1.getY();
                        if (Math.abs(distanceY) < 160
                                || Math.abs(distanceY) <= distanceX * 1.25f
                                || Math.abs(velocityY) < 900) {
                            return false;
                        }
                        boolean switched = switchRoomBySwipe(distanceY < 0 ? 1 : -1);
                        if (switched) {
                            roomSwitchGestureTriggered = true;
                        }
                        return switched;
                    }
                });
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        final int actionMasked = event.getActionMasked();
        if (actionMasked == MotionEvent.ACTION_DOWN) {
            roomSwitchTouchStartX = event.getX();
            roomSwitchTouchStartY = event.getY();
            roomSwitchTouchDownTime = event.getEventTime();
            roomSwitchGestureTriggered = false;
            // 手势落在公屏上时，本次滑动用于翻看聊天记录，不参与切房
            roomSwitchIgnoreForChatScroll = mBinding != null && mBinding.roomView != null
                    && mBinding.roomView.isPointInChatList(event.getRawX(), event.getRawY());
        }
        if (roomSwitchIgnoreForChatScroll) {
            if (actionMasked == MotionEvent.ACTION_UP || actionMasked == MotionEvent.ACTION_CANCEL) {
                roomSwitchIgnoreForChatScroll = false;
            }
            return super.dispatchTouchEvent(event);
        }
        if (roomSwitchGestureDetector != null) {
            roomSwitchGestureDetector.onTouchEvent(event);
        }
        if (event.getActionMasked() == MotionEvent.ACTION_UP
                && !roomSwitchGestureTriggered
                && !roomSwitchRequesting) {
            float distanceX = Math.abs(event.getX() - roomSwitchTouchStartX);
            float distanceY = event.getY() - roomSwitchTouchStartY;
            long duration = event.getEventTime() - roomSwitchTouchDownTime;
            float switchThreshold = getResources().getDisplayMetrics().density * 100f;
            if (duration <= 900
                    && Math.abs(distanceY) >= switchThreshold
                    && Math.abs(distanceY) > distanceX * 1.25f) {
                roomSwitchGestureTriggered = switchRoomBySwipe(distanceY < 0 ? 1 : -1);
            }
        } else if (event.getActionMasked() == MotionEvent.ACTION_CANCEL) {
            roomSwitchGestureTriggered = false;
        }
        return super.dispatchTouchEvent(event);
    }

    private boolean switchRoomBySwipe(int direction) {
        if (isFinishing() || isDestroyed() || mBinding == null || roomSwitchRequesting) {
            return false;
        }
        RoomDetailsBean current = RoomDataManager.getInstance().getRoomDetails();
        if (current == null || ObjectUtils.isEmpty(current.getId()) || current.getUserIdentity() == 0) {
            return false;
        }

        final String currentId = current.getId();
        final int directType = current.getDirectType();
        if (swipeRoomCacheDirectType != directType || swipeRoomCache.isEmpty()) {
            loadSwipeRoomCache(directType);
            ToastUtils.showShort("正在准备直播间，请稍后重试");
            return true;
        }
        int currentIndex = -1;
        for (int i = 0; i < swipeRoomCache.size(); i++) {
            if (currentId.equals(swipeRoomCache.get(i).getId())) {
                currentIndex = i;
                break;
            }
        }
        if (currentIndex < 0) {
            swipeRoomCache.clear();
            loadSwipeRoomCache(directType);
            ToastUtils.showShort("正在刷新直播间列表");
            return true;
        }
        if (swipeRoomCache.size() <= 1) {
            // 列表里只有一个直播间时再滑就没有下一个了。
            // 原来这里 targetIndex 会越界，get() 抛 IndexOutOfBoundsException，
            // 表现为黑屏一下然后直接卡出直播间。
            ToastUtils.showShort("暂时没有其他直播间");
            return false;
        }
        int targetIndex = currentIndex + direction;
        if (swipeRoomCache.size() > 1) {
            if (targetIndex < 0) {
                targetIndex = swipeRoomCache.size() - 1;
            } else if (targetIndex >= swipeRoomCache.size()) {
                targetIndex = 0;
            }
        }
        ChatRoomListBean targetRoom = swipeRoomCache.get(targetIndex);
        String targetRoomId = targetRoom.getId();
        if (currentId.equals(targetRoomId)) {
            return false;
        }
        roomSwitchRequesting = true;
        RoomDetailsBean prefetchedRoom = swipeRoomDetailsCache.get(targetRoomId);
        beginRoomSwitchPreview(targetRoom, prefetchedRoom, direction);
        if (prefetchedRoom != null) {
            // 等过渡封面先完成一帧绘制，再做同步的退房/重建 UI，避免整段切换过程被卡住不可见
            final RoomDetailsBean roomToOpen = prefetchedRoom;
            mBinding.getRoot().postDelayed(() -> {
                if (!isFinishing() && !isDestroyed()) {
                    openOrSwitch(this, roomToOpen);
                }
            }, 32);
        } else {
            RoomNavigator.switchToRoom(this, targetRoomId);
            mBinding.getRoot().postDelayed(() -> roomSwitchRequesting = false, 3000);
        }
        return true;
    }

    private void loadSwipeRoomCache(int directType) {
        if (swipeRoomCacheLoading && swipeRoomCacheDirectType == directType) {
            return;
        }
        if (swipeRoomCacheDirectType == directType && !swipeRoomCache.isEmpty()) {
            RoomDetailsBean current = RoomDataManager.getInstance().getRoomDetails();
            if (current != null && current.getDirectType() == directType) {
                prefetchAdjacentRoomDetails(current.getId(), directType);
            }
            return;
        }
        swipeRoomCacheLoading = true;
        swipeRoomCacheDirectType = directType;
        ProRequest.get(this)
                .addParam("pageNum", 1)
                .addParam("pageSize", 100)
                .setUrl(BaseRequestApi.URL_CHAT_LIST)
                .build()
                .postAsync(new ICallback<ListBean<ChatRoomListBean>>(false) {
                    @Override
                    public void onSuccess(ListBean<ChatRoomListBean> response) {
                        swipeRoomCacheLoading = false;
                        if (isFinishing() || isDestroyed() || response == null
                                || response.getRows() == null) {
                            return;
                        }
                        swipeRoomCache.clear();
                        swipeRoomDetailsCache.clear();
                        for (ChatRoomListBean room : response.getRows()) {
                            if (room != null && room.getDirectType() == directType
                                    && ObjectUtils.isNotEmpty(room.getId())) {
                                swipeRoomCache.add(room);
                            }
                        }
                        RoomDetailsBean current = RoomDataManager.getInstance().getRoomDetails();
                        if (current != null) {
                            prefetchAdjacentRoomDetails(current.getId(), directType);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        swipeRoomCacheLoading = false;
                    }
                });
    }

    private void prefetchAdjacentRoomDetails(String currentRoomId, int directType) {
        int currentIndex = -1;
        for (int i = 0; i < swipeRoomCache.size(); i++) {
            if (swipeRoomCache.get(i).getId().equals(currentRoomId)) {
                currentIndex = i;
                break;
            }
        }
        if (currentIndex < 0) {
            return;
        }
        // Keep the next two pages hot so repeated vertical swipes do not fall back to a
        // list request followed by a room-details request.
        for (int distance = 1; distance <= 2; distance++) {
            prefetchRoomDetails(swipeRoomCache, currentIndex + distance, directType);
            prefetchRoomDetails(swipeRoomCache, currentIndex - distance, directType);
        }
    }

    private void prefetchRoomDetails(List<ChatRoomListBean> rooms, int index, int directType) {
        if (rooms.isEmpty() || directType != swipeRoomCacheDirectType) {
            return;
        }
        index = ((index % rooms.size()) + rooms.size()) % rooms.size();
        String roomId = rooms.get(index).getId();
        if (ObjectUtils.isEmpty(roomId)
                || swipePrefetchingRoomIds.contains(roomId)
                || swipeRoomDetailsCache.containsKey(roomId)) {
            return;
        }
        swipePrefetchingRoomIds.add(roomId);
        ProRequest.get(this)
                .addParam("directSeedingId", roomId)
                .addParam("followUserId", "")
                .addParam("isAfresh", 0)
                // 预加载只为切换时秒开，不能把当前用户计入对方房间的在线人数
                .addParam("joinRoom", 0)
                .setUrl(BaseRequestApi.URL_CHAT_ROOM_DETAILS)
                .build()
                .postAsync(new ICallback<RoomDetailsBean>(false) {
                    @Override
                    public void onSuccess(RoomDetailsBean response) {
                        swipePrefetchingRoomIds.remove(roomId);
                        if (isFinishing() || isDestroyed()
                                || response == null || ObjectUtils.isEmpty(response.getId())
                                || response.getDirectType() != directType) {
                            return;
                        }
                        swipeRoomDetailsCache.put(response.getId(), response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        swipePrefetchingRoomIds.remove(roomId);
                    }
                });
    }

    private void beginRoomSwitchPreview(ChatRoomListBean room,
                                        RoomDetailsBean details,
                                        int direction) {
        if (mBinding == null) {
            return;
        }
        final int previewVersion = ++roomSwitchPreviewVersion;
        if (roomSwitchPreviewHideRunnable != null) {
            mBinding.getRoot().removeCallbacks(roomSwitchPreviewHideRunnable);
        }
        String cover = details != null ? details.getImage() : room.getImage();
        String name = details != null ? details.getUserName() : room.getNickName();
        ImageLoader.loadNetImage(this, cover,
                R.mipmap.ic_default_room_bg, mBinding.ivRoomSwitchPreview);
        mBinding.tvRoomSwitchName.setText(ObjectUtils.isEmpty(name)
                ? "正在进入直播间" : name);

        roomSwitchPreviewShowing = true;
        mBinding.flRoomSwitchPreview.animate().cancel();
        mBinding.flRoomSwitchPreview.setVisibility(View.VISIBLE);
        mBinding.flRoomSwitchPreview.setAlpha(1f);
        float offset = getResources().getDisplayMetrics().density * 28f;
        mBinding.flRoomSwitchPreview.setTranslationY(direction > 0 ? offset : -offset);
        mBinding.flRoomSwitchPreview.animate()
                .translationY(0f)
                .setDuration(180)
                .start();

        roomSwitchPreviewHideRunnable = () -> hideRoomSwitchPreview(previewVersion);
        mBinding.getRoot().postDelayed(roomSwitchPreviewHideRunnable, 2500);
    }

    private void completeRoomSwitchPreview() {
        if (mBinding == null || !roomSwitchPreviewShowing) {
            return;
        }
        final int previewVersion = roomSwitchPreviewVersion;
        if (roomSwitchPreviewHideRunnable != null) {
            mBinding.getRoot().removeCallbacks(roomSwitchPreviewHideRunnable);
            roomSwitchPreviewHideRunnable = null;
        }
        mBinding.getRoot().postDelayed(
                () -> hideRoomSwitchPreview(previewVersion), 260);
    }

    private void hideRoomSwitchPreview(int previewVersion) {
        if (mBinding == null || previewVersion != roomSwitchPreviewVersion) {
            return;
        }
        roomSwitchPreviewShowing = false;
        mBinding.flRoomSwitchPreview.animate()
                .alpha(0f)
                .setDuration(160)
                .withEndAction(() -> {
                    if (previewVersion == roomSwitchPreviewVersion) {
                        mBinding.flRoomSwitchPreview.setVisibility(View.GONE);
                    }
                })
                .start();
    }

    @Override
    public void showMoreSettingPop() {

    }

    @Override
    public void getConfigSuccess(String group, String name, String value) {

    }

    @Override
    public void downGameWheatSuccess() {

    }

    @Override
    public void setRoomSeatList(List<RoomSeatBean> list) {
        // 只走 setWheatData（内部会 setRoomSeatBeans），避免双写
        if (mBinding == null || mBinding.roomView == null) {
            return;
        }
        mBinding.roomView.setWheatData(list);
        RoomDetailsBean details = RoomDataManager.getInstance().getRoomDetails();
        if (details == null) {
            return;
        }
        String pkId = details.getPkId();
        if (ObjectUtils.isNotEmpty(pkId)) {
            mPresenter.getPkInfo();
        }
    }

    @Override
    public void getPkInfoSuccess(PkInfoBean response) {
        RoomDataManager.getInstance().setPkInfo(response);
    }

    @Override
    public void auditRoomPK(String directId, int status) {
        mPresenter.auditRoomPK(directId, status);
    }

    @Override
    public void cancelInvite(String inviteDirectId) {
        mPresenter.cancelInvite(inviteDirectId);
    }

    @Override
    public void getRedPackedList() {
        List<RedPacketListBean> redPackets = RoomDataManager.getInstance().getRedPackets();
        if (ObjectUtils.isNotEmpty(redPackets)) {
            mPresenter.getRedPacketList(RoomDataManager.getInstance().getRoomDetails().getId(), true);
        } else {
            SendRedPacketPop pop = new SendRedPacketPop(ActivityUtils.getTopActivity());
            pop.setOnSendRedPacketListener((popupWindow, amount, peopleNum, type, command, countdown, exclusiveUserId) -> mPresenter.sendRedPacket(popupWindow, RoomDataManager.getInstance().getRoomDetails().getId(), amount, peopleNum, type, command, countdown, exclusiveUserId));
            pop.show();
        }
    }

    @Override
    public void getRedPacked(BasePopupView popupWindow, RedPacketListBean item) {
        mPresenter.getRedPacket(item);
    }

    @Override
    public void getPlayMusicList() {
        RoomMusicPop roomMusicPop = new RoomMusicPop(this);
        new XPopup.Builder(this).enableDrag(false).autoFocusEditText(false).setPopupCallback(new SimpleCallback() {
            @Override
            public void onDismiss(BasePopupView popupView) {
                RoomDataManager.getInstance().setMusicRefreshListener(null);
                super.onDismiss(popupView);
            }
        }).asCustom(roomMusicPop).show();
    }

    @Override
    public void getRedPacketSuccess(String response, RedPacketListBean item) {
        int i = BigDecimalUtils.getBigDecimal(response).stripTrailingZeros().intValue();
        GetRedPacketResultPop getRedPacketResultPop = new GetRedPacketResultPop(this, item, i);
        getRedPacketResultPop.setOnGetRedPacketResultListener(item1 -> mPresenter.getRedPacketResult(item1.getId(), 1));
        new XPopup.Builder(this).asCustom(getRedPacketResultPop).show();
    }

    @Override
    public void setRedPacketList(List<RedPacketListBean> list, boolean isOpen) {
        RoomDataManager.getInstance().addRedPackets(list, isOpen);
    }

    @Override
    public void onSendRedPacket(PopupWindow popupWindow, String amount, String peopleNum, String type, String command, String countdown, String exclusiveUserId) {
        mPresenter.sendRedPacket(popupWindow, RoomDataManager.getInstance().getRoomDetails().getId(), amount, peopleNum, type, command, countdown, exclusiveUserId);
    }

    @Override
    public void getWishListSuccess(List<WishListBean> data) {
        RoomDataManager.getInstance().syncWishList(data);
    }

    @Override
    public void onGetLotteryCount() {
        mPresenter.getTurnplateData();
    }

    @Override
    public void showMessagePop() {
        Bundle param = new Bundle();
        param.putInt(TUIConstants.TUIChat.CHAT_TYPE, V2TIMConversation.V2TIM_C2C);
        param.putString(TUIConstants.TUIChat.CHAT_ID, AccountManger.getInstance().getUserInfo().getUserId());
        param.putString(TUIConstants.TUIChat.CHAT_NAME, AccountManger.getInstance().getUserInfo().getNickname());
        routeActivity(RoutePathCommon.ACTIVITY_IMMESSAGEPOPACTIVITY, param);
    }

    @Override
    public void onSubmitWheat(int barleyNum) {
        if (barleyNum == -2 || barleyNum == -3) {
            ApplyWheatManagerPop applyWheatManagerPop = new ApplyWheatManagerPop(new ApplyWheatManagerPop.OnCancelApplyListener() {
                @Override
                public void onCancelApply() {
                    mPresenter.cancelUserSeat(RoomDataManager.getInstance().getRoomDetails().getId());
                }

                @Override
                public void onUserCard(@org.jetbrains.annotations.Nullable String userId) {
                    mPresenter.getUserInfo(userId);
                }
            }, barleyNum);
            applyWheatManagerPop.setSize(0, 0);
            applyWheatManagerPop.setShowBottom(true);
            applyWheatManagerPop.show(getSupportFragmentManager(), "applyWheatManagerPop");
        } else {
            if (RoomDataManager.getInstance().getRoomDetails().getUserIdentity() != 2) {
                mPresenter.houseSeat(RoomDataManager.getInstance().getRoomDetails().getId(), barleyNum);
            } else {
                mPresenter.userSeat(RoomDataManager.getInstance().getRoomDetails().getId(), barleyNum);
            }
        }

    }

    @Override
    public void userSeatSuccess() {
    }

    @Override
    public void onCancelApplyWheat() {
        mPresenter.cancelUserSeat(RoomDataManager.getInstance().getRoomDetails().getId());
    }

    @Override
    public void cancelUserSeatSuccess() {
        RoomDataManager.getInstance().syncApplyWheatStatus(false);
    }

    @Override
    public void onDownWheat(String userId, int type) {
        if (type == 0 && RoomDataManager.getInstance().getRoomDetails().getRoomType() == 4) {
            if (RoomDataManager.getInstance().getMyRoomSeatBean() != null && RoomDataManager.getInstance().getMyRoomSeatBean().getBarleyNum() == 0) {
                mPresenter.emceeDown();
            } else {
                mPresenter.initiativeSeat(userId, RoomDataManager.getInstance().getRoomDetails().getId(), type);
            }
        } else {
            mPresenter.initiativeSeat(userId, RoomDataManager.getInstance().getRoomDetails().getId(), type);
        }
    }

    @Override
    public void getTurnplateSuccess(TurntableListBean data, List<TurntableLotteryListBean> response) {
        if (response == null) {
            response = new ArrayList<>();
        }
        if (data == null) {
            ToastUtils.showShort("暂未开放");
            return;
        }

    }

    @Override
    public void getNewTurnplateSuccess(List<NewTurntableListBean> data) {
        if (ObjectUtils.isEmpty(data)) {
            ToastUtils.showShort("暂未开放");
            return;
        }
        TurntablePop turntablePop = new TurntablePop(this, data);
        new XPopup.Builder(this).asCustom(turntablePop).show();
    }

    @Override
    public void getRedPackageResult(String redPackageId) {
        mPresenter.getRedPacketResult(redPackageId, 1);
    }

    @Override
    public void getRedPacketResultSuccess(String id, List<RedPacketResultBean.DirectRedEnvelopeListDTO> data) {
        WinningAudiencePop winningAudiencePop = new WinningAudiencePop(this, data);
        new XPopup.Builder(this).enableDrag(false).asCustom(winningAudiencePop).show();
    }

    @Override
    public void showSendTalk(int type, String nickName, String userId) {
        if (RoomDataManager.getInstance().getRoomDetails().getIsScreenBanned() == 1) {
            ToastUtils.showShort("您已被平台限制发言");
            return;
        }
        if (RoomDataManager.getInstance().getRoomDetails().getIsBanned() == 1) {
            ToastUtils.showShort("您已被限制发言");
            return;
        }
        SendTalkPop sendTalkPop;
        if (type == 3) {
            UserModel userModel = new UserModel(nickName, userId);
            sendTalkPop = new SendTalkPop(this, userModel);
        } else {
            sendTalkPop = new SendTalkPop(this, type);
        }
        sendTalkPop.setOnDismissListener(() -> {
            KeyboardUtils.hideSoftInput(ChatRoomActivity.this);
        });
        sendTalkPop.show(getSupportFragmentManager(), "talk");
        sendTalkPop.setOnSendListener(new SendTalkPop.OnSendListener() {
            @Override
            public void onSend(int type, String content) {
                //1弹幕,2普通文本
                if (type == 1) {
                    mPresenter.sendTrumpetMsg(content);
                } else {
                    IMUtils.getInstance().sendChatMessage(CHAT_MSG, content);
                }
            }

            @Override
            public void onSendUser(UserModel userModel, String content) {
                String at = String.format("@%s", userModel.getUser_name());
                if (content.contains(at)) {
                    content = content.replace(at, "");
                    IMUtils.getInstance().sendChatMessage(CHAT_MSG_AT, content, userModel);
                }
            }

            @Override
            public void onSendImageMessage(boolean isPhoto, boolean isSystem, List<String> urls) {
                if (isPhoto) {
                    upLoadPresenter.upload(urls);
                } else {
                    for (String url : urls) {
                        if (isSystem) {
                            RoomSeatBean myRoomSeatBean = RoomDataManager.getInstance().getMyRoomSeatBean();
//                            String trigonalGameId = RoomDataManager.getInstance().getRoomDetails().getTrigonalGameId();
//                            if (ObjectUtils.isNotEmpty(myRoomSeatBean) && ObjectUtils.isEmpty(trigonalGameId)) {
                            if (ObjectUtils.isNotEmpty(myRoomSeatBean)) {
                                IMUtils.getInstance().sendWheatGif(myRoomSeatBean.getId(), url);
                            }
//                            } else {
                            IMUtils.getInstance().sendChatMessage(CHAT_MSG_IMG, url);
//                            }
                        } else {
                            IMUtils.getInstance().sendChatMessage(CHAT_MSG_IMG, url);
                        }
                    }
                }
                sendTalkPop.dismissAllowingStateLoss();
            }
        });
    }

    @Override
    public void getPatDetails() {
        mPresenter.getPatDetails();
    }

    @Override
    public void getUserInfo(String userId) {
        mPresenter.getUserInfo(userId);
    }

    @Override
    public void getUserInfoSuccess(UserDetailsBean bean) {
        mBinding.roomView.showUserCardPop(bean);
    }


    @Override
    public void closeRoom(String directSeedingId) {
        mPresenter.closeLive(directSeedingId);
    }

    @Override
    public void exitRoom(String directSeedingId) {
        Runnable task = () -> {
            if (isFinishing() || isDestroyed()) {
                return;
            }
            if ("-1".equals(directSeedingId)) {
                // 强制退房（踢人/关播）：先彻底停心跳，再清会话
                clearRoomHeartbeat();
                RoomDataManager.getInstance().clearData(true);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.HIDE_ROOM_WINDOW));
                finish();
            } else if (ObjectUtils.isEmpty(directSeedingId)) {
                // 最小化：保留 TRTC/详情，仅关页并显示小窗
                RoomDataManager.getInstance().clearData(false);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.SHOW_ROOM_WINDOW));
                finish();
            } else {
                mPresenter.exitLive(directSeedingId);
            }
        };
        if (android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) {
            task.run();
        } else {
            runOnUiThread(task);
        }
    }

    @Override
    public void exitLiveSuccess() {
        // 真正退房：彻底停心跳，否则后台还会继续把用户写回在线列表
        clearRoomHeartbeat();
        RoomDataManager.getInstance().clearData(true);
        runOnUiThread(() -> {
            if (!isFinishing() && !isDestroyed()) {
                finish();
            }
        });
    }

    @Override
    public void closeLive(CloseLiveBean response, String directSeedingId) {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
        if (roomDetails != null && ObjectUtils.isNotEmpty(roomDetails.getId())) {
            // 音频房、视频房统一展示本场结算；房间类型不能作为是否结算的判断条件
            EventBus.getDefault().post(new MessageEvent<>(CLOSE_LIVE_ROOM, roomDetails.getId()));
        }
        RoomDataManager.getInstance().clearData(true);
        runOnUiThread(() -> {
            if (!isFinishing() && !isDestroyed()) {
                finish();
            }
        });
    }

    @Override
    public void getRoomStockWordSuccess(List<RoomStockListBean> data) {
        if (data == null) {
            data = new ArrayList<>();
        }
        RoomDataManager.getInstance().updateShortcut(data);
    }

    @Override
    public void editShort(int type, RoomStockListBean data) {
        if (type == 1) {
            mPresenter.deleteStock(data.getId(), data);
        } else {
            mPresenter.updateStock(data.getId(), data.getWord(), data);
        }
    }

    @Override
    public void addShort(String text) {
        mPresenter.addStock(text);
    }

    @Override
    public void getGameList() {
        mPresenter.getRoomGameList();
    }

    @Override
    public void getGameListSuccess(List<GameListBean> response) {
        GamePop gamePop = new GamePop(this, response);
        new XPopup.Builder(ActivityUtils.getTopActivity()).enableDrag(true).asCustom(gamePop).show();
    }

    @Override
    public void addStockSuccess() {
        mPresenter.getStockList();
    }

    @Override
    public void deleteStockSuccess(RoomStockListBean item) {
        mBinding.roomView.deleteStockSuccess(item);
    }

    @Override
    public void updateStockSuccess(RoomStockListBean item) {
        mBinding.roomView.updateStockSuccess(item);
    }

    @Override
    public void onMicroPhone() {
        mPresenter.userMicrophone();
    }

    @Override
    public void onGameMicroPhone(boolean isOpen, String barleyNum) {
        if (isOpen) {
            mPresenter.openGameMic(barleyNum);
        } else {
            mPresenter.closeGameMic(barleyNum);
        }
    }

    @Override
    public void userMicrophoneSuccess() {

    }

    @Override
    public void showMessageImage(String imgUrl) {
        BigImageUtils.showBigImage(this, 0, Collections.singletonList(imgUrl), true);
    }

    @Override
    public void onGiftInfo(UserDetailsBean userDetailsBean) {
        mPresenter.getGiftList("1", userDetailsBean);
    }

    @Override
    public void onGiftInfo(List<RoomSeatBean> roomSeatBean, String type) {
        mPresenter.getGiftList(type, roomSeatBean);
    }

    @Override
    public void onGiftInfoSuccess(List<GiftCategory.GiftItem> response, List<RoomSeatBean> roomSeatBeanList) {
        RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();


        GiftPop giftPop = GiftPop.newInstance(String.valueOf(roomDetails.getRoomType()),
                roomDetails.getId(),
                RoomDataManager.getInstance().isInWheat(),
                new ArrayList<>(response), roomSeatBeanList);
        giftPop.setPkInfoProvider(new GiftPop.PkInfoProvider() {
            @Override
            public String getPkId() {
                PkInfoBean bean = RoomDataManager.getInstance().getPkInfoBean();
                return bean != null ? bean.getPkId() : "";
            }

            @Override
            public String getPkStatus() {
                PkInfoBean bean = RoomDataManager.getInstance().getPkInfoBean();
                return bean != null ? String.valueOf(bean.getPkStatus()) : "";
            }
        });
        giftPop.setSize(0, 0);
        giftPop.setShowBottom(true);
        giftPop.show(((AppCompatActivity) ActivityUtils.getTopActivity()).getSupportFragmentManager(), "giftPop");
    }

    @Override
    public void getRoomGiftRecordsSuccess(RoomGiftRecordsBean data) {
//        mBinding.roomView.setGiftRecord(data.getSendUserName(), data.getUserName(), data.getGiftName(), data.getGiftNum());
    }

    @Override
    public void setUploadPaths(List<String> path) {
        if (ObjectUtils.isNotEmpty(path)) {
            for (String image : path) {
                IMUtils.getInstance().sendChatMessage(CHAT_MSG_IMG, image);
            }
        }
    }

    @Override
    public void closedSeat(String wheatId) {
        mPresenter.closedWheat(wheatId);
    }

    @Override
    public void cleatGiftValue(String userId) {
        mPresenter.clearUserGiftNum(userId);
    }

    @Override
    public void switchWheat(int barleyNum) {
        mPresenter.updateWheat(barleyNum);
    }

    @Override
    public void clearCharmValue() {
        mPresenter.clearAllWheatValue();
    }

    @Override
    public void startGame(String userId, String gameId) {
        mPresenter.startGame();
    }

    @Override
    public void endGame() {
        mPresenter.overGame();
    }

    @Override
    public void stopGame() {
        mPresenter.stopGame();
    }

    @Override
    public void loadGameWheat() {
        mPresenter.getGameWheatList();
    }

    @Override
    public void upGameWheat(String barleyNum) {
        mPresenter.upGameWheat(barleyNum);
    }

    @Override
    public void downGameWheat(String barleyNum, String userId) {
        mPresenter.downGameWheat(barleyNum, userId);
    }

    @Override
    public void getRoomSeatData() {
        mBinding.roomView.setWishList(RoomDataManager.getInstance().getWishListBeans());
        mBinding.roomView.setRedPacketList();
        mPresenter.getRoomGiftRecords();
        mPresenter.getConfigValueRequest("turntable", "isShow");
    }

    @Override
    public void onBlindTips(String config) {
        mPresenter.getAgreementConfig("directProtocol", config);
    }

    @Override
    public void getAgreementConfigSuccess(ConfigByGroupBean response) {
        String configValue = response.getConfigValue();
        BlindTipsPop blindTipsPop = new BlindTipsPop(this, ObjectUtils.isNotEmpty(configValue) ? configValue : "");
        new XPopup.Builder(this).enableDrag(false).asCustom(blindTipsPop).show();
    }

    @Override
    public void toRegular(int roomType) {
        if (ObjectUtils.isNotEmpty(RoomGameDataManager.getInstance().getGameId())) {
            ToastUtils.showShort("正在游戏中，暂不能使用该功能");
            return;
        }
        String tips = "";
        switch (roomType) {
            case 99:
                tips = "确认将该房间转换为相亲房吗？";
                break;
            case 100:
                tips = "确认将该房间转换为原房间吗？";
                break;
            default:
                tips = "确认将该房间转换拍卖房间吗？";
        }
        AppDialogUtils.showTwoBTDialog("", tips, "取消", "确认", () -> {
            if (roomType == 99 || roomType == 100) {
                mPresenter.toRegular();
            } else {
                mPresenter.toPat();
            }
        });
    }

    @Override
    public void stopPat() {
        mPresenter.stopPat();
    }

    @Override
    public void buyWheat(int barleyNum, String wheatId) {
        mPresenter.getRadio(barleyNum, wheatId);
    }

    @Override
    public void getRadioSuccess(int barleyNum, String wheatId, String wheatPrice, String wheatDuration) {
        String wheatName = "";
        if (barleyNum == 1) {
            wheatName = "星钻麦位";
        } else if (barleyNum == 2) {
            wheatName = "黄金麦位";
        } else if (barleyNum == 3) {
            wheatName = "白银麦位";
        } else if (barleyNum == 4) {
            wheatName = "黄铜麦位";
        } else {
            wheatName = String.format("%s号麦", barleyNum);
        }
        String tips = "是否支付" + wheatPrice + "星币购买" + wheatDuration + "天" + wheatName + "？";
        AppDialogUtils.showTwoBTDialog("", tips, "取消", "确定", () -> mPresenter.buyWheat(wheatId));
    }

    @Override
    public void onPlanetClicked(String opType, String status) {
        mPresenter.startHeartConnect(opType, status);
    }

    @Override
    public void openSetRelation() {
        mPresenter.getRelationList();
    }

    @Override
    public void queryPlantInfo() {
        mPresenter.queryDirectOtherInfo(RoomDataManager.getInstance().getRoomDetails().getStage());
    }

    @Override
    public void getRelationListSuccess(List<RelationListBean> data) {
        PlanetRelationPop planetRelationPop = new PlanetRelationPop(mActivity, data);
        new XPopup.Builder(mActivity).enableDrag(false).asCustom(planetRelationPop).show();
    }

    @Override
    public void handFailed() {
        mPresenter.handFail();
    }

    @Override
    public void showSongPop() {
        KSongSettingPop kSongSettingPop = new KSongSettingPop();
        kSongSettingPop.setSize(0, 0);
        kSongSettingPop.setShowBottom(true);
        kSongSettingPop.show(getSupportFragmentManager(), "KSongSettingPop");
    }

    @Override
    public void openCamera(String wheatId) {
        mPresenter.closedCamera(wheatId);
    }

    @Override
    public void flowUser(String userId) {
        int isAtt = RoomDataManager.getInstance().getRoomDetails().getIsAtt();
        if (isAtt == 1) {
            mPresenter.cancelAttention(userId);
        } else {
            RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
            mPresenter.addAttention(userId, roomDetails == null ? "" : roomDetails.getId());
        }
    }

    @Override
    public void addAttentionSuccess() {
        RoomDataManager.getInstance().setAttention(1);
    }

    @Override
    protected void onStop() {
        super.onStop();
        // 页面不可见即停心跳：用户离开房间后不应继续占用在线名额
        stopRoomHeartbeat();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 回到房间页时恢复心跳
        if (roomUiBound && mBinding != null && ObjectUtils.isNotEmpty(roomHeartbeatRoomId)
                && roomHeartbeatRunnable == null) {
            startRoomHeartbeat(roomHeartbeatRoomId);
        }
    }

    protected void onDestroy() {
        stopRoomHeartbeat();
        if (mBinding != null) {
            if (roomSwitchPreviewHideRunnable != null) {
                mBinding.getRoot().removeCallbacks(roomSwitchPreviewHideRunnable);
                roomSwitchPreviewHideRunnable = null;
            }
            mBinding.flRoomSwitchPreview.animate().cancel();
        }
        roomSwitchPreviewVersion++;
        if (viewLifecycleObserver != null) {
            getLifecycle().removeObserver(viewLifecycleObserver);
        }
        if (mPresenter != null) {
            mPresenter = null;
        }
        if (upLoadPresenter != null) {
            upLoadPresenter = null;
        }
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        super.onDestroy();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.KEYCODE_BACK) {
            mBinding.roomView.exitRoom();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
}
