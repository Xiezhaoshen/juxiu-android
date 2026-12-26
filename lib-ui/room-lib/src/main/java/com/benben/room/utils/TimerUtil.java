package com.benben.room.utils;


import android.annotation.SuppressLint;
import android.os.CountDownTimer;
import android.widget.TextView;

import com.blankj.utilcode.util.StringUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

/**
 * 获取验证码倒计时
 * Created by Administrator on 2016/8/19 0019.
 */
public class TimerUtil {

    private TextView tv;

    public long millisInFuture = 3600000;

    private TextView tvHour;
    private TextView tvMinute;
    private TextView tvSecond;
    private TextView tvMillisecond;

    private String mContent;

    public TimerUtil(TextView tv) {
        this.tv = tv;
    }

    /**
     * @param millisInFuture
     * @param tv
     * @param type           1正常  2惩罚
     */
    public TimerUtil(long millisInFuture, TextView tv, String type) {
        this.millisInFuture = millisInFuture;

        halfHourTimer = new CountDownTimer(millisInFuture, 1000) {
            @SuppressLint("SetTextI18n")
            @Override
            public void onTick(long millisUntilFinished) {
                long hour = millisUntilFinished / (60 * 60 * 1000);
                long minute = (millisUntilFinished - hour * 60 * 60 * 1000) / (60 * 1000);
                long second = (millisUntilFinished - hour * 60 * 60 * 1000 - minute * 60 * 1000) / 1000;
                if (second >= 60) {
                    second = second % 60;
                    minute += second / 60;
                }
                if (minute >= 60) {
                    minute = minute % 60;
                    hour += minute / 60;
                }
                String sh = "";
                String sm = "";
                String ss = "";
                if (hour < 10) {
                    sh = "0" + String.valueOf(hour);
                } else {
                    sh = String.valueOf(hour);
                }
                if (minute < 10) {
                    sm = "0" + String.valueOf(minute);
                } else {
                    sm = String.valueOf(minute);
                }
                if (second < 10) {
                    ss = "0" + String.valueOf(second);
                } else {
                    ss = String.valueOf(second);
                }
                if (type.equals("1")) {
                    String strtime = sm + ":" + ss;
                    tv.setText("PK" + strtime);

                } else if (type.equals("2")) {
                    String strtime = sm + ":" + ss;
                    tv.setText("惩罚" + strtime);
                } else if (type.equals("3")) {
                    String strtime = sh + ":" + sm + ":" + ss;
                    if (!StringUtils.isEmpty(mContent)) {
                        tv.setText(mContent + strtime);
                    } else {
                        tv.setText(strtime);
                    }
                } else if (type.equals("4")) {
                    tv.setText("关闭(" + millisUntilFinished / 1000 + "s)");
                } else if (type.equals("5")) {
                    String strtime = sm + ":" + ss;
                    tv.setText("" + strtime);
                }

            }

            @Override
            public void onFinish() {
                tv.setEnabled(true);
                if (onTimeFinishCallback != null) {
                    onTimeFinishCallback.onFinish();
                }
            }
        };
        this.tv = tv;
    }

    public TimerUtil(TextView tv, String s) {
        this.tv = tv;
        this.mContent = s;
    }

    public TimerUtil(TextView tvHour, TextView tvMinute, TextView tvSecond, TextView tvMillisecond) {
        this.tvHour = tvHour;
        this.tvMinute = tvMinute;
        this.tvSecond = tvSecond;
        this.tvMillisecond = tvMillisecond;
    }

    public void timers() {
        timer.start();
    }

    public void halfHourTimers() {
        halfHourTimer.start();
    }

    public void halfMillSecondTimers() {
        halfMillsecondTimer.start();
    }

    public CountDownTimer timer = new CountDownTimer(60000, 1000) {
        @Override
        public void onTick(long millisUntilFinished) {
            tv.setEnabled(false);
            tv.setText((millisUntilFinished / 1000) + "秒");
        }

        @Override
        public void onFinish() {
            tv.setEnabled(true);
            tv.setText("获取验证码");
            if (onTimeFinishCallback != null) {
                onTimeFinishCallback.onFinish();
            }
        }
    };

    /**
     * 倒计时  时分秒
     */
    public CountDownTimer halfHourTimer = new CountDownTimer(millisInFuture, 1000) {
        @Override
        public void onTick(long millisUntilFinished) {
            long hour = millisUntilFinished / (60 * 60 * 1000);
            long minute = (millisUntilFinished - hour * 60 * 60 * 1000) / (60 * 1000);
            long second = (millisUntilFinished - hour * 60 * 60 * 1000 - minute * 60 * 1000) / 1000;
            if (second >= 60) {
                second = second % 60;
                minute += second / 60;
            }
            if (minute >= 60) {
                minute = minute % 60;
                hour += minute / 60;
            }
            String sh = "";
            String sm = "";
            String ss = "";
            if (hour < 10) {
                sh = "0" + String.valueOf(hour);
            } else {
                sh = String.valueOf(hour);
            }
            if (minute < 10) {
                sm = "0" + String.valueOf(minute);
            } else {
                sm = String.valueOf(minute);
            }
            if (second < 10) {
                ss = "0" + String.valueOf(second);
            } else {
                ss = String.valueOf(second);
            }
            String strtime = sh + ":" + sm + ":" + ss;
            if (!StringUtils.isEmpty(mContent)) {
                tv.setText(mContent + strtime);
            } else {
                tv.setText(strtime);
            }
        }

        @Override
        public void onFinish() {
            tv.setEnabled(true);
            if (onTimeFinishCallback != null) {
                onTimeFinishCallback.onFinish();
            }
        }
    };

    public interface OnTimeFinishCallback {
        void onFinish();
    }

    private OnTimeFinishCallback onTimeFinishCallback;

    public void setOnTimeFinishCallback(OnTimeFinishCallback onTimeFinishCallback) {
        this.onTimeFinishCallback = onTimeFinishCallback;
    }

    /**
     * 倒计时  时分秒
     */
    public CountDownTimer halfMillsecondTimer = new CountDownTimer(millisInFuture, 1) {
        @Override
        public void onTick(long millisUntilFinished) {
            long hour = millisUntilFinished / (60 * 60 * 1000);
            long minute = (millisUntilFinished - hour * 60 * 60 * 1000) / (60 * 1000);
            long second = (millisUntilFinished - hour * 60 * 60 * 1000 - minute * 60 * 1000) / 1000;
            long millsecond = (millisUntilFinished - hour * 60 * 60 * 1000 - minute * 60 * 1000 - second * 1000);
            if (second >= 60) {
                second = second % 60;
                minute += second / 60;
            }
            if (minute >= 60) {
                minute = minute % 60;
                hour += minute / 60;
            }
            String sh = "";
            String sm = "";
            String ss = "";
            if (hour < 10) {
                sh = "0" + String.valueOf(hour);
            } else {
                sh = String.valueOf(hour);
            }
            if (minute < 10) {
                sm = "0" + String.valueOf(minute);
            } else {
                sm = String.valueOf(minute);
            }
            if (second < 10) {
                ss = "0" + String.valueOf(second);
            } else {
                ss = String.valueOf(second);
            }
            String strtime = sh + ":" + sm + ":" + ss;
            if (tvHour != null)
                tvHour.setText(sh);
            if (tvMinute != null)
                tvMinute.setText(sm);
            if (tvSecond != null)
                tvSecond.setText(ss);
            if (tvMillisecond != null)
                tvMillisecond.setText(String.valueOf(millsecond));
        }

        @Override
        public void onFinish() {
            tvHour.setEnabled(true);
            tvMinute.setEnabled(true);
            tvSecond.setEnabled(true);
            tvMillisecond.setEnabled(true);
        }
    };


    /**
     * 获取随机验证码
     */
    public static String getNum() {
        StringBuilder sb = new StringBuilder();
        //随机生成6位数  发送到聚合
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            int a = random.nextInt(10);
            sb.append(a);
        }
        return sb.toString();
    }

    public static String times(String time) {
        SimpleDateFormat sdr = new SimpleDateFormat("yyyy-MM-dd  HH:mm");
        @SuppressWarnings("unused")
        long lcc = Long.valueOf(time);
        int i = Integer.parseInt(time);
        String times = sdr.format(new Date(i * 1000L));
        return times;
    }

    public void onDestroy() {
        millisInFuture = 0;
        if (timer != null) {
            timer.cancel();
            timer = null;
            tv = null;
        }
        if (halfHourTimer != null) {
            halfHourTimer.cancel();
            halfHourTimer = null;
            tvHour = null;
            tvMinute = null;
            tvSecond = null;
            tvMillisecond = null;
        }
    }

}
