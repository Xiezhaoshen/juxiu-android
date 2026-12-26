package com.benben.widget.countdown;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.benben.widget.R;


public class Adapter_CountDownLL extends LinearLayout {

    private TextView day_tv, hourTv, minTv, secondTv;
    private Context context;
    private CountDownTimer countDownTimer;
    private Drawable itemBg;

    public Adapter_CountDownLL(Context context) {
        this(context, null, 0);
    }

    public Adapter_CountDownLL(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public Adapter_CountDownLL(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.context = context;
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.count_down);
        itemBg = typedArray.getDrawable(R.styleable.count_down_item_bg);
        typedArray.recycle();
        initView();
    }

    public void initView() {
        View view = LayoutInflater.from(context).inflate(R.layout.adapter_countdownll, null);
        addView(view);
        day_tv = view.findViewById(R.id.day_tv);
        if (itemBg != null) {
            day_tv.setBackground(itemBg);
        }

        hourTv = view.findViewById(R.id.hour_tv);
        if (itemBg != null) {
            hourTv.setBackground(itemBg);
        }
        minTv = view.findViewById(R.id.minute_tv);
        if (itemBg != null) {
            minTv.setBackground(itemBg);
        }


        secondTv = view.findViewById(R.id.second_tv);
        if (itemBg != null) {
            secondTv.setBackground(itemBg);
        }

    }


    public void setCountDownNum(long countDownNum) {
        if (countDownNum <= 0) {
            return;
        }

        if (countDownTimer !=null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }

        countDownTimer = new CountDownTimer(countDownNum * 1000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                Adapter_CountDownLL.this.setVisibility(VISIBLE);
                TimeModel timeModel = longToTimeModel(millisUntilFinished / 1000);
                day_tv.setText(timeModel.getDay());
                hourTv.setText(timeModel.getHour());
                minTv.setText(timeModel.getMinute());
                secondTv.setText(timeModel.getSecond());
            }

            @Override
            public void onFinish() {
                stopTimer();
                Adapter_CountDownLL.this.setVisibility(GONE);
            }
        };
        countDownTimer.start();
    }

    public void stopTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
    }

    class TimeModel {
        String day;
        String hour;
        String minute;
        String second;

        TimeModel(String day, String hour, String minute, String second) {
            this.day = day;
            this.hour = hour;
            this.minute = minute;
            this.second = second;
        }

        String getDay() {
            return day;
        }

        String getHour() {
            return hour;
        }

        String getMinute() {
            return minute;
        }

        String getSecond() {
            return second;
        }
    }


    private TimeModel longToTimeModel(long m) {
        long min = 60;
        long hour = min * 60;
        long day = 24 * hour;

        long dayNum = m / day;//天 显示为一位数
        long hourNum = m % day / hour;
        long minNum = m % hour / min;
        long secNum = m % min;
        String hourNumStr;
        if (0 <= hourNum && hourNum <= 9) {
            hourNumStr = "0" + hourNum;
        } else {
            hourNumStr = "" + hourNum;
        }
        String minNumStr;
        if (0 <= minNum && minNum <= 9) {
            minNumStr = "0" + minNum;
        } else {
            minNumStr = "" + minNum;
        }
        String secNumStr;
        if (0 <= secNum && secNum <= 9) {
            secNumStr = "0" + secNum;
        } else {
            secNumStr = "" + secNum;
        }
        return new TimeModel(dayNum + "", hourNumStr, minNumStr, secNumStr);
    }
}