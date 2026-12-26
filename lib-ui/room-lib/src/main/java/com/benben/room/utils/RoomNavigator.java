package com.benben.room.utils;

import android.app.Activity;
import android.text.InputType;
import android.text.TextUtils;

import androidx.annotation.Nullable;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.widget.room.AntiRepeatClickHelper;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.RoomWindowManager;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 房间跳转：站外进房 / 房内切房统一入口。
 * <p>
 * 房内切房走 {@link ChatRoomActivity#openOrSwitch} → 页内 {@code switchToTargetRoom}
 * （清 UI + 本页 Context 重拉麦位；直播房靠 onUserVideoAvailable 补拉主流）。
 */
public final class RoomNavigator {

    private static final AntiRepeatClickHelper CLICK_GUARD = new AntiRepeatClickHelper(1500);

    private RoomNavigator() {
    }

    public static void jumpToRoom(String targetRoomId) {
        jumpToRoom(targetRoomId, null, null, false);
    }

    public static void jumpToRoom(String targetRoomId, boolean confirmIfLeaving) {
        jumpToRoom(targetRoomId, null, null, confirmIfLeaving);
    }

    /**
     * 上下划切房专用：跳过密码判断接口，直接进入详情请求，减少一次网络往返。
     */
    public static void switchToRoom(Activity activity, String targetRoomId) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()
                || TextUtils.isEmpty(targetRoomId)) {
            return;
        }
        try {
            RoomWindowManager.getInstance(activity).dismissFloatOnly();
        } catch (Exception ignored) {
        }
        fetchAndEnter(activity, targetRoomId, null, "");
    }

    /**
     * @param followUserId     跟随进房用户（可空）
     * @param password         已有密码（可空，空则先走 judgment）
     * @param confirmIfLeaving 当前已在其他房时是否弹确认
     */
    public static void jumpToRoom(String targetRoomId,
                                  @Nullable String followUserId,
                                  @Nullable String password,
                                  boolean confirmIfLeaving) {
        // 密码续传跳过防抖（judgment 弹窗确认后再进会二次调用）
        if (ObjectUtils.isEmpty(password) && !CLICK_GUARD.isNotFastClick()) {
            return;
        }
        if (TextUtils.isEmpty(targetRoomId)) {
            ToastUtils.showShort("房间不存在");
            return;
        }

        RoomDetailsBean current = RoomDataManager.getInstance().getRoomDetails();
        boolean sameRoom = current != null && targetRoomId.equals(current.getId());
        if (sameRoom) {
            List<Activity> activityList = ActivityUtils.getActivityList();
            for (Activity activity : activityList) {
                if (activity instanceof ChatRoomActivity
                        && !activity.isFinishing()
                        && !activity.isDestroyed()) {
                    ChatRoomActivity.bringAliveChatRoomToFront();
                    return;
                }
            }
        }

        Runnable go = () -> checkPasswordAndEnter(targetRoomId, followUserId, password);
        if (confirmIfLeaving && !sameRoom
                && current != null && ObjectUtils.isNotEmpty(current.getId())) {
            Activity top = ActivityUtils.getTopActivity();
            if (top == null) {
                go.run();
                return;
            }
            AppDialogUtils.showTwoBTDialog("提示", "进入新的房间将退出当前房间", "取消", "确定",
                    () -> go.run());
        } else {
            go.run();
        }
    }

    private static void checkPasswordAndEnter(String targetRoomId,
                                              @Nullable String followUserId,
                                              @Nullable String password) {
        Activity activity = ActivityUtils.getTopActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            ToastUtils.showShort("页面异常，请重试");
            return;
        }
        if (ObjectUtils.isNotEmpty(password)) {
            fetchAndEnter(activity, targetRoomId, followUserId, password);
            return;
        }
        ProRequest.get(activity)
                .addParam("directSeedingId", targetRoomId)
                .setUrl(BaseRequestApi.URL_CHAT_ROOM_DETAILS_JUDGMENT)
                .build()
                .postAsync(new ICallback<Map<String, Object>>() {
                    @Override
                    public void onSuccess(Map<String, Object> response) {
                        Boolean needPassword = response != null
                                ? (Boolean) response.get("passWordFlag") : null;
                        Activity top = ActivityUtils.getTopActivity();
                        Activity host = top != null ? top : activity;
                        if (host.isFinishing() || host.isDestroyed()) {
                            return;
                        }
                        host.runOnUiThread(() -> {
                            if (host.isFinishing() || host.isDestroyed()) {
                                return;
                            }
                            if (Boolean.TRUE.equals(needPassword)) {
                                AppDialogUtils.showInputTwoDialog(
                                        "房间密码", "请输入密码", "", "取消", "确认",
                                        InputType.TYPE_CLASS_NUMBER, 4,
                                        content -> fetchAndEnter(host, targetRoomId, followUserId, content));
                            } else {
                                fetchAndEnter(host, targetRoomId, followUserId, "");
                            }
                        });
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        if (ObjectUtils.isNotEmpty(errorMsg)) {
                            ToastUtils.showShort(errorMsg);
                        }
                    }
                });
    }

    private static void fetchAndEnter(Activity activity,
                                      String targetRoomId,
                                      @Nullable String followUserId,
                                      @Nullable String password) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            ToastUtils.showShort("页面异常，请重试");
            return;
        }
        // 只拆小窗 View；禁止 hide(false)——会 detachUiListeners，全屏房内切房后 UI 无法刷新
        try {
            RoomWindowManager.getInstance(activity).dismissFloatOnly();
        } catch (Exception ignored) {
        }

        Map<String, Object> params = new HashMap<>(4);
        params.put("directSeedingId", targetRoomId);
        params.put("followUserId", ObjectUtils.isEmpty(followUserId) ? "" : followUserId);
        params.put("isAfresh", 0);
        if (ObjectUtils.isNotEmpty(password)) {
            params.put("directPassword", password);
        }

        ProRequest.get(activity)
                .addParams(params)
                .setUrl(BaseRequestApi.URL_CHAT_ROOM_DETAILS)
                .build()
                .postAsync(new ICallback<RoomDetailsBean>() {
                    @Override
                    public void onSuccess(RoomDetailsBean response) {
                        if (response == null || ObjectUtils.isEmpty(response.getId())) {
                            ToastUtils.showShort("房间信息异常");
                            return;
                        }
                        Activity top = ActivityUtils.getTopActivity();
                        Activity host = top != null ? top : activity;
                        if (host.isFinishing() || host.isDestroyed()) {
                            ToastUtils.showShort("页面已关闭，请重试");
                            return;
                        }
                        host.runOnUiThread(() -> {
                            if (host.isFinishing() || host.isDestroyed()) {
                                return;
                            }
                            ChatRoomActivity.openOrSwitch(host, response);
                        });
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        if (ObjectUtils.isNotEmpty(errorMsg)) {
                            ToastUtils.showShort(errorMsg);
                        }
                    }
                });
    }
}
