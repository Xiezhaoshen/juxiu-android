package com.benben.room.widget.room;

import static com.benben.widget.effect.RoomCustomMessage.BIG_GIFT_MSG_TWO;
import static com.benben.widget.effect.RoomCustomMessage.ROOM_NOTIFY;
import static com.benben.widget.effect.RoomCustomMessage.ROOM_NOTIFY_ANNOUNCEMENT;
import static com.benben.widget.effect.RoomCustomMessage.WHEAT_GIF;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.PatEndDetailsBean;
import com.benben.bean.PatUserBean;
import com.benben.bean.RoomSeatBean;
import com.benben.bean.StartPatBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.room.bean.ChatRankingHour;
import com.benben.room.bean.CustomChatMsgBean;
import com.benben.room.bean.GameBannerBean;
import com.benben.room.bean.IntoRoomBean;
import com.benben.room.bean.InviteRoomPkBean;
import com.benben.room.bean.PkInfoBean;
import com.benben.room.bean.PlanetSetBean;
import com.benben.room.bean.PlanetStatusBean;
import com.benben.room.bean.RedPacketListBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.RoomMusicListBean;
import com.benben.room.bean.RoomStockListBean;
import com.benben.room.bean.SyncHourRankingPushBean;
import com.benben.room.bean.UpWheatBean;
import com.benben.room.bean.UserApplyWheatListBean;
import com.benben.room.bean.WishListBean;
import com.benben.room.utils.IMUtils;
import com.benben.room.utils.TRTCAudioManagerUtils;
import com.benben.room.utils.TRTCCloudUtils;
import com.benben.widget.effect.RoomCustomMessage;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;

import org.greenrobot.eventbus.EventBus;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * 语聊房数据管理
 * 功能：统一管理房间数据、处理业务逻辑、协调UI更新
 */
public class RoomDataManager {
    private static volatile RoomDataManager instance;

    // 核心数据
    private RoomDetailsBean roomDetails;
    /**
     * 进房瞬间会收到服务端推送的 room_online，但那份数据可能生成于"自己刚加入"之前，
     * 会用旧列表覆盖掉 directDetail 返回的正确列表（表现为刚进房正确、随后闪成少 1 人）。
     * 该时间戳之前到达的在线推送一律忽略。
     */
    private long ignoreOnlinePushUntil = 0L;

    /** 进房时调用，标记这段时间内的在线推送不可信 */
    public void suppressOnlinePush(long durationMs) {
        ignoreOnlinePushUntil = System.currentTimeMillis() + durationMs;
    }

    public boolean shouldIgnoreOnlinePush() {
        return System.currentTimeMillis() < ignoreOnlinePushUntil;
    }

    private PkInfoBean pkInfoBean;
    private final CopyOnWriteArrayList<RoomDetailsBean.UserDirectVOListDTO> onlineUsers = new CopyOnWriteArrayList<>();
    //快捷回复语
    private final List<RoomStockListBean> shortcuts = new ArrayList<>();
    //红包
    private final List<RedPacketListBean> redPackets = new ArrayList<>();
    //心愿单
    private final List<WishListBean> wishListBeans = new ArrayList<>();
    //麦位数据
    private final List<RoomSeatBean> roomSeatBeans = new ArrayList<>();
    //游戏麦位数据
    private final List<RoomSeatBean> gameSeatBeans = new ArrayList<>();
    //聊天
    private final List<CustomChatMsgBean.ChatMsgBean> chatMsgBeans = new ArrayList<>();
    /**
     * 每个直播间最近一次的公屏消息快照。
     * 切走再切回同一个直播间时用它恢复公屏，避免「滑出去再滑回来聊天全没了」。
     */
    private final Map<String, List<CustomChatMsgBean.ChatMsgBean>> roomChatHistoryCache = new LinkedHashMap<>();
    /** 单个房间公屏快照最多保留条数 */
    private static final int CHAT_HISTORY_MAX_SIZE = 200;
    /** 进房时补拉的历史聊天时间范围（只保留 1 分钟内的） */
    /** 恢复窗口：5 分钟内的聊天都保留（用户「退出再进来」通常在这个范围内） */
    private static final long CHAT_HISTORY_RESTORE_MS = 5 * 60 * 1000L;
    /** 公屏历史恢复完成回调，供 UI 重新绑定列表 */
    private ChatHistoryListener chatHistoryListener;

    public interface ChatHistoryListener {
        void onChatHistoryRestored();
    }

    public void setChatHistoryListener(ChatHistoryListener listener) {
        this.chatHistoryListener = listener;
    }
    // 状态管理
    private boolean isPKMode = false;
    private volatile boolean multiPkMode = false;
    private final Set<String> multiPkInvitedDirectIds = new CopyOnWriteArraySet<>();
    private final Set<String> multiPkAcceptedDirectIds = new CopyOnWriteArraySet<>();
    private final Set<String> multiPkRejectedDirectIds = new CopyOnWriteArraySet<>();
    /**
     * PK 宫格已接管本地预览：主画面禁止再 startLocalPreview 抢流
     */
    private volatile boolean localPreviewInPk = false;
    private boolean isApplyWheat = false;
    //开关控制
    private boolean isShowDanMu = true;
    private boolean isOpenGiftEffect = true;
    private boolean isOpenMic = true;
    private boolean isOpenCamera = true;
    private boolean isOpenMute = false;
    private boolean isShowTurntable = false;
    /**
     * 有麦位开关摄像：HTTP 成功前快照目标态，避免单人直播无 open/close IM 时 UI/推流不落态
     */
    private int pendingCameraTarget = -1;
    /**
     * 本人被管理端禁麦门闩：仅 IM close_wheat 非本人发起时置位，open_wheat/下麦/退房/切房复位
     */
    private boolean micBannedSelf = false;
    /**
     * 本人主动开关麦请求在途：用于区分 IM close_wheat 是自己点的还是被管理端禁麦
     */
    private boolean selfMicTogglePending = false;
    // 监听系统
    private LiveRoomListener roomListener;
    private RoomMusicListener musicListener;
    private RoomMusicRefreshListener musicRefreshListener;
    private DataStateListener dataListener;
    private ChatMsgListener chatMsgListener;
    private RoomMusicListBean musicBean;
    private GameListener gameListener;
    private final Handler mMainHandler = new Handler(Looper.getMainLooper());
    /**
     * TRTC/IM 会话是否仍有效；防止 clearData 重复销毁并经 getCloud() 误新建实例
     */
    private volatile boolean avSessionActive = false;

    private RoomDataManager() {

    }

    public static RoomDataManager getInstance() {
        if (instance == null) {
            synchronized (RoomDataManager.class) {
                if (instance == null) {
                    instance = new RoomDataManager();
                }
            }
        }
        return instance;
    }

    //================ 核心数据操作 ================//
    public void initRoom(RoomDetailsBean details) {
        normalizeLiveHostDetails(details);
        // 切换到别的房间时，清掉上一个房间残留的 PK 状态，
        // 否则在新房间里还会继续显示别人正在进行的 PK
        String newRoomId = details == null ? null : details.getId();
        String oldRoomId = roomDetails == null ? null : roomDetails.getId();
        if (ObjectUtils.isNotEmpty(newRoomId) && !newRoomId.equals(oldRoomId)) {
            pkInfoBean = null;
            isPKMode = false;
            setMultiPkMode(false);
            notifyDataChange(() -> {
                if (dataListener != null) {
                    dataListener.setPkInfo();
                }
                if (roomListener != null) {
                    roomListener.setPkInfo();
                }
            });
        }
        if (details != null && details.getRoomType() == 1 && details.getUserIdentity() == 0) {
            // 开播主播默认开摄像/开麦，避免麦位缺省把主流掐掉
            isOpenCamera = true;
            isOpenMic = true;
        }
        joinRoom(details);
        this.roomDetails = details;
        // 进房后 6 秒内忽略 IM 在线推送，避免旧列表覆盖 directDetail 的正确结果
        suppressOnlinePush(6000L);
        if (ObjectUtils.isEmpty(chatMsgBeans)) {
            CustomChatMsgBean.ChatMsgBean chatMsgBean = new CustomChatMsgBean.ChatMsgBean();
            chatMsgBean.setMessage_type(RoomCustomMessage.ROOM_NOTIFY_ANNOUNCEMENT);
            chatMsgBean.setContent(roomDetails.getDirectNotice());
            chatMsgBeans.add(chatMsgBean);
            CustomChatMsgBean.ChatMsgBean chatMsgBean1 = new CustomChatMsgBean.ChatMsgBean();
            chatMsgBean1.setMessage_type(RoomCustomMessage.ROOM_NOTIFY);
            chatMsgBean1.setContent(roomDetails.getAnnouncement());
            chatMsgBeans.add(chatMsgBean1);
        }
        refreshUI(details);
        syncOnlineUsers(details.getUserDirectVOList());
        // 公屏里还没有真实聊天（只恢复了本地的公告或空）时，从 IM 补拉最近 1 分钟的记录
        if (!hasRealChatMsg()) {
            loadRecentChatHistory(details.getId());
        }
    }

    /**
     * 把当前公屏快照存档，供切回该房间时恢复。
     */
    private void snapshotChatHistory(String roomId) {
        if (ObjectUtils.isEmpty(roomId)) {
            return;
        }
        if (ObjectUtils.isEmpty(chatMsgBeans)) {
            roomChatHistoryCache.remove(roomId);
            return;
        }
        List<CustomChatMsgBean.ChatMsgBean> copy = new ArrayList<>(chatMsgBeans);
        if (copy.size() > CHAT_HISTORY_MAX_SIZE) {
            copy = new ArrayList<>(copy.subList(copy.size() - CHAT_HISTORY_MAX_SIZE, copy.size()));
        }
        roomChatHistoryCache.put(roomId, copy);
        // 缓存只保留少量房间，避免长期驻留占用内存
        while (roomChatHistoryCache.size() > 10) {
            String oldest = roomChatHistoryCache.keySet().iterator().next();
            roomChatHistoryCache.remove(oldest);
        }
    }

    /**
     * 公屏里是否已经有真实聊天（公告类不算）。
     */
    private boolean hasRealChatMsg() {
        for (CustomChatMsgBean.ChatMsgBean item : chatMsgBeans) {
            if (item == null) {
                continue;
            }
            String type = item.getMessage_type();
            if (ObjectUtils.isNotEmpty(type)
                    && !ROOM_NOTIFY.equals(type)
                    && !ROOM_NOTIFY_ANNOUNCEMENT.equals(type)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 从 IM 漫游消息补拉最近 1 分钟的公屏聊天。
     */
    private void loadRecentChatHistory(String roomId) {
        if (ObjectUtils.isEmpty(roomId)) {
            return;
        }
        IMUtils.getInstance().loadRecentGroupChatMsg(roomId, CHAT_HISTORY_RESTORE_MS,
                beans -> {
                    if (ObjectUtils.isEmpty(beans)) {
                        return;
                    }
                    // 期间可能又切到别的房间了，结果作废
                    String currentRoomId = roomDetails == null ? null : roomDetails.getId();
                    if (!roomId.equals(currentRoomId)) {
                        return;
                    }
                    synchronized (RoomDataManager.this) {
                        List<CustomChatMsgBean.ChatMsgBean> merged = new ArrayList<>(beans);
                        merged.addAll(chatMsgBeans);
                        chatMsgBeans.clear();
                        chatMsgBeans.addAll(merged);
                    }
                    if (chatHistoryListener != null) {
                        chatHistoryListener.onChatHistoryRestored();
                    }
                });
    }


    /**
     * 刷新页面主数据
     *
     * @param roomDetailsBean
     */
    public synchronized void refreshUI(RoomDetailsBean roomDetailsBean) {
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onRefreshUI(roomDetailsBean);
            }
        });
    }

    /**
     * 开启预览
     */
    public synchronized void startLocalVideo() {
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.startLocalVideo();
            }
        });
    }

    /**
     * 更新人气值
     *
     * @param popularityNum
     */
    public void setPopularityNum(String popularityNum) {
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onSyncPopularityNum(popularityNum);
            }
        });
    }

    /**
     * 礼物动画
     *
     * @param svga
     * @param md5
     */
    public synchronized void sendGiftSvgaUrl(String svga, String md5) {
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.sendGiftSvgaUrl(svga, md5);
            }
        });
    }

    /**
     * 在线用户列表更新
     *
     * @param users
     */
    public synchronized void syncOnlineUsers(List<RoomDetailsBean.UserDirectVOListDTO> users) {
        if (shouldIgnoreOnlinePush()) {
            return;
        }
        onlineUsers.clear();
        if (ObjectUtils.isNotEmpty(users)) {
            onlineUsers.addAll(users);
        }
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onOnlineUsersChanged();
            }
        });
    }

    //================ 麦位管理 ================//
    public void syncApplyWheatStatus(boolean isApplyWheat) {
        this.isApplyWheat = isApplyWheat;
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onApplyWheatStatus(isApplyWheat);
            }
        });
    }

    public void setRoomSeatBeans(List<RoomSeatBean> roomSeatBeans, boolean isRefresh) {
        if (ObjectUtils.isEmpty(roomSeatBeans)) {
            return;
        }
        this.roomSeatBeans.clear();
        this.roomSeatBeans.addAll(roomSeatBeans);
        if (isRefresh) {
            notifyDataChange(() -> {
                if (dataListener != null) {
                    dataListener.onRefreshWheat(this.roomSeatBeans);
                }
            });
        }
        RoomSeatBean myRoomSeatBean = getMyRoomSeatBean();
        boolean liveHost = isSingleLiveRoomHost();
        if (myRoomSeatBean != null) {
            // wheatList 常缺 isOpen（Gson→0）：已在麦且本地仍开时勿误关推流
            if (myRoomSeatBean.getIsOpen() == 1 || (liveHost && isOpenMic)) {
                isOpenMic = true;
                if (myRoomSeatBean.getIsOpen() != 1) {
                    myRoomSeatBean.setIsOpen(1);
                }
            } else {
                isOpenMic = false;
            }
            // 本人摄像认 Manager，刷座/首次连麦勿用 barley 脏 isCamera 与底部按钮拧巴
            myRoomSeatBean.setIsCamera(isOpenCamera ? 1 : 0);
        } else if (!liveHost) {
            // 单人直播主播可不在 barley_list，勿当观众关麦/关摄像
            // 普通观众已不在麦：复位麦/摄像态，避免下麦后仍显示开着
            isOpenMic = false;
            isOpenCamera = false;
        }
        final boolean showMic = myRoomSeatBean != null || liveHost;
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onMicStatus(isOpenMic);
                dataListener.setMicShow(showMic);
            }
            if (roomListener != null && roomDetails != null && roomDetails.getRoomType() == 1) {
                // 连麦条与内存座位对齐（退房残留 / 拉座晚到 / 最小化回房）
                roomListener.refreshLiveSeatList(new ArrayList<>(this.roomSeatBeans));
                roomListener.onMicStatus("", isOpenMic);
            }
        });
    }

    /**
     * 单人直播主播：roomType==1 且（身份为房主 或 userId 匹配）
     */
    public boolean isSingleLiveRoomHost() {
        if (roomDetails == null || roomDetails.getRoomType() != 1) {
            return false;
        }
        if (roomDetails.getUserIdentity() == 0) {
            return true;
        }
        String selfId = AccountManger.getInstance().getUserId();
        return ObjectUtils.isNotEmpty(selfId) && selfId.equals(roomDetails.getUserId());
    }

    /**
     * 开播/进房兜底：仅对「看起来像主播」的详情纠正 roomType / 身份 / userId。
     * 禁止对普通观众强制 userIdentity=0。
     */
    public void normalizeLiveHostDetails(RoomDetailsBean details) {
        if (details == null) {
            return;
        }
        String selfId = AccountManger.getInstance().getUserId();
        boolean looksLikeHost = details.getUserIdentity() == 0
                || (ObjectUtils.isNotEmpty(selfId) && selfId.equals(details.getUserId()));
        if (!looksLikeHost) {
            return;
        }
        if (details.getRoomType() == 0) {
            details.setRoomType(1);
        }
        if (details.getRoomType() == 1) {
            details.setUserIdentity(0);
            if (ObjectUtils.isEmpty(details.getUserId()) && ObjectUtils.isNotEmpty(selfId)) {
                details.setUserId(selfId);
            }
        }
    }

    /**
     * 清空麦位
     *
     * @param barleyList
     */
    public synchronized void emceeDown(List<RoomSeatBean> barleyList) {
        setRoomSeatBeans(barleyList, false);
        notifyDataChange(() -> {
            if (roomListener != null) {
                roomListener.clearAllWheat(barleyList);
            }
        });
    }

    /**
     * 游戏麦位上麦
     *
     * @param upWheatBean
     */
    public synchronized void upGameWheat(UpWheatBean upWheatBean) {
        List<RoomSeatBean> wheatList = upWheatBean.getWheatList();
        setGameWheatData(wheatList, false);
        this.isApplyWheat = false;
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.upGameWheat(upWheatBean);
            String userId = upWheatBean.getUser_id();
            if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                if (dataListener != null) dataListener.onApplyWheatStatus(isApplyWheat);
            }
        });
    }

    public synchronized void downGameWheat(UpWheatBean upWheatBean) {
        List<RoomSeatBean> wheatList = upWheatBean.getWheatList();
        setGameWheatData(wheatList, false);
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.downGameWheat(upWheatBean);
        });
    }

    /**
     * 设置游戏麦位数据
     *
     * @param data
     */
    public synchronized void setGameWheatData(List<RoomSeatBean> data, boolean isRefresh) {
        gameSeatBeans.clear();
        if (ObjectUtils.isNotEmpty(data)) {
            gameSeatBeans.addAll(data);
            if (ObjectUtils.isNotEmpty(roomDetails.getTrigonalGameId()) && isRefresh) {
                notifyDataChange(() -> {
                    if (dataListener != null) {
                        dataListener.onGameWheatData(gameSeatBeans);
                    }
                });
            }
            RoomSeatBean myGameSeatBean = getMyGameSeatBean();
            if (myGameSeatBean != null) {
                isOpenMic = myGameSeatBean.getIsOpen() == 1;
            } else {
                isOpenMic = false;
            }
            notifyDataChange(() -> {
                if (dataListener != null) {
                    dataListener.onMicStatus(isOpenMic);
                }
            });
            notifyDataChange(() -> {
                if (dataListener != null) {
                    dataListener.setMicShow(myGameSeatBean != null);
                }
            });
        }
    }

    /**
     * 查找空闲游戏麦位
     *
     * @return
     */
    public String findEmptyMicIndex() {
        if (ObjectUtils.isNotEmpty(gameSeatBeans)) {
            for (RoomSeatBean gameSeatBean : gameSeatBeans) {
                if (ObjectUtils.isEmpty(gameSeatBean.getUserId())) {
                    return String.valueOf(gameSeatBean.getBarleyNum());
                }
            }
        }
        return null;
    }

    /**
     * 是否在游戏麦位上
     *
     * @return
     */
    public RoomSeatBean getMyGameSeatBean() {
        String userId = AccountManger.getInstance().getUserId();
        RoomSeatBean myRoomSeatBean = null;
        for (RoomSeatBean datum : gameSeatBeans) {
            if (userId.equals(datum.getUserId())) {
                myRoomSeatBean = datum;
                break;
            }
        }
        return myRoomSeatBean;
    }

    public synchronized void updateWheatData(List<RoomSeatBean> data) {
        this.roomSeatBeans.clear();
        this.roomSeatBeans.addAll(data);
        notifyDataChange(() -> {
            if (roomListener != null) roomListener.updateWheatData(data);
        });
    }

    public synchronized void switchWheat(RoomSeatBean from, RoomSeatBean to) {
        notifyDataChange(() -> {
            if (roomListener != null) roomListener.switchWheat(from, to);
        });
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            String id = roomSeatBeans.get(i).getId();
            if (id.equals(from.getId())) {
                roomSeatBeans.set(i, from);
                break;
            }
        }
        for (int i = 0; i < roomSeatBeans.size(); i++) {
            String id = roomSeatBeans.get(i).getId();
            if (id.equals(to.getId())) {
                roomSeatBeans.set(i, to);
                break;
            }
        }
    }

    public synchronized void showWheatGif(String wheatId, String userId, String gifUrl) {
        notifyDataChange(() -> {
            if (roomListener != null) roomListener.showWheatGif(wheatId, userId, gifUrl);
        });
    }

    /**
     * 更换麦位
     *
     * @param data
     */
    public synchronized void changeWheatData(List<RoomSeatBean> data, int roomType) {
        roomDetails.setRoomType(roomType);
        String userId = AccountManger.getInstance().getUserInfo().getUserId();
        boolean isDownWheat = isDownWheat(data, roomType, userId);
        roomSeatBeans.clear();
        roomSeatBeans.addAll(data);
        notifyDataChange(() -> {
            if (dataListener != null) {
                if (getRoomDetails().getUserIdentity() != 0 && isDownWheat) {
                    dataListener.downWheat(userId);
                }
                isApplyWheat = false;
                dataListener.onApplyWheatStatus(false);
                dataListener.changeWheatData(data);
            }
        });
    }

    private boolean isDownWheat(List<RoomSeatBean> data, int roomType, String userId) {
        boolean isDownWheat = false;
        if (roomType == 99 || roomType == 100) {
            for (RoomSeatBean datum : data) {
                for (RoomSeatBean roomSeatBean : roomSeatBeans) {
                    if (ObjectUtils.isNotEmpty(roomSeatBean.getUserId()) && !datum.getUserId().equals(roomSeatBean.getUserId())) {
                        if (userId.equals(roomSeatBean.getUserId())) {
                            isDownWheat = true;
                            break;
                        }
                    }
                }
            }
        } else if (roomType == 7) {
            isDownWheat = true;
        }
        return isDownWheat;
    }

    /**
     * 星球房阶段变更
     *
     * @param planetStatusBean
     */
    public synchronized void changePlanetState(PlanetStatusBean planetStatusBean) {
        if (planetStatusBean == null) {
            return;
        }
        roomDetails.setStage(planetStatusBean.getStage());
        notifyDataChange(() -> {
            if (roomListener != null) {
                roomListener.changePlanetState(planetStatusBean);
            }
        });
    }

    /**
     * 关系设置结果
     *
     * @param planetSetBean
     */
    public synchronized void setHeartRate(PlanetSetBean planetSetBean) {
        notifyDataChange(() -> {
            if (roomListener != null) {
                roomListener.setHeartRate(planetSetBean);
            }
        });
    }

    /**
     * 牵手结果
     *
     * @param planetResult
     */
    public synchronized void setPlanetResult(PlanetStatusBean planetResult) {
        notifyDataChange(() -> {
            if (roomListener != null) {
                roomListener.setPlanetResult(planetResult);
            }
            if (dataListener != null) {
                dataListener.setPlanetResult(planetResult);
            }
        });
    }

    /**
     * 更新心动值
     *
     * @param heartRateValue
     */
    public synchronized void setCardiacValue(List<String> heartRateValue) {
        notifyDataChange(() -> {
            if (roomListener != null) {
                roomListener.setCardiacValue(heartRateValue);
            }
        });
    }

    public List<RoomSeatBean> getRoomSeatBeans() {
        if (ObjectUtils.isNotEmpty(getRoomDetails().getTrigonalGameId())) {
            return gameSeatBeans;
        }
        return roomSeatBeans;
    }

    public List<RoomSeatBean> getGameSeatBeans() {
        return gameSeatBeans;
    }

    public List<CustomChatMsgBean.ChatMsgBean> getChatMsgBeans() {
        return chatMsgBeans;
    }

    /**
     * 是否在麦位上
     *
     * @return
     */
    public boolean isInWheat() {
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            if (AccountManger.getInstance().getUserInfo().getUserId().equals(roomSeatBean.getUserId())) {
                return true;
            }
        }
        return false;
    }

    public RoomSeatBean getMyRoomSeatBean() {
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            if (AccountManger.getInstance().getUserInfo().getUserId().equals(roomSeatBean.getUserId())) {
                return roomSeatBean;
            }
        }
        return null;
    }

    /**
     * 麦位上是否有管理员或者房主
     *
     * @return
     */
    public RoomSeatBean isExit() {
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            String userId = roomSeatBean.getUserId();
            if (ObjectUtils.isNotEmpty(userId) && roomSeatBean.getUserIdentity() != 2) {
                return roomSeatBean;
            }
        }
        return null;
    }

    /**
     * 上麦
     *
     * @param upWheatBean
     */
    public synchronized void upWheat(UpWheatBean upWheatBean) {
        List<RoomSeatBean> wheatList = upWheatBean.getWheatList();
        if (ObjectUtils.isEmpty(wheatList)) {
            wheatList = upWheatBean.getBarleyList();
        }
        if (ObjectUtils.isNotEmpty(wheatList)) {
            setRoomSeatBeans(wheatList, false);
        }
        this.isApplyWheat = false;
        notifyDataChange(() -> {
            if (roomListener != null) roomListener.upWheat(upWheatBean);
            String userId = upWheatBean.getUser_id();
            if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                if (dataListener != null) dataListener.onApplyWheatStatus(isApplyWheat);
            }
        });
    }

    /**
     * 下麦
     */
    public synchronized void downWheat(UpWheatBean upWheatBean) {
        List<RoomSeatBean> wheatList = upWheatBean.getWheatList();
        if (ObjectUtils.isEmpty(wheatList)) {
            wheatList = upWheatBean.getBarleyList();
        }
        if (ObjectUtils.isNotEmpty(wheatList)) {
            setRoomSeatBeans(wheatList, false);
        }
        // 本人下麦：座位态由服务端重建，禁麦门闩随座位失效
        String downUserId = upWheatBean.getUser_id();
        if (ObjectUtils.isEmpty(downUserId)) {
            downUserId = upWheatBean.getUserId();
        }
        if (ObjectUtils.isNotEmpty(downUserId) && downUserId.equals(AccountManger.getInstance().getUserId())) {
            micBannedSelf = false;
            selfMicTogglePending = false;
        }
        notifyDataChange(() -> {
            if (roomListener != null) roomListener.onDownWheat(upWheatBean);
        });
    }

    /**
     * 是否显示发言光圈
     */
    public synchronized void setWheatAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumeInfo) {
        notifyDataChange(() -> {
            if (roomListener != null) roomListener.onShowWheatAperture(userVolumeInfo);
            if (dataListener != null) {
                dataListener.onShowWheatAperture(userVolumeInfo);
            }
        });
    }

    /**
     * 设置自动上麦
     *
     * @param automatic
     */
    public synchronized void setAutomatic(String automatic) {
        getRoomDetails().setAutomatic(automatic);
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onAutomatic("1".equals(automatic));
        });
    }

    /**
     * 设置房间公告
     *
     * @param newAnnouncement
     */
    public synchronized void setAnnouncement(String newAnnouncement) {
        String announcement = getRoomDetails().getAnnouncement();
        if (announcement.equals(newAnnouncement)) {
            return;
        }
        getRoomDetails().setAnnouncement(newAnnouncement);
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onAnnouncement(newAnnouncement);
        });
    }

    /**
     * 设置房间标题
     *
     * @param newTitle
     */
    public synchronized void setTitle(String newTitle) {
        String title = getRoomDetails().getTitle();
        if (newTitle.equals(title)) {
            return;
        }
        getRoomDetails().setTitle(newTitle);
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onTitle(newTitle);
        });
    }

    /**
     * 是否显示礼物值
     *
     * @param showGiftNum
     */
    public synchronized void setShowGiftNum(String showGiftNum) {
        String giftNum = getRoomDetails().getShowGiftNum();
        if (giftNum.equals(showGiftNum)) {
            return;
        }
        getRoomDetails().setShowGiftNum(showGiftNum);
        notifyDataChange(() -> {
            if (roomListener != null) roomListener.onShowGiftNum(showGiftNum);
        });
    }

    /**
     * 解，封麦位
     */
    public synchronized void closedWheat(int type, String wheatId) {
        notifyDataChange(() -> {
            if (roomListener != null) roomListener.onClosedWheat(type, wheatId);
        });
    }

    //================ 快捷语管理 ================//
    public void addShortcut(RoomStockListBean shortcut) {
        shortcuts.add(0, shortcut);
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onShortcutWordsChanged(1);
        });
    }

    public void removeShortcut(RoomStockListBean item) {
        shortcuts.remove(item);
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onShortcutWordsChanged(2);
        });
    }

    public void updateShortcut(List<RoomStockListBean> shortcuts) {
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onShortcutWords(shortcuts);
            }
        });
    }
    //================ 红包管理 ================//

    /**
     * 刷新红包列列表
     *
     * @param packets
     */
    public void addRedPackets(List<RedPacketListBean> packets) {
        redPackets.clear();
        if (ObjectUtils.isNotEmpty(packets)) {
            redPackets.addAll(packets);
        }
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onRedPacketUpdate(false);
        });
    }

    public void addRedPackets(List<RedPacketListBean> packets, boolean isOpen) {
        redPackets.clear();
        if (ObjectUtils.isNotEmpty(packets)) {
            redPackets.addAll(packets);
        }
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onRedPacketUpdate(isOpen);
        });
    }

    /**
     * 添加单个红包
     *
     * @param item
     */
    public void addRecPacket(RedPacketListBean item) {
        redPackets.add(item);
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onRedPacketUpdate(false);
        });
    }

    //================ 心愿单管理 ================//
    public void syncWishList(List<WishListBean> data) {
        wishListBeans.clear();
        if (ObjectUtils.isNotEmpty(data)) {
            wishListBeans.addAll(data);
        }
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onWishList(data);
        });
    }

    /**
     * 同步挖矿游戏
     *
     * @param status
     */
    public void syncSuperWkStatus(int status) {
        getRoomDetails().setIsSuper(String.valueOf(status));
        notifyDataChange(() -> {
            if (gameListener != null) {
                ToastUtils.showShort(status == 1 ? "超级矿模式已开启" : "超级矿模式已结束");
                gameListener.onSuperWkStatus(status);
            }
        });
    }


    //---------------聊天数据管理-----------------//
    public synchronized void addChatMsg(CustomChatMsgBean.ChatMsgBean item, IntoRoomBean intoRoomBean) {
        if (!WHEAT_GIF.equals(item.getMessage_type()) && !BIG_GIFT_MSG_TWO.equals(item.getMessage_type())) {
            chatMsgBeans.add(item);
        }
        notifyDataChange(() -> {
            if (chatMsgListener != null) chatMsgListener.onChatMsg(item, intoRoomBean);
        });
    }

    /**
     * 清除公屏信息
     */
    public void clearChatMsg() {
        ArrayList<CustomChatMsgBean.ChatMsgBean> objects = new ArrayList<>();
        for (CustomChatMsgBean.ChatMsgBean datum : chatMsgBeans) {
            String messageType = datum.getMessage_type();
            if (ROOM_NOTIFY.equals(messageType) || ROOM_NOTIFY_ANNOUNCEMENT.equals(messageType)) {
                objects.add(datum);
            }
        }
        chatMsgBeans.clear();
        chatMsgBeans.addAll(objects);
    }

    /**
     * 开始竞拍
     */
    public synchronized void startAuction(StartPatBean startPatBean) {
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.startAuction(startPatBean);
            }
            if (roomListener != null) {
                roomListener.startAuction(startPatBean);
            }
        });
    }

    /**
     * 结束竞拍
     */
    public synchronized void endAuction(PatEndDetailsBean patEndDetailsBean) {
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.endAuction(patEndDetailsBean);
            }
            if (roomListener != null) {
                roomListener.endAuction(patEndDetailsBean);
            }
        });
    }

    public synchronized void setBackdrop(String backdropImg, String backdropId) {
        // effects 传 null：不覆盖已有动效（兼容旧两参调用 / IM 缺字段）
        setBackdrop(backdropImg, null, backdropId);
    }

    /**
     * @param backdropEffects 动效 URL；{@code null} 表示本次不下发该字段（保留原值），
     *                        空串表示明确切静图、清空动效。避免 SET_BACKDROP 旧包无 effects 时把乐观写入清掉。
     */
    public synchronized void setBackdrop(String backdropImg, String backdropEffects, String backdropId) {
        RoomDetailsBean details = getRoomDetails();
        if (details == null) {
            return;
        }
        boolean changed = false;
        if (backdropImg != null && !TextUtils.equals(backdropImg, details.getBackdropImg())) {
            details.setBackdropImg(backdropImg);
            changed = true;
        }
        if (backdropEffects != null && !TextUtils.equals(backdropEffects, details.getBackdropEffects())) {
            details.setBackdropEffects(backdropEffects);
            changed = true;
        }
        if (backdropId != null && !TextUtils.equals(backdropId, details.getDirectBackdropId())) {
            details.setDirectBackdropId(backdropId);
            changed = true;
        }
        // 乐观写入后再收到同内容 IM：勿二次 notify/load，避免动效被掐断重绑
        if (!changed) {
            return;
        }
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.setBackdropImg();
            }
        });
    }

    //================ 接口配置 ================//
    public void setDataStateListener(DataStateListener listener) {
        this.dataListener = listener;
    }

    public void setLiveRoomListener(LiveRoomListener listener) {
        this.roomListener = listener;
    }

    public LiveRoomListener getLiveRoomListener() {
        return roomListener;
    }

    public void setChatMsgListener(ChatMsgListener listener) {
        this.chatMsgListener = listener;
    }

    public void setMusicListener(RoomMusicListener musicListener) {
        this.musicListener = musicListener;
    }

    public void setMusicRefreshListener(RoomMusicRefreshListener musicRefreshListener) {
        this.musicRefreshListener = musicRefreshListener;
    }

    public void setGameListener(GameListener listener) {
        this.gameListener = listener;
    }


    //================ 数据获取接口 ================//
    public List<RoomDetailsBean.UserDirectVOListDTO> getOnlineUsers() {
        return new ArrayList<>(onlineUsers);
    }

    public List<RoomStockListBean> getShortcuts() {
        return new ArrayList<>(shortcuts);
    }

    public RoomDetailsBean getRoomDetails() {
        if (roomDetails == null) {
            return new RoomDetailsBean();
        }
        return roomDetails;
    }

    public void setAttention(int isAtt) {
        roomDetails.setIsAtt(isAtt);
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onAttention(isAtt);
            }
        });
    }

    public int getRedPacketCount() {
        return redPackets.size();
    }

    public List<RedPacketListBean> getRedPackets() {
        return redPackets;
    }

    public List<WishListBean> getWishListBeans() {
        return wishListBeans;
    }

    public boolean isPKMode() {
        return isPKMode;
    }

    /**
     * PK 宫格是否正在承载本地预览。摄像头开关须按此标记选宿主，
     * 不能只看 isPKMode（pkStatus 派生值可能滞后/复位）。
     */
    public void setLocalPreviewInPk(boolean inPk) {
        this.localPreviewInPk = inPk;
    }

    public boolean isLocalPreviewInPk() {
        return localPreviewInPk;
    }

    /**
     * pk结束
     */
    public synchronized void setPKMode(boolean PKMode) {
        isPKMode = PKMode;
        if (!PKMode) {
            notifyDataChange(() -> {
                if (dataListener != null) {
                    dataListener.setPkInfo();
                }
                if (roomListener != null) {
                    roomListener.setPkInfo();
                }
            });
            pkInfoBean = null;
        }
    }


    //================ 本地开关项配置 ================//
    public boolean isShowDanMu() {
        return isShowDanMu;
    }

    public void setShowDanMu(boolean showDanMu) {
        isShowDanMu = showDanMu;
    }

    public boolean isApplyWheat() {
        return isApplyWheat;
    }

    public void setApplyWheat(boolean applyWheat) {
        isApplyWheat = applyWheat;
    }

    public boolean isOpenGiftEffect() {
        return isOpenGiftEffect;
    }

    public void setOpenGiftEffect(boolean openGiftEffect) {
        isOpenGiftEffect = openGiftEffect;
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onOpenGiftEffect(openGiftEffect);
            }
        });

    }

    public boolean isOpenMic() {
        return isOpenMic;
    }

    /**
     * 本人是否处于被禁麦状态（管理端强制关麦，未解禁前禁止本人再开麦）
     */
    public synchronized boolean isMicBannedSelf() {
        return micBannedSelf;
    }

    public synchronized void setMicBannedSelf(boolean micBannedSelf) {
        this.micBannedSelf = micBannedSelf;
    }

    /**
     * 本人发起开关麦 HTTP 前置位；收到对应 IM open/close_wheat 时消费
     */
    public synchronized void markSelfMicTogglePending() {
        selfMicTogglePending = true;
    }

    public synchronized void clearSelfMicTogglePending() {
        selfMicTogglePending = false;
    }

    /**
     * @return true 表示本次 close_wheat 是本人主动关麦的回包，不置禁麦门闩
     */
    public synchronized boolean consumeSelfMicTogglePending() {
        boolean pending = selfMicTogglePending;
        selfMicTogglePending = false;
        return pending;
    }

    /**
     * 是否打开麦克风
     *
     * @param openMic
     */
    public synchronized void setOpenMic(String userId, boolean openMic) {
        String selfId = AccountManger.getInstance().getUserId();
        boolean isSelf = ObjectUtils.isNotEmpty(selfId) && selfId.equals(userId);
        // 仅本人写全局麦态，勿被他人 IM 冲掉
        if (isSelf) {
            isOpenMic = openMic;
        }
        for (RoomSeatBean roomSeatBean : getRoomSeatBeans()) {
            if (userId != null && userId.equals(roomSeatBean.getUserId())) {
                roomSeatBean.setIsOpen(openMic ? 1 : 0);
                break;
            }
        }
        final boolean targetOpen = openMic;
        notifyDataChange(() -> {
            if (isSelf) {
                if (dataListener != null) dataListener.onMicStatus(isOpenMic);
            }
            if (roomListener != null) {
                // 传目标用户态，禁止传全局 isOpenMic
                roomListener.onMicStatus(userId, targetOpen);
            }
            if (roomDetails != null && ObjectUtils.isNotEmpty(roomDetails.getTrigonalGameId())) {
                if (dataListener != null) {
                    dataListener.onGameMicStatus(userId, targetOpen);
                }
            }
        });
    }

    /**
     * 单人直播主播无座位时本地开关麦（对称 toggleSelfCameraAsLiveHost）
     */
    public synchronized void toggleSelfMicAsLiveHost() {
        if (!isSingleLiveRoomHost()) {
            return;
        }
        setOpenMic(AccountManger.getInstance().getUserId(), !isOpenMic);
    }

    /**
     * 是否静音
     *
     * @param openMute
     */
    public synchronized void setOpenMute(boolean openMute) {
        isOpenMute = openMute;
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onMuteStatus(isOpenMute);
        });
    }

    public synchronized void setUserApplyWheatList(UserApplyWheatListBean userApplyWheatListBean) {
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.setUserApplyWheatList(userApplyWheatListBean);
        });
    }

    public boolean isOpenMute() {
        return isOpenMute;
    }

    private void notifyDataChange(Runnable action) {
        // 确保在主线程执行
        if (Looper.myLooper() == Looper.getMainLooper()) {
            action.run();
        } else {
            mMainHandler.post(action);
        }
    }

    /**
     * 设置管理员
     *
     * @param userId
     * @param isAdmin
     */
    public synchronized void setAdmin(String userId, String isAdmin) {
        int identity = Integer.parseInt(isAdmin) == 0 ? 2 : 1;
        for (RoomSeatBean roomSeatBean : getRoomSeatBeans()) {
            if (roomSeatBean.getUserId().equals(userId)) {
                roomSeatBean.setUserIdentity(identity);
                break;
            }
        }
        boolean isSelf = AccountManger.getInstance().getUserInfo().getUserId().equals(userId);
        if (isSelf) {
            getRoomDetails().setUserIdentity(identity);
        }
        notifyDataChange(() -> {
            // 麦位管理角标即时刷新：对所有端生效，勿等下一次重绑
            if (roomListener != null) {
                roomListener.onSetAdmin(userId, identity);
            }
            if (isSelf) {
                if (dataListener != null) {
                    dataListener.setAdmin(userId, isAdmin);
                }
                if (chatMsgListener != null) {
                    ToastUtils.showShort("1".equals(isAdmin) ? "您已被设置为管理员" : "已取消您的管理员");
                    addRoomNotice("1".equals(isAdmin) ? "您已被设置为管理员" : "已取消您的管理员", RoomCustomMessage.ROOM_NOTIFY);
                }
            }
        });
    }

    /**
     * 添加房间公告
     *
     * @param announcement
     */
    public void addRoomNotice(String announcement, String type) {
        if (announcement != null) {
            CustomChatMsgBean.ChatMsgBean chatMsgBean = new CustomChatMsgBean.ChatMsgBean();
            chatMsgBean.setMessage_type(type);
            chatMsgBean.setContent(announcement);
            addChatMsg(chatMsgBean, null);
        }
    }

    public RoomMusicListBean getMusicBean() {
        return musicBean;
    }

    public void setMusicBean(RoomMusicListBean musicBean) {
        this.musicBean = musicBean;
    }

    //=========== 音乐管理 ================//
    public void setPlayMusic(RoomMusicListBean bean) {
        notifyDataChange(() -> {
            if (musicListener != null) {
                musicListener.onMusicPlay(bean);
            }
            if (musicRefreshListener != null) {
                musicRefreshListener.onMusicRefresh();
            }
        });
    }

    public void setPauseMusic() {
        this.musicBean = null;
        notifyDataChange(() -> {
            if (musicListener != null) {
                musicListener.onMusicPause();
            }
            if (musicRefreshListener != null) {
                musicRefreshListener.onMusicRefresh();
            }
        });
    }

    public void setStopMusic() {
        this.musicBean = null;
        notifyDataChange(() -> {
            if (musicListener != null) {
                musicListener.onMusicStop();
            }
            if (musicRefreshListener != null) {
                musicRefreshListener.onMusicRefresh();
            }
        });
    }

    public void joinRoom(RoomDetailsBean detailsBean) {
        if (ObjectUtils.isNotEmpty(roomDetails)) {
            if (roomDetails.getId().equals(detailsBean.getId())) {
                return;
            }
            // 先把当前房间的公屏存档，滑回来时才能恢复
            snapshotChatHistory(roomDetails.getId());
        }
        // 不论上一个房间是否还在（退出房间时 roomDetails 会被置空），
        // 只要本地有该房间的公屏快照就恢复，避免「退出再进来聊天记录没了」。
        chatMsgBeans.clear();
        List<CustomChatMsgBean.ChatMsgBean> cached = roomChatHistoryCache.get(detailsBean.getId());
        if (ObjectUtils.isNotEmpty(cached)) {
            chatMsgBeans.addAll(cached);
        }
        boolean isChatRoom = detailsBean.getRoomType() != 1;
        avSessionActive = true;
        TRTCCloudUtils.getInstance().getTRTCCloud(AccountManger.getInstance().getUserInfo().getUserId(),
                String.format("%s%s", IMUtils.groupIM, detailsBean.getId()), String.format("%s%s", IMUtils.groupIM, detailsBean.getId()), isChatRoom);
        TRTCCloudUtils.getInstance().setTRTCCloudVoiceListener(new TRTCCloudUtils.TRTCCloudVoiceListener() {
            @Override
            public void onUserVoiceVolume(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumes, int totalVolume) {
//                ThreadUtils.executeByIo(new ThreadUtils.SimpleTask<Object>() {
//                    @Override
//                    public Object doInBackground() throws Throwable {
//                        RoomDataManager.getInstance().setWheatAperture(userVolumes);
//                        return null;
//                    }
//
//                    @Override
//                    public void onSuccess(Object result) {
//
//                    }
//                });
                setWheatAperture(userVolumes);
            }

            @Override
            public void onUserVideoAvailable(String userId, boolean available) {
                notifyDataChange(() -> {
                    if (dataListener != null) {
                        dataListener.onUserVideoAvailable(userId, available);
                    }
                });
            }

            @Override
            public void onCapturedAudioData(ByteBuffer wrap, int length) {
                if (dataListener != null) {
                    dataListener.onCapturedAudioData(wrap, length);
                }
            }
        });
        IMUtils.getInstance().joinGroup(String.format("%s%s", IMUtils.groupIM, detailsBean.getId()));
    }

    public boolean isShowTurntable() {
        return isShowTurntable;
    }

    public void setShowTurntable(boolean showTurntable) {
        isShowTurntable = showTurntable;
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onShowTurntable(showTurntable);
            }
        });
    }

    public void setPatUserList(List<PatUserBean> barleyListBean) {
        notifyDataChange(() -> {
            if (roomListener != null) {
                roomListener.onPatUserList(barleyListBean);
            }
        });
    }

    public void setPatDetails(StartPatBean.PatDetailDTO response) {
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.setPatDetails(response);
            }
            if (roomListener != null) {
                roomListener.setPatDetails(response);
            }
        });
    }

    /**
     * 设置pk数据
     *
     * @param info
     */
    public synchronized void setPkInfo(PkInfoBean info) {
        this.pkInfoBean = info;
        int pkStatus = info.getPkStatus();
        isPKMode = pkStatus == 2 || pkStatus == 3 || pkStatus == 4;
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.setPkInfo();
            }
            if (roomListener != null) {
                roomListener.setPkInfo();
            }
        });
    }


    /**
     * 同步pk礼物数值
     *
     * @param blueTeamValue
     * @param redTeamValue
     */
    public synchronized void syncPkData(String blueTeamValue, String redTeamValue) {
        if (pkInfoBean != null) {
            pkInfoBean.setBlueTeamValue(blueTeamValue);
            pkInfoBean.setRedTeamValue(redTeamValue);
            notifyDataChange(() -> {
                if (dataListener != null) {
                    dataListener.syncPkGiftData();
                }
            });
        }
    }

    /**
     * 收到PK邀请
     *
     * @param inviteRoomPkBean
     */
    public synchronized void invitePk(InviteRoomPkBean inviteRoomPkBean) {
        if (inviteRoomPkBean != null && inviteRoomPkBean.isMultiPk()) {
            String currentDirectId = roomDetails == null ? null : roomDetails.getId();
            if (ObjectUtils.isNotEmpty(inviteRoomPkBean.getDirectId())
                    && inviteRoomPkBean.getDirectId().equals(currentDirectId)
                    && ObjectUtils.isNotEmpty(inviteRoomPkBean.getInviteDirectId())
                    && !inviteRoomPkBean.getInviteDirectId().equals(currentDirectId)) {
                multiPkMode = true;
                addMultiPkInvite(inviteRoomPkBean.getInviteDirectId());
            }
        }
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.invitePk(inviteRoomPkBean);
            }
        });
    }

    public synchronized void setMultiPkMode(boolean active) {
        multiPkMode = active;
        if (!active) {
            multiPkInvitedDirectIds.clear();
            multiPkAcceptedDirectIds.clear();
            multiPkRejectedDirectIds.clear();
        }
    }

    public boolean isMultiPkMode() {
        return multiPkMode;
    }

    public synchronized void addMultiPkInvite(String directId) {
        if (ObjectUtils.isNotEmpty(directId)) {
            multiPkInvitedDirectIds.add(directId);
            multiPkRejectedDirectIds.remove(directId);
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.MULTI_PK_INVITE_CHANGED));
        }
    }

    public synchronized void acceptMultiPkInvite(String directId) {
        if (ObjectUtils.isNotEmpty(directId)) {
            multiPkInvitedDirectIds.add(directId);
            multiPkAcceptedDirectIds.add(directId);
            multiPkRejectedDirectIds.remove(directId);
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.MULTI_PK_INVITE_CHANGED));
        }
    }

    public synchronized void removeMultiPkInvite(String directId) {
        if (ObjectUtils.isNotEmpty(directId)) {
            multiPkInvitedDirectIds.remove(directId);
            multiPkAcceptedDirectIds.remove(directId);
            multiPkRejectedDirectIds.remove(directId);
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.MULTI_PK_INVITE_CHANGED));
        }
    }

    public synchronized void rejectMultiPkInvite(String directId) {
        if (ObjectUtils.isNotEmpty(directId)) {
            multiPkInvitedDirectIds.remove(directId);
            multiPkAcceptedDirectIds.remove(directId);
            multiPkRejectedDirectIds.add(directId);
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.MULTI_PK_INVITE_CHANGED));
        }
    }

    public boolean isMultiPkInviteAccepted(String directId) {
        return ObjectUtils.isNotEmpty(directId) && multiPkAcceptedDirectIds.contains(directId);
    }

    public boolean isMultiPkInviteRejected(String directId) {
        return ObjectUtils.isNotEmpty(directId) && multiPkRejectedDirectIds.contains(directId);
    }

    public Set<String> getMultiPkInvitedDirectIds() {
        return new CopyOnWriteArraySet<>(multiPkInvitedDirectIds);
    }

    public Set<String> getMultiPkRejectedDirectIds() {
        return new CopyOnWriteArraySet<>(multiPkRejectedDirectIds);
    }

    /**
     * 接受邀请
     *
     * @param inviteRoomPkBean
     */
    public synchronized void agreeRoomPk(InviteRoomPkBean inviteRoomPkBean) {
        if (inviteRoomPkBean != null && inviteRoomPkBean.isMultiPk()) {
            String currentDirectId = roomDetails == null ? null : roomDetails.getId();
            if (ObjectUtils.isNotEmpty(inviteRoomPkBean.getDirectId())
                    && inviteRoomPkBean.getDirectId().equals(currentDirectId)) {
                multiPkMode = true;
                acceptMultiPkInvite(inviteRoomPkBean.getInviteDirectId());
            }
        } else {
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.CANCEL_INVITE_PK));
        }
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.agreeRoomPk(inviteRoomPkBean);
            }
        });
    }

    public synchronized void refuseRoomPk(String inviteDirectId) {
        if (multiPkMode) {
            rejectMultiPkInvite(inviteDirectId);
        } else {
            cancelInvitePk();
        }
        if (dataListener != null) {
            dataListener.refuseRoomPk(inviteDirectId);
        }
    }

    public synchronized void cancelInvitePk() {
        EventBus.getDefault().post(new MessageEvent<>(MessageEvent.CANCEL_INVITE_PK));
    }

    public PkInfoBean.DirectPkUserListDTO getMyPkUser() {
        PkInfoBean.DirectPkUserListDTO myPkUser = null;
        if (pkInfoBean != null && ObjectUtils.isNotEmpty(pkInfoBean.getDirectPkUserList())) {
            for (PkInfoBean.DirectPkUserListDTO pkUser : pkInfoBean.getDirectPkUserList()) {
                if (pkUser.getUserId().equals(AccountManger.getInstance().getUserInfo().getUserId())) {
                    myPkUser = pkUser;
                    break;
                }
            }
        }
        return myPkUser;
    }

    /**
     * 游戏banner
     *
     * @param gameBannerBeans
     */
    public synchronized void showGameBanner(List<GameBannerBean> gameBannerBeans) {
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.showGameBanner(gameBannerBeans);
            }
        });
    }

    /**
     * 前后摄像头切换
     *
     * @return
     */
    public synchronized void switchCamera() {
        notifyDataChange(() -> {
            if (roomListener != null) {
                roomDetails.setFrontCamera(!roomDetails.isFrontCamera());
                roomListener.switchCamera(roomDetails.isFrontCamera());
            }
        });
    }

    /**
     * 打开关闭摄像头
     *
     * @param wheatId -1代表主播
     */
    public synchronized void openCamera(String wheatId) {
        RoomSeatBean myRoomSeatBean = getMyRoomSeatBean();
        if (myRoomSeatBean != null) {
            wheatId = myRoomSeatBean.getId();
            snapshotClosedCameraToggle(myRoomSeatBean);
            String finalWheatId = wheatId;
            notifyDataChange(() -> {
                if (dataListener != null) {
                    dataListener.openCamera(finalWheatId);
                }
            });
            return;
        }
        // 单人直播主播无麦位：本地切换，勿发 wheatId=-1 的 HTTP
        if (isSingleLiveRoomHost()) {
            toggleSelfCameraAsLiveHost();
            return;
        }
        String finalWheatId = wheatId;
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.openCamera(finalWheatId);
            }
        });
    }

    /**
     * 发 closedCamera 前快照目标态（取反当前本人摄像）
     */
    public synchronized void snapshotClosedCameraToggle(RoomSeatBean selfSeat) {
        int current;
        if (selfSeat != null) {
            current = selfSeat.getIsCamera() == 1 ? 1 : 0;
        } else {
            current = isOpenCamera ? 1 : 0;
        }
        pendingCameraTarget = current == 1 ? 0 : 1;
    }

    /**
     * closedCamera HTTP 成功后本地落态（单人直播常无 OPEN/CLOSE_CAMERA IM）
     */
    public synchronized void applyCameraAfterHttp() {
        if (pendingCameraTarget < 0) {
            return;
        }
        int target = pendingCameraTarget;
        pendingCameraTarget = -1;
        setCameraStatus(target, AccountManger.getInstance().getUserId());
    }

    public synchronized void clearPendingCameraToggle() {
        pendingCameraTarget = -1;
    }

    /**
     * 单人直播主播无座位时本地开关摄像
     */
    public synchronized void toggleSelfCameraAsLiveHost() {
        if (!isSingleLiveRoomHost()) {
            return;
        }
        int next = isOpenCamera ? 0 : 1;
        setCameraStatus(next, AccountManger.getInstance().getUserId());
    }

    /**
     * 设置摄像头状态
     *
     * @param isOpenCamera 1 开 / 0 关
     * @param userId       目标用户
     */
    public synchronized void setCameraStatus(int isOpenCamera, String userId) {
        String selfId = AccountManger.getInstance().getUserId();
        boolean isSelf = ObjectUtils.isNotEmpty(selfId) && selfId.equals(userId);
        // 仅本人写 Manager 全局摄像态，勿被他人 IM 冲掉主播主流
        if (isSelf) {
            this.isOpenCamera = isOpenCamera == 1;
            // 与 HTTP 快照对账成功后清 pending，避免二次 apply 反转
            if (pendingCameraTarget == isOpenCamera) {
                pendingCameraTarget = -1;
            }
        }
        boolean found = false;
        for (RoomSeatBean roomSeatBean : roomSeatBeans) {
            if (userId != null && userId.equals(roomSeatBean.getUserId())) {
                found = true;
                roomSeatBean.setIsCamera(isOpenCamera);
                if (dataListener != null) {
                    dataListener.setCameraStatus(isOpenCamera, userId);
                }
                if (!isPKMode && !localPreviewInPk && roomListener != null) {
                    roomListener.openCamera(roomSeatBean.getId());
                }
                break;
            }
        }
        if (!found) {
            if (dataListener != null) {
                dataListener.setCameraStatus(isOpenCamera, userId);
            }
            // 本人无座位记录时仍要驱动 AV（连麦条按 userId / Manager 落态）
            if (!isPKMode && !localPreviewInPk && roomListener != null && isSelf) {
                roomListener.openCamera("-1");
            }
        }
    }

    public boolean isOpenCamera() {
        return isOpenCamera;
    }

    public void setOpenCamera(boolean openCamera) {
        isOpenCamera = openCamera;
    }

    /**
     * 观众本人下麦后复位本地麦/摄像开关（主播不受影响）。
     * 须在停本地推流之后调用，供底部按钮与后续刷座对齐。
     */
    public void resetGuestAvAfterDownWheat() {
        if (isSingleLiveRoomHost()) {
            return;
        }
        isOpenMic = false;
        isOpenCamera = false;
        notifyDataChange(() -> {
            if (dataListener != null) {
                dataListener.onMicStatus(false);
                dataListener.setCameraStatus(0, AccountManger.getInstance().getUserId());
                dataListener.setMicShow(false);
            }
        });
    }

    public PkInfoBean getPkInfoBean() {
        return pkInfoBean;
    }

    public TRTCCloud getCloud() {
        return TRTCCloudUtils.getInstance().getCloud();
    }

    /**
     * 同步小时榜
     *
     * @param syncHourRankingPushBean
     */
    public synchronized void syncHourRankingPush(SyncHourRankingPushBean syncHourRankingPushBean) {
        notifyDataChange(() -> {
            int roomType = getRoomDetails().getRoomType();
            String id = getRoomDetails().getId();
            String hourRank = "";
            List<ChatRankingHour> rankingHourList = null;
            if (roomType == 1) {
                rankingHourList = syncHourRankingPushBean.getLiveRankingHourList();
            } else {
                rankingHourList = syncHourRankingPushBean.getChatRankingHourList();
            }
            if (ObjectUtils.isNotEmpty(rankingHourList)) {
                for (ChatRankingHour chatRankingHour : rankingHourList) {
                    String directId = chatRankingHour.getDirectId();
                    if (directId.equals(id)) {
                        hourRank = String.valueOf(chatRankingHour.getRank());
                        break;
                    }
                }
            }
            if (dataListener != null) {
                dataListener.syncHourRankingPush(hourRank);
            }
        });
    }

    public synchronized void setImage(String newImage) {
        String image = getRoomDetails().getImage();
        if (newImage.equals(image)) {
            return;
        }
        getRoomDetails().setImage(newImage);
        notifyDataChange(() -> {
            if (dataListener != null) dataListener.onImage(newImage);
        });
    }

    public interface DataStateListener {
        /**
         * 在线用户列表更新
         */
        void onOnlineUsersChanged();

        /**
         * 红包更新
         */
        void onRedPacketUpdate(boolean isOpen);

        void onShortcutWordsChanged(int changeType); // 1-add 2-remove 3-update

        /**
         * 更新快捷语
         *
         * @param items
         */
        void onShortcutWords(List<RoomStockListBean> items);

        /**
         * 页面刷新，切换布局
         *
         * @param roomDetailsBean
         */
        void onRefreshUI(RoomDetailsBean roomDetailsBean);

        /**
         * 心愿单列表刷新
         *
         * @param data
         */
        void onWishList(List<WishListBean> data);

        /**
         * 麦位申请状态
         *
         * @param isApply
         */
        void onApplyWheatStatus(boolean isApply);

        /**
         * 麦克风开启关闭设置
         *
         * @param isOpen
         */
        void onMicStatus(boolean isOpen);

        /**
         * 是否显示麦克风
         *
         * @param isShow
         */
        void setMicShow(boolean isShow);

        /**
         * 关注主播设置
         *
         * @param isAtt
         */
        void onAttention(int isAtt);

        /**
         * 静音开关
         */
        void onMuteStatus(boolean isMute);

        /**
         * 自动上麦开关变更
         */
        void onAutomatic(boolean isAutomatic);

        /**
         * 设置房间公告
         *
         * @param announcement
         */
        void onAnnouncement(String announcement);

        /**
         * 更新标题
         *
         * @param newTitle
         */
        void onTitle(String newTitle);

        void setAdmin(String userId, String isAdmin);

        void onSyncPopularityNum(String popularityNum);

        void onOpenGiftEffect(boolean openGiftEffect);

        void onShowTurntable(boolean showTurntable);

        void onGameWheatData(List<RoomSeatBean> roomSeatBeans);

        void onCapturedAudioData(ByteBuffer wrap, int length);

        default void downWheat(String userId) {

        }

        default void upGameWheat(UpWheatBean upWheatBean) {
        }

        default void downGameWheat(UpWheatBean upWheatBean) {

        }

        /**
         * 更换房间数据
         *
         * @param data
         */
        default void changeWheatData(List<RoomSeatBean> data) {

        }

        void startAuction(StartPatBean startPatBean);

        void endAuction(PatEndDetailsBean patEndDetailsBean);

        void setPatDetails(StartPatBean.PatDetailDTO response);

        void onShowWheatAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumeInfo);

        void onRefreshWheat(List<RoomSeatBean> gameSeatBeans);

        default void onGameMicStatus(String userId, boolean isOpenMic) {

        }

        default void sendGiftSvgaUrl(String svga, String md5) {

        }


        default void setPlanetResult(PlanetStatusBean planetResult) {

        }

        void setBackdropImg();

        default void setPkInfo() {

        }

        default void syncPkGiftData() {

        }

        default void cancelInvitePk() {

        }

        default void invitePk(InviteRoomPkBean inviteRoomPkBean) {

        }

        default void agreeRoomPk(InviteRoomPkBean inviteRoomPkBean) {

        }

        default void refuseRoomPk(String inviteDirectId) {

        }

        default void showGameBanner(List<GameBannerBean> gameBannerBeans) {

        }

        default void startLocalVideo() {

        }

        /**
         * 远端主播视频流可用/关闭；切房后需据此补拉主流
         */
        default void onUserVideoAvailable(String userId, boolean available) {

        }

        default void switchCamera(boolean isFrontCamera) {

        }

        default void openCamera(String wheatId) {

        }

        default void setUserApplyWheatList(UserApplyWheatListBean userApplyWheatListBean) {

        }

        default void setCameraStatus(int isOpenCamera, String userId) {

        }

        default void syncHourRankingPush(String syncHourRankingPushBean) {

        }

        default void onImage(String newImage) {

        }
    }

    public interface LiveRoomListener {
        default void clearAllWheat(List<RoomSeatBean> roomSeatBeans) {

        }

        default void upWheat(UpWheatBean data) {

        }

        default void onDownWheat(UpWheatBean upWheatBean) {

        }

        default void onClosedWheat(int type, String wheatId) {

        }

        default void onShowGiftNum(String showGiftNum) {

        }

        default void updateWheatData(List<RoomSeatBean> data) {

        }

        /**
         * 单人直播连麦条与座位内存全量对齐（拉座/退房残留/最小化回房）
         */
        default void refreshLiveSeatList(List<RoomSeatBean> data) {
            updateWheatData(data);
        }

        default void switchWheat(RoomSeatBean from, RoomSeatBean to) {

        }

        default void showWheatGif(String wheatId, String userId, String gifUrl) {

        }

        default void onShowWheatAperture(ArrayList<TRTCCloudDef.TRTCVolumeInfo> userVolumeInfo) {

        }

        default void onMicStatus(String userId, boolean isOpenMic) {

        }

        /**
         * 设为/取消管理员后刷新麦位管理角标
         */
        default void onSetAdmin(String userId, int userIdentity) {

        }

        default void startAuction(StartPatBean startPatBean) {
        }

        default void endAuction(PatEndDetailsBean patEndDetailsBean) {

        }

        default void onPatUserList(List<PatUserBean> barleyListBean) {

        }

        default void setPatDetails(StartPatBean.PatDetailDTO response) {

        }

        default void changePlanetState(PlanetStatusBean planetStatusBean) {

        }

        default void setHeartRate(PlanetSetBean planetSetBean) {

        }

        default void setPlanetResult(PlanetStatusBean planetResult) {

        }

        default void setCardiacValue(List<String> heartRateValue) {

        }

        default void setPkInfo() {

        }

        default void switchCamera(boolean isFrontCamera) {

        }

        default void openCamera(String userId) {

        }
    }

    public interface RoomMusicRefreshListener {
        void onMusicRefresh();
    }

    public interface RoomMusicListener {
        void onMusicPlay(RoomMusicListBean bean);

        void onMusicPause();

        void onMusicStop();
    }

    public interface GameListener {
        default void onSuperWkStatus(int status) {
        }
    }


    public interface ChatMsgListener {
        void onChatMsg(CustomChatMsgBean.ChatMsgBean bean, IntoRoomBean intoRoomBean);
    }

    //================ 生命周期管理 ================//

    /**
     * 当前是否仍有有效房间详情（退房 clearData 后为 false）
     */
    public boolean hasRoomDetails() {
        return roomDetails != null && !TextUtils.isEmpty(roomDetails.getId());
    }

    /**
     * @param isExit true 真退房；false 最小化（保留 TRTC/座位/详情，只卸 UI 监听）
     */
    public void clearData(boolean isExit) {
        if (isExit) {
            // 退出前先把公屏存档，再次进入同一个房间时才能恢复
            if (roomDetails != null) {
                snapshotChatHistory(roomDetails.getId());
            }
            exitTrtc(true);
            chatMsgBeans.clear();
            roomSeatBeans.clear();
            gameSeatBeans.clear();
            roomDetails = null;
            pendingCameraTarget = -1;
            unRegister();
        } else {
            // 最小化 ≠ 退房：禁止清座位/退 TRTC；必须卸掉指向已销毁 View 的 listener
            detachUiListeners();
        }
    }

    /**
     * 切房前清会话：退 TRTC/IM、清空业务数据，但<strong>保留 UI 监听</strong>。
     * 供 {@link com.benben.room.activity.ChatRoomActivity#openOrSwitch} 使用；
     * 勿用 {@link #clearData(true)}（会 detachUiListeners，同页 onNewIntent 后 UI 无法刷新）。
     */
    public void prepareSwitchRoom() {
        // 切房前先把当前房间公屏存档
        if (roomDetails != null) {
            snapshotChatHistory(roomDetails.getId());
        }
        exitTrtc(true);
        chatMsgBeans.clear();
        roomSeatBeans.clear();
        gameSeatBeans.clear();
        onlineUsers.clear();
        shortcuts.clear();
        redPackets.clear();
        wishListBeans.clear();
        roomDetails = null;
        pendingCameraTarget = -1;
        isApplyWheat = false;
        isPKMode = false;
        localPreviewInPk = false;
        isShowTurntable = false;
        isOpenMic = true;
        isOpenCamera = true;
        isOpenMute = false;
        micBannedSelf = false;
        selfMicTogglePending = false;
        musicBean = null;
        setMultiPkMode(false);
        pkInfoBean = null;
        // 保留 dataListener（BaseRoomView 仍在），但卸掉指向已拆掉子 View 的 roomListener
        roomListener = null;
    }

    /**
     * 卸 UI 监听，避免最小化后回调打到已销毁的 BaseRoomView / RoomVideoView
     */
    public void detachUiListeners() {
        // UI 已销毁，PK 宫格不再承载本地预览；回房后按 PK 状态重新挂载
        localPreviewInPk = false;
        dataListener = null;
        roomListener = null;
        chatMsgListener = null;
        musicListener = null;
        musicRefreshListener = null;
        gameListener = null;
    }

    public void exitTrtc(boolean isExitRoom) {
        if (!isExitRoom) {
            return;
        }
        // 先退 IM（依赖 roomDetails），再撕 TRTC；两者均可幂等
        RoomDetailsBean details = getRoomDetails();
        if (details != null && !TextUtils.isEmpty(details.getId())) {
            IMUtils.getInstance().onDestroy(String.format("%s%s", IMUtils.groupIM, details.getId()));
        }
        if (!avSessionActive) {
            return;
        }
        avSessionActive = false;
        TRTCAudioManagerUtils.getInstance().onDestroy();
        TRTCCloudUtils.getInstance().stopAnchorAudio();
        // 注意：destroy 后再 sharedInstance/getCloud 会新建实例，故用 avSessionActive 门闩防二次销毁
        try {
            TRTCCloud mCloud = TRTCCloudUtils.getInstance().getCloud();
            if (mCloud != null) {
                mCloud.exitRoom();
            }
        } catch (Exception ignored) {
        }
        TRTCCloudUtils.getInstance().removeListener();
        try {
            TRTCCloud.destroySharedInstance();
        } catch (Exception ignored) {
        }
    }

    /**
     * 注销监听与状态（真退房）
     */
    public void unRegister() {
        onlineUsers.clear();
        shortcuts.clear();
        redPackets.clear();
        wishListBeans.clear();
        roomSeatBeans.clear();
        gameSeatBeans.clear();
        isApplyWheat = false;
        isShowDanMu = true;
        isPKMode = false;
        localPreviewInPk = false;
        isOpenGiftEffect = true;
        isShowTurntable = false;
        isOpenMic = true;
        isOpenCamera = true;
        isOpenMute = false;
        micBannedSelf = false;
        selfMicTogglePending = false;
        pendingCameraTarget = -1;
        detachUiListeners();
        musicBean = null;
        setMultiPkMode(false);
    }
}
