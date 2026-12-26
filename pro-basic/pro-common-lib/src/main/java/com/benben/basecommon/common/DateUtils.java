package com.benben.basecommon.common;

import com.blankj.utilcode.util.TimeUtils;

import java.util.Calendar;
import java.util.Date;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/7/12
 * Time: 15:32
 * 项目名称：基础框架
 * 类名称：日期相关工具类
 */
public class DateUtils {
    public static  final  String DATA_FORMAT_YMD = "yyyy-MM-dd";
    public static  final  String DATA_FORMAT_MD = "MM-dd";
    public static  final  String DATA_FORMAT_YMD_HM = "yyyy-MM-dd HH:mm";
    public static  final  String DATA_FORMAT_HM = "HH:mm";
    /**
     * 时间格式转换
     *
     * @param time    yyyy-MM-dd HH:mm:s
     * @param pattern 要转换的时间格式
     * @return
     */
    public static String dateFormat(String time, String pattern) {

        return TimeUtils.millis2String(TimeUtils.string2Millis(time), pattern);
    }

    /**
     * 时间格式转换
     *
     * @param time yyyy-MM-dd HH:mm:s
     * @return
     */
    public static String dateFormatDynamics(String time) {
        long nowMills = TimeUtils.getNowMills();
        long millis = TimeUtils.string2Millis(time);
        if (millis > nowMills) {
            return time;
        }
        Date nowDate = TimeUtils.getNowDate();
        Date date = TimeUtils.string2Date(time);

        int nowDay = nowDate.getDay();
        int nowYear = nowDate.getYear();
        int day = date.getDay();
        int year = date.getYear();

        String timeDate = time;
        if (nowDay == day) {
            timeDate = getDayFormat(nowMills - millis);
        } else {
            int days = nowDay - day;
            if (days == 1) {
                timeDate = "昨天";
            } else if (days == 2) {
                timeDate = "前天";
            } else if (days > 2) {
                if (nowDate.getMonth() == date.getMonth()) timeDate = days + "天前";
                else if(nowYear == year)
                    timeDate = TimeUtils.millis2String(millis, "MM-dd");
                else  timeDate = TimeUtils.millis2String(millis, "yyyy-MM-dd");
            }
        }

        return timeDate;
    }

    private static String getDayFormat(long l) {
        String day = "";
        long min = 60000;
        if (l < 15000) {
            day = "刚刚";
        }
        if (l < min) {
            day = l / 1000 + "秒前";
        }
        if (l < 60 * min && l >= min) {
            day = l / min + "分钟前";
        }
        if (l >= 60 * min) {
            day = l / (60 * min) + "小时前";
        }
        return day;
    }

    // 获取指定年份和月份的最大天数，默认获取当前月份的最大天数
    public static int getMonthMaxDay(int year, int month) {
        Calendar cal = Calendar.getInstance();

        // 如果没有传入年份和月份，则默认使用当前年份和月份
        if (year == 0) {
            year = cal.get(Calendar.YEAR);
        }
        if (month == 0) {
            month = cal.get(Calendar.MONTH) + 1; // Calendar.MONTH 是 0-based，1月为0，2月为1，以此类推
        }

        // 设置指定的年份和月份
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, month - 1); // 设置月份时需要减去 1

        // 返回该月份的最大天数
        return cal.getActualMaximum(Calendar.DAY_OF_MONTH);
    }
    // 获取某年某月有多少个完整星期
    public static int getWeekCount(int year, int month) {
        Calendar cal = Calendar.getInstance();

        // 设置为指定的年份和月份
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, month - 1); // Calendar.MONTH 是0-based，1月为0，2月为1，以此类推

        // 获取该月的最大天数
        int maxDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        // 设置日历为该月的第一天
        cal.set(Calendar.DAY_OF_MONTH, 1);

        // 获取该月的第一天是星期几
        int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK);

        // 计算总共有多少周
        int weekCount = 0;

        if(maxDay<=28){
            weekCount=4;
        }else{
            weekCount=5;
        }

        return weekCount;
    }

    // 获取当前日期是今年的第几周
    public static int getCurrentWeekOfYear() {
        Calendar cal = Calendar.getInstance();
        return cal.get(Calendar.WEEK_OF_YEAR);  // 获取一年中的第几周
    }

    // 获取当前时间是第几个季度
    public static int getCurrentQuarter() {
        Calendar cal = Calendar.getInstance();
        int month = cal.get(Calendar.MONTH) + 1;  // Calendar.MONTH 是0-based，所以需要加 1
        return (month - 1) / 3 + 1;  // 根据月份计算季度
    }
}
