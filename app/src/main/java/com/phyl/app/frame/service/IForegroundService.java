package com.phyl.app.frame.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import com.blankj.utilcode.util.AppUtils;
import com.phyl.app.R;

public class IForegroundService extends Service {
    public static final int FOREGROUND_SERVICE_ID = 10005;
    private static final String CHANNEL_ID = "GO_ROOM_CHANNEL";
    private static final String CHANNEL_NAME = "App Running";
    private static final String WAKELOCK_TAG = "GO_ROOM::WakelockTag";

    private PowerManager.WakeLock wakeLock;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // onStartCommand 中不需要重复调用 startForeground
        // onCreate 中已经调用了，系统只要求有一次成功的 startForeground 调用
        return START_STICKY;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        // startForeground 必须在 onCreate() 中立即调用
        // 对于 startForegroundService() 启动的服务，这是强制要求
        startForegroundInternal();
        setupWakeLock();
    }

    private Notification buildNotification() {
        createNotificationChannel();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(AppUtils.getAppName())
                .setContentText(AppUtils.getAppName() + "正在运行")
                .setOngoing(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_SERVICE)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC);

        // Android 14+ 设置前台服务行为
        if (Build.VERSION.SDK_INT >= 34) {
            builder.setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE);
        }

        return builder.build();
    }

    /**
     * 启动前台通知，必须成功，否则系统会崩溃
     *
     * 语聊房上麦场景需要长期使用麦克风，因此：
     * - Android 14+ 优先使用 MICROPHONE（允许后台持续录音）
     * - 降级到 MEDIA_PLAYBACK，最终兜底无类型
     * - 禁止使用 SHORT_SERVICE（最多 3 分钟，会导致后台音频被切断）
     */
    private void startForegroundInternal() {
        Notification notification;
        try {
            notification = buildNotification();
        } catch (Exception e) {
            e.printStackTrace();
            notification = buildFallbackNotification();
        }

        // Android 14+ 优先使用 MICROPHONE（语聊房上麦持续录音）
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                performStartForeground(FOREGROUND_SERVICE_ID, notification,
                        ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
            // 降级到 MEDIA_PLAYBACK
            try {
                performStartForeground(FOREGROUND_SERVICE_ID, notification,
                        ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
            // 最终兜底：无类型
            try {
                performStartForeground(FOREGROUND_SERVICE_ID, notification);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            try {
                performStartForeground(FOREGROUND_SERVICE_ID, notification,
                        ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                performStartForeground(FOREGROUND_SERVICE_ID, notification,
                        ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                performStartForeground(FOREGROUND_SERVICE_ID, notification);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            try {
                performStartForeground(FOREGROUND_SERVICE_ID, notification);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 如果所有尝试都失败，这是致命错误
        // 但 startForegroundService() 要求必须调用 startForeground，所以即使失败也要调一次
        // 使用空通知作为最终兜底（可能导致通知不显示，但不会崩溃）
        try {
            Notification emptyNotification = new NotificationCompat.Builder(this, CHANNEL_ID)
                    .setSmallIcon(R.mipmap.ic_launcher)
                    .setContentTitle(AppUtils.getAppName())
                    .build();
            startForeground(FOREGROUND_SERVICE_ID, emptyNotification);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Notification buildFallbackNotification() {
        try {
            createNotificationChannel();
        } catch (Exception ignored) {
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(AppUtils.getAppName())
                .setContentText(AppUtils.getAppName() + "正在运行")
                .setOngoing(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setCategory(NotificationCompat.CATEGORY_SERVICE);
        return builder.build();
    }

    /**
     * 包装 startForeground，供单元测试覆盖模拟异常
     */
    protected void performStartForeground(int id, Notification notification, int foregroundServiceType) {
        startForeground(id, notification, foregroundServiceType);
    }

    /**
     * 包装 startForeground，供单元测试覆盖模拟异常
     */
    protected void performStartForeground(int id, Notification notification) {
        startForeground(id, notification);
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            int importance = Build.VERSION.SDK_INT >= 34
                    ? NotificationManager.IMPORTANCE_DEFAULT
                    : NotificationManager.IMPORTANCE_LOW;

            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    CHANNEL_NAME,
                    importance
            );
            channel.setDescription("保持应用在后台运行");
            channel.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);
            // Android 14+ 设置前台服务行为
            if (Build.VERSION.SDK_INT >= 34) {
                channel.setBlockable(false);
            }

            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(channel);
            }
        }
    }

    private void setupWakeLock() {
        try {
            PowerManager powerManager = (PowerManager) getSystemService(POWER_SERVICE);
            if (powerManager != null) {
                wakeLock = powerManager.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, WAKELOCK_TAG);
                wakeLock.acquire(1000 * 60 * 1000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onDestroy() {
        releaseWakeLock();
        stopForeground(true);
        super.onDestroy();
    }

    private void releaseWakeLock() {
        try {
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
