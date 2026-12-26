package com.benben.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;



/**
 * Created by huangminzheng on 2017/9/11 下午3:50.
 * Email:ahtchmz@gmail.com
 */


public class CustomTimeDeadTextView extends AppCompatTextView {

    private Context mContext;
    private TimeDeadLine deadLine;
    private int time;

    public CustomTimeDeadTextView(Context context) {
        this(context, null);
    }

    public CustomTimeDeadTextView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
        initView(context,attrs);
    }



    public CustomTimeDeadTextView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mContext = context;
        initView(context,attrs);
    }
    private void initView(Context context, AttributeSet attrs) {
        TypedArray ta = getContext().obtainStyledAttributes(attrs, R.styleable.CustomTimeDeadTextView);
        time = ta.getInt(R.styleable.CustomTimeDeadTextView_ctd_time, 60);

        ta.recycle();
        setText(getResources().getString(R.string.get_code));
    }
    /**
     * 开始倒计时
     *
     * @param timeDead 倒计时时间(以秒为单位)
     */
    public void startTimeDead(int timeDead) {
        deadLine = new TimeDeadLine(timeDead * 1000, 1000);
        deadLine.start();
    }

    /**
     * 开始倒计时(默认60秒)
     */
    public void startTimeDead() {
        deadLine = new TimeDeadLine(time* 1000, 1000);
        deadLine.start();
    }

    public void cancelTimeDead() {
        if (deadLine != null) {
            deadLine.cancel();
        }
    }

    /**
     * 倒计时
     */
    private class TimeDeadLine extends CountDownTimer {

        public TimeDeadLine(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override
        public void onTick(long millisUntilFinished) {
            setClickable(false);
            setEnabled(false);
            String time = millisUntilFinished / 1000+"s";

            setText(time);
        }

        @Override
        public void onFinish() {
            setClickable(true);
            setEnabled(true);
            setText(getResources().getString(R.string.get_code));
        }
    }

}
