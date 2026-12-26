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


import com.benben.basecommon.bean.MessageEvent;
import com.benben.widget.R;

import org.greenrobot.eventbus.EventBus;


/**
 * 倒计时
 */
public class CustomCountDownLL extends LinearLayout {

    private TextView day_tv, tv_day_unit, hourTv, tv_hour_unit, minTv, tv_minute_unit, secondTv;
    private Context context;
    private CountDownTimer countDownTimer;
    private Drawable itemBg;

    public CustomCountDownLL(Context context) {
        this(context, null, 0);
    }

    public CustomCountDownLL(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CustomCountDownLL(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.context = context;
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.count_down);
        itemBg = typedArray.getDrawable(R.styleable.count_down_item_bg);
        typedArray.recycle();
        initView();
    }

    public void initView() {
        View view = LayoutInflater.from(context).inflate(R.layout.countdownll_item, null);
        addView(view);
        day_tv = view.findViewById(R.id.day_tv);
        tv_day_unit = view.findViewById(R.id.tv_day_unit);


        if (itemBg != null) {
            day_tv.setBackground(itemBg);
        }

        hourTv = view.findViewById(R.id.hour_tv);
        tv_hour_unit = view.findViewById(R.id.tv_hour_unit);
        if (itemBg != null) {
            hourTv.setBackground(itemBg);
        }
        minTv = view.findViewById(R.id.minute_tv);
        tv_minute_unit = view.findViewById(R.id.tv_minute_unit);


        if (itemBg != null) {
            minTv.setBackground(itemBg);
        }


        secondTv = view.findViewById(R.id.second_tv);
        if (itemBg != null) {
            secondTv.setBackground(itemBg);
        }

    }


    /**
     * 1 时带天  带背景  ， 2 时  不带天， 不带背景
     *
     * @param countDownNum
     * @param type
     */
    public void setCountDownNum(long countDownNum, String type) {
        if (countDownNum <= 0) {
            return;
        }
        countDownTimer = new CountDownTimer(countDownNum , 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                CustomCountDownLL.this.setVisibility(VISIBLE);
                TimeModel timeModel = longToTimeModel(millisUntilFinished / 1000);


                //判断天是不是0
                if ((timeModel.getDay() + "").equals("0")) {
                    day_tv.setVisibility(GONE);
                    tv_day_unit.setVisibility(GONE);
                } else {
                    tv_day_unit.setVisibility(VISIBLE);
                    day_tv.setVisibility(VISIBLE);
                    day_tv.setText(timeModel.getDay());
                }

                //判断小时是不是以0  开头
                if ((timeModel.getHour() + "").startsWith("0")) {
                    //截取掉 开头的0
                    hourTv.setText((timeModel.getHour() + "").substring(1));
                } else {
                    hourTv.setText(timeModel.getHour());
                }


                minTv.setText(timeModel.getMinute());
                secondTv.setText(timeModel.getSecond());

//                //判断是 列表， 还是详情
//                if ("1".equals(type)) {
//                    day_tv.setBackgroundResource(R.drawable.shape_coountdown);
//                    day_tv.setWidth(70);
//                    day_tv.setHeight(70);
//                    hourTv.setBackgroundResource(R.drawable.shape_coountdown);
//                    hourTv.setWidth(70);
//                    hourTv.setHeight(70);
//                    minTv.setBackgroundResource(R.drawable.shape_coountdown);
//                    minTv.setWidth(70);
//                    minTv.setHeight(70);
//                    secondTv.setBackgroundResource(R.drawable.shape_coountdown);
//                    secondTv.setWidth(70);
//                    secondTv.setHeight(70);
//                    //天
//                    tv_day_unit.setTextColor(0xff333333);
//                    tv_day_unit.setPadding(8, 8, 8, 8);
//                    //时
//                    tv_hour_unit.setText(":");
//                    tv_hour_unit.setTextColor(0xff28F3D3);
//                    tv_hour_unit.setPadding(8, 8, 8, 8);
//
//                    //分
//                    tv_minute_unit.setText(":");
//                    tv_minute_unit.setTextColor(0xff28F3D3);
//                    tv_minute_unit.setPadding(8, 8, 8, 8);
//
//
//                } else if ("2".equals(type)) {
//
//                    tv_hour_unit.setText("小时");
//                    tv_minute_unit.setText("分");
//                }
                tv_hour_unit.setText(":");
                tv_minute_unit.setText(":");
            }

            @Override
            public void onFinish() {
                stopTimer();

                EventBus.getDefault().post(new MessageEvent(MessageEvent.COUNT_DOWN_END));

                CustomCountDownLL.this.setVisibility(GONE);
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

    public void hideview() {
        tv_day_unit.setText("天");
        tv_hour_unit.setText("时");
        minTv.setVisibility(GONE);
        tv_minute_unit.setVisibility(GONE);
        secondTv.setVisibility(GONE);

    }


    public void hideview2() {
        tv_day_unit.setText("天");
        tv_hour_unit.setText("时");
        tv_minute_unit.setText("分");

    }

    public void changeview() {
        tv_hour_unit.setText(":");
        tv_minute_unit.setText(":");
    }
}