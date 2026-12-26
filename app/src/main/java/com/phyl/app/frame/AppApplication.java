package com.phyl.app.frame;


import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;

import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.frame.SelectHeaderActivity;
import com.benben.frame.base.BuildConfig;
import com.benben.frame.base.app.BaseApp;
import com.benben.frame.base.utils.CacheUtil;
import com.benben.frame.login.BindPhoneActivity;
import com.benben.frame.login.ChooseSexActivity;
import com.benben.frame.login.ForgetPasswordActivity;
import com.benben.frame.login.LoginActivity;
import com.benben.frame.login.LoginIdActivity;
import com.benben.frame.login.RegisterActivity;
import com.benben.room.activity.AdminManagerActivity;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.activity.GiftEventActivity;
import com.benben.room.activity.ManagerRoomActivity;
import com.benben.room.activity.RoomRankActivity;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.RoomWindowManager;
import com.benben.share.utils.UMShareUtils;
import com.benben.utils.BigImageLoader;
import com.blankj.utilcode.util.NotificationUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ServiceUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.Glide;
import com.github.gzuliyujiang.dialog.DialogColor;
import com.github.gzuliyujiang.dialog.DialogConfig;
import com.github.gzuliyujiang.dialog.DialogStyle;
import com.phyl.app.R;
import com.phyl.app.frame.service.IForegroundService;
import com.phyl.app.frame.ui.PhoneLoginActivity;
import com.phyl.app.frame.ui.SplashActivity;
import com.phyl.app.frame.ui.home.activity.HomeRankActivity;
import com.previewlibrary.ZoomMediaLoader;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.qcloud.tuikit.tuicallkit.base.BaseCallActivity;

import me.jessyan.autosize.AutoSizeConfig;

public class AppApplication extends BaseApp implements LifecycleObserver {
    public static Context mContext;
    public static AppApplication instance;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    public static final String[] apps = {
            "com.benben.frame.base.app.BaseApplication",
            "com.benben.frame.login.app.LoginApplication",
            "com.benben.frame.settings.app.SettingsApplication",
            "com.benben.frame.home.app.HomeApplication",
            "com.benben.frame.message.app.MessageApplication",
            "com.benben.frame.mine.app.MineApplication",
            "com.benben.frame.video.app.VideoApplication",
    };
    private boolean isServiceStarting = false;
    /** SDK 初始化是否已完成，启动页据此决定何时跳转，避免死等固定秒数 */
    private volatile boolean sdkReady = false;

    public boolean isSdkReady() {
        return sdkReady;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        mContext = this.getApplicationContext();
        instance = this;
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        initModuleApp(this);
        ZoomMediaLoader.getInstance().init(new BigImageLoader());
        ToastUtils.getDefaultMaker().setGravity(Gravity.CENTER, 0, 0);
        if (BuildConfig.DEBUG) {
            ARouter.openLog(); //打印日志
            ARouter.openDebug();//开启调试模式
        }
        ARouter.init(this);
        CacheUtil mCacheUtil = new CacheUtil();
        if (mCacheUtil.getUserStatus() == 1) {
            initSdk();
        }
        initToast();
        initSmart();
        initDialog();
        AutoSizeConfig.getInstance()
                .setDesignWidthInDp(375)
                .setDesignHeightInDp(812)
                .setBaseOnWidth(true)
                .setUseDeviceSize(false)
                .setExcludeFontScale(true)
                .setLog(BuildConfig.DEBUG);

//        MultiDex.install(this);
        RoomWindowManager.getInstance(this).addExcludedActivity(LoginActivity.class);
        RoomWindowManager.getInstance(this).addBulletExcludedActivity(LoginActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(SplashActivity.class);
        RoomWindowManager.getInstance(this).addBulletExcludedActivity(SplashActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(PhoneLoginActivity.class);
        RoomWindowManager.getInstance(this).addBulletExcludedActivity(PhoneLoginActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(RegisterActivity.class);
        RoomWindowManager.getInstance(this).addBulletExcludedActivity(RegisterActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(LoginIdActivity.class);
        RoomWindowManager.getInstance(this).addBulletExcludedActivity(LoginIdActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(ForgetPasswordActivity.class);
        RoomWindowManager.getInstance(this).addBulletExcludedActivity(ForgetPasswordActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(BindPhoneActivity.class);
        RoomWindowManager.getInstance(this).addBulletExcludedActivity(BindPhoneActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(ChooseSexActivity.class);
        RoomWindowManager.getInstance(this).addBulletExcludedActivity(ChooseSexActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(SelectHeaderActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(ChatRoomActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(BaseCallActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(ManagerRoomActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(AdminManagerActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(RoomRankActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(HomeRankActivity.class);
        RoomWindowManager.getInstance(this).addExcludedActivity(GiftEventActivity.class);
        RoomWindowManager.getInstance(this).addBulletExcludedActivity(BaseCallActivity.class);
    }

    private void initDialog() {
        DialogConfig.setDialogStyle(DialogStyle.Default);
        DialogConfig.setDialogColor(new DialogColor()
                .cancelTextColor(ContextCompat.getColor(this, R.color.dialog_left))
                .titleTextColor(ContextCompat.getColor(this, R.color.dialog_title))
                .okTextColor(ContextCompat.getColor(this, R.color.dialog_right)));
    }

    private void initToast() {
        //将toast 设置到中间
        ToastUtils.getDefaultMaker().setBgColor(ContextCompat.getColor(this, R.color.color_0e0d12));
        ToastUtils.getDefaultMaker().setTextColor(ContextCompat.getColor(this, R.color.white));
        ToastUtils.getDefaultMaker().setGravity(Gravity.CENTER, 0, 0);
    }

    public boolean isCustomerService() {
        return false;
    }

    /**
     *
     */
    public void initSdk() {
        for (String appClassName : apps) {
            try {
                Class<?> name = Class.forName(appClassName);
                BaseApp baseApp = (BaseApp) name.newInstance();
                baseApp.initSdk(this);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e) {
                e.printStackTrace();
            }
        }
        UMShareUtils.getInstance().initUm(this);
        ToastUtils.getDefaultMaker().setGravity(Gravity.CENTER, 0, 0);
        CrashReport.initCrashReport(getApplicationContext());
        // 无论各模块 SDK 是否全部成功，这里都算"可以进入下一步"，
        // 避免启动页因为某个 SDK 失败而一直等到超时。
        sdkReady = true;
    }


    /**
     * 初始化模块application
     *
     * @param application
     */
    public void initModuleApp(Application application) {
        for (String appClassName : apps) {
            try {
                Class<?> name = Class.forName(appClassName);
                BaseApp baseApp = (BaseApp) name.newInstance();
                baseApp.initModuleApp(application);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e) {
                e.printStackTrace();
            }

        }
    }

    @Override
    public void onTerminate() {
        super.onTerminate();
        ARouter.getInstance().destroy();
    }


    public void initSmart() {
        //设置全局的Header构建器
        SmartRefreshLayout.setDefaultRefreshHeaderCreator((context, layout) -> {
            layout.setPrimaryColorsId(com.benben.widget.R.color.white, com.benben.widget.R.color.white);//全局设置主题颜色
            return new ClassicsHeader(context);//.setTimeFormat(new DynamicTimeFormat("更新于 %s"));//指定为经典Header，默认是 贝塞尔雷达Header
        });
        //设置全局的Footer构建器
        SmartRefreshLayout.setDefaultRefreshFooterCreator((context, layout) -> {
            //指定为经典Footer，默认是 BallPulseFooter
            layout.setPrimaryColorsId(com.benben.widget.R.color.white, com.benben.widget.R.color.white);//全局设置主题颜色
            return new ClassicsFooter(context).setDrawableSize(20);
        });
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onAppForeground() {
        isServiceStarting = false;
        // 取消待执行的后台服务启动任务
        mHandler.removeCallbacks(this::startForegroundServiceIfNeeded);
        try {
            NotificationUtils.cancelAll();
            ServiceUtils.stopService(IForegroundService.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onAppBackground() {
        if (ObjectUtils.isNotEmpty(RoomDataManager.getInstance().getRoomDetails().getId())) {
            if (!isServiceStarting) {
                isServiceStarting = true;
                // 延迟启动，避免应用刚切后台时状态不稳定导致 startForeground 失败
                mHandler.postDelayed(this::startForegroundServiceIfNeeded, 500);
            }
        }
    }

    /**
     * 根据系统版本选择合适的方式启动前台服务
     */
    private void startForegroundServiceIfNeeded() {
        try {
            Intent intent = new Intent(this, IForegroundService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                try {
                    startService(intent);
                } catch (IllegalStateException e) {
                    startForegroundService(intent);
                }
            } else {
                startService(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
            isServiceStarting = false;
        }
    }

    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        switch (level) {
            case TRIM_MEMORY_RUNNING_MODERATE:
            case TRIM_MEMORY_RUNNING_LOW:
            case TRIM_MEMORY_RUNNING_CRITICAL:
            case TRIM_MEMORY_UI_HIDDEN:
            case TRIM_MEMORY_BACKGROUND:
            case TRIM_MEMORY_MODERATE:
            case TRIM_MEMORY_COMPLETE:
                Glide.get(this).trimMemory(level);
                break;
        }
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        Glide.get(this).clearMemory();
    }
}
