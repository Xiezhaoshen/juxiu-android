package com.phyl.app.frame.ui;

import android.content.Intent;
import android.os.Handler;
import android.os.Message;

import androidx.annotation.NonNull;

import com.phyl.app.frame.AppApplication;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.base.utils.CacheUtil;
import com.phyl.app.frame.dialog.UserTreatyDialog;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivitySplashBinding;
import com.benben.mvp.BaseMVPActivity;


public class SplashActivity extends BaseMVPActivity<ActivitySplashBinding> {


    /** 启动页最短展示时间，避免一帧闪过造成闪烁感 */
    private static final long MIN_SPLASH_MS = 250L;
    /** 最长等待时间；SDK 没就绪也不无限等，到点直接进首页 */
    private static final long MAX_SPLASH_MS = 1200L;
    /** 轮询 SDK 就绪状态的间隔 */
    private static final long READY_POLL_MS = 50L;

    private MyHandler mHandler = new MyHandler();
    /** 启动页开始展示的时刻，用于计算已等待时长 */
    private final long splashStartAt = android.os.SystemClock.elapsedRealtime();

    private class MyHandler extends Handler {
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            goFinish();
        }
    }


    private void initView() {
        showGuidelines();
    }

    public void showGuidelines() {
        if (isUserStatus()) {
            // 原来固定等 3 秒，用户体感很慢。
            // 改为：SDK 就绪就立刻跳，只保证最短展示时间，最长不超过 1.2 秒。
            waitSdkThenFinish();
        } else {
            //未启动过用户协议弹框
            UserTreatyDialog tipsDialog = new UserTreatyDialog(this, new UserTreatyDialog.setOnClick() {
                @Override
                public void onClick() {
                    CacheUtil mCacheUtil = new CacheUtil();
                    mCacheUtil.saveUserStatus(1);
                    AppApplication.instance.initSdk();
                    goFinish();
                }
            });
            tipsDialog.show();
        }

    }

    /**
     * 等 SDK 初始化完成后立即跳转。
     * <p>
     * 之前是 {@code sendEmptyMessageDelayed(0, 3000)} 死等 3 秒，无论是否已经准备好。
     * 现在只要初始化完成就放行，同时保留最短展示时间避免闪烁，并设上限兜底。
     */
    private void waitSdkThenFinish() {
        Runnable checker = new Runnable() {
            @Override
            public void run() {
                long elapsed = android.os.SystemClock.elapsedRealtime() - splashStartAt;
                boolean sdkReady = AppApplication.instance != null
                        && AppApplication.instance.isSdkReady();
                boolean minShown = elapsed >= MIN_SPLASH_MS;
                boolean timedOut = elapsed >= MAX_SPLASH_MS;
                if ((sdkReady && minShown) || timedOut) {
                    mHandler.removeCallbacks(this);
                    mHandler.sendEmptyMessage(0);
                    return;
                }
                mHandler.postDelayed(this, READY_POLL_MS);
            }
        };
        mHandler.postDelayed(checker, MIN_SPLASH_MS);
    }

    //判断是否有第一次启动过
    private boolean isUserStatus() {
        CacheUtil mCacheUtil = new CacheUtil();
        int mCacheUtils = mCacheUtil.getUserStatus();
        if (mCacheUtils == -1) {
            //未启动过并且未同意协议
            return false;
        } else {//已启动过并且同意协议
            return true;
        }
    }

    /**
     * @author MI CHUN LAI
     * @description 页面逻辑执行完跳转到首页或者登录去
     */
    private void goFinish() {

        if (AccountManger.getInstance().isLogin()) {
            if (AccountManger.getInstance().getUserInfo().getSex() == 0) {
                openActivity(PhoneLoginActivity.class);
//                openActivity(LoginActivity.class);
            } else {
                routeActivity(RoutePathCommon.ACTIVITY_MAIN);
            }
        } else {
            openActivity(PhoneLoginActivity.class);
//            openActivity(LoginActivity.class);
        }
        finish();
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_splash;
    }

    @Override
    protected void onInitView() {
        if (!this.isTaskRoot()) {
            Intent mainIntent = getIntent();
            String action = mainIntent.getAction();
            if (mainIntent.hasCategory(Intent.CATEGORY_LAUNCHER) && Intent.ACTION_MAIN.equals(action)) {
                finish();
                return;
            }
        }
        initView();
    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected void onDestroy() {
        if (mHandler != null) {
            mHandler.removeCallbacksAndMessages(null);
        }
        super.onDestroy();
    }
}