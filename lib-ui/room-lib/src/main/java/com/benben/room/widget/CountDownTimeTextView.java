package com.benben.room.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * 秒-倒计时
 */
public class CountDownTimeTextView extends androidx.appcompat.widget.AppCompatTextView {
    private final Handler mHandler = new Handler();
    private Runnable mCountdownRunnable;
    private long mCountdownTime = 180; // 倒计时时间，单位秒
    private OnTimeDownListener onTimeDownListener;
    private boolean isCountingDown = false;

    public CountDownTimeTextView(@NonNull Context context) {
        super(context);
    }

    public CountDownTimeTextView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public CountDownTimeTextView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public void startCountdown(long countdownTime) {
        mCountdownTime = countdownTime; // 重置倒计时时间
        if (!isCountingDown) {
            isCountingDown = true;
            mCountdownRunnable = new Runnable() {
                @Override
                public void run() {
                    if (mCountdownTime > 0) {
                        mCountdownTime--;
                        setText(String.format("%ds", mCountdownTime));
                        mHandler.postDelayed(this, 1000); // 每秒执行一次
                        if (onTimeDownListener != null) {
                            onTimeDownListener.onTime(mCountdownTime);
                        }
                    } else {
                        setText("0s");
                        // 倒计时结束后的操作
                        isCountingDown = false;
                        if (onTimeDownListener != null) {
                            onTimeDownListener.onEnd();
                        }
                        stopCountdown();
                    }
                }
            };
            mHandler.postDelayed(mCountdownRunnable, 1000); // 启动倒计时
        }
    }

    public void restartCountdown(long countdownTime) {
        stopCountdown(); // 停止当前倒计时
        startCountdown(countdownTime); // 重新启动倒计时
    }

    public void stopCountdown() {
        if (mCountdownRunnable != null) {
            mHandler.removeCallbacks(mCountdownRunnable);
            mCountdownRunnable = null;
        }
        isCountingDown = false;
    }

    public void setOnTimeDownListener(OnTimeDownListener onTimeDownListener) {
        this.onTimeDownListener = onTimeDownListener;
    }

    public interface OnTimeDownListener {
        void onTime(long time);

        void onEnd();
    }
}
