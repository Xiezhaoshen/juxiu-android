package com.benben.room.widget.room;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.utils.RoomNavigator;
import com.benben.room.widget.room.danmu.DMBean;
import com.benben.room.widget.room.danmu.DanmuView;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;

import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * 语聊房悬浮窗管理
 */
public class RoomWindowManager implements Application.ActivityLifecycleCallbacks {
    private static RoomWindowManager instance;
    private DanmuView danmuView;
    private RoomWindowView roomWindowView;
    private WeakReference<Activity> currentActivityRef;
    private WeakReference<Activity> currentBulletActivityRef;

    private RoomWindowManager(Context context) {
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);

    }

    public static RoomWindowManager getInstance(Context context) {
        if (instance == null) {
            instance = new RoomWindowManager(context);
        }
        return instance;
    }

    private final Set<String> excludedActivities = new CopyOnWriteArraySet<>();
    private final Set<String> bulletActivities = new CopyOnWriteArraySet<>();

    // 添加需要排除的Activity类名
    public void addExcludedActivity(Class<?> activityClass) {
        excludedActivities.add(activityClass.getName());
    }

    public void addBulletExcludedActivity(Class<?> activityClass) {
        bulletActivities.add(activityClass.getName());
    }

    // 移除已排除的Activity类名
    public void removeExcludedActivity(Class<?> activityClass) {
        excludedActivities.remove(activityClass.getName());
    }

    // 检查当前Activity是否需要显示悬浮窗
    private boolean shouldShowWindow(Activity activity) {
        return !excludedActivities.contains(activity.getClass().getName());
    }

    private boolean shouldShowBullet(Activity activity) {
        return !bulletActivities.contains(activity.getClass().getName());
    }

    public void show(Context context) {
        if (!RoomDataManager.getInstance().hasRoomDetails()) {
            return;
        }
        if (roomWindowView == null) {
            roomWindowView = new RoomWindowView(context);
        }
        if (currentActivityRef != null && currentActivityRef.get() != null) {
            attachToActivity(currentActivityRef.get());
        }
    }

    public void hide(boolean isExit) {
        if (roomWindowView != null) {
            RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
            if (roomDetails != null) {
                String id = roomDetails.getId();
                if (isExit && ObjectUtils.isNotEmpty(id)) {
                    int directType = roomDetails.getDirectType();
                    int userIdentity = roomDetails.getUserIdentity();
                    if (userIdentity == 0) {
                        if (directType == 1) {
                            roomWindowView.exitLive(id);
                        } else {
                            roomWindowView.closeLive(id);
                        }
                    } else {
                        roomWindowView.exitLive(id);
                    }
                }
            }
            roomWindowView.removeFromParent();
            roomWindowView = null;
        }
        // Activity.exitRoom 可能已 clearData；roomDetails 为空时勿再清，避免重复退群/NPE
        if (isExit && RoomDataManager.getInstance().getRoomDetails() == null) {
            return;
        }
        RoomDataManager.getInstance().clearData(isExit);
    }

    /**
     * 只移除悬浮窗 View，不碰 {@link RoomDataManager}。
     * 切房/进房前用：禁止 {@link #hide(false)}（会 detachUiListeners，全屏房内切房会丢监听）。
     */
    public void dismissFloatOnly() {
        if (roomWindowView != null) {
            roomWindowView.removeFromParent();
            roomWindowView = null;
        }
    }

    // 添加弹幕（全局推送 / 最小化）：每次都入轨，勿把 addText 包进「仅首次创建」分支
    public void addDanmu(DMBean text) {
        if (text == null || !RoomDataManager.getInstance().isShowDanMu()) {
            return;
        }
        Activity activity = currentBulletActivityRef != null ? currentBulletActivityRef.get() : null;
        if (activity == null || activity.isFinishing() || !shouldShowBullet(activity)) {
            return;
        }
        ViewGroup decorView = (ViewGroup) activity.getWindow().getDecorView();
        // 宿主 Activity 已切换时重建，避免持有已销毁 Context
        if (danmuView != null && danmuView.getContext() != activity) {
            if (danmuView.getParent() instanceof ViewGroup) {
                ((ViewGroup) danmuView.getParent()).removeView(danmuView);
            }
            danmuView = null;
        }
        if (danmuView == null) {
            danmuView = new DanmuView(activity);
            danmuView.setOnDanMuClickListener(s -> RoomNavigator.jumpToRoom(s, true));
        }
        if (danmuView.getParent() != null) {
            ViewParent parent = danmuView.getParent();
            if (parent instanceof ViewGroup && parent != decorView) {
                ((ViewGroup) parent).removeView(danmuView);
            }
        }
        if (danmuView.getParent() == null) {
            decorView.addView(danmuView);
        }
        danmuView.addText(text);
    }

    private void attachToActivity(Activity activity) {
        if (!RoomDataManager.getInstance().hasRoomDetails() || roomWindowView == null || activity == null) {
            return;
        }
        ViewGroup decorView = (ViewGroup) activity.getWindow().getDecorView();
        // 先移除视图
        if (roomWindowView.getParent() != null) {
            ((ViewGroup) roomWindowView.getParent()).removeView(roomWindowView);
        }

        // 确保使用相同的布局参数添加
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
        );
        params.gravity = Gravity.END | Gravity.BOTTOM;
        params.bottomMargin = SizeUtils.dp2px(100);
        params.rightMargin = SizeUtils.dp2px(16);
        decorView.addView(roomWindowView, params);

        roomWindowView.refreshUI();
    }

    @Override
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {

    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {

    }

    @Override
    public void onActivityResumed(@NonNull Activity activity) {
        if (shouldShowWindow(activity)) {
            currentActivityRef = new WeakReference<>(activity);
            if (RoomDataManager.getInstance().hasRoomDetails() && roomWindowView != null) {
                attachToActivity(activity);
            }
        }
        if (shouldShowBullet(activity)) {
            currentBulletActivityRef = new WeakReference<>(activity);
            if (danmuView != null) {
                if (danmuView.getParent() != null) {
                    ViewParent parent = danmuView.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(danmuView);
                    }
                }
                if (danmuView.getParent() == null) {
                    ViewGroup decorView = (ViewGroup) activity.getWindow().getDecorView();
                    decorView.addView(danmuView);
                }
            }
        }
    }

    @Override
    public void onActivityPaused(@NonNull Activity activity) {

    }

    @Override
    public void onActivityStopped(@NonNull Activity activity) {

    }

    @Override
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {

    }

    @Override
    public void onActivityDestroyed(@NonNull Activity activity) {
        if (roomWindowView != null) {
            if (currentActivityRef != null && currentActivityRef.get() == activity) {
                ViewGroup decorView = (ViewGroup) activity.getWindow().getDecorView();
                decorView.removeView(roomWindowView);
            }
        }
        if (danmuView != null) {
            if (currentBulletActivityRef != null && currentBulletActivityRef.get() == activity) {
                ViewGroup decorView = (ViewGroup) activity.getWindow().getDecorView();
                decorView.removeView(danmuView);
            }
            danmuView = null;
        }
    }
}
