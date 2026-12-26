package com.benben.utils;

import android.text.SpannableString;

import com.benben.basecommon.common.BigDecimalUtils;
import com.blankj.utilcode.util.RegexUtils;

import java.math.BigDecimal;
import java.util.regex.Pattern;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/2
 * Time: 18:02
 * 项目名称：木火通明
 * 类名称：工具箱
 */
public class ToolCabinetUtils {

    /**
     * 数字转万 保留两位小数 2.34w
     * @param num
     * @return
     */
    public static String num2W(int num){
        if(num<=10000){
            return num+"";
        }

        return BigDecimalUtils.divide(num+"","10000")+"w";
    }
    /**
     * 数字转K 保留两位小数 2.34w
     * @param num
     * @return
     */
    public static String num2K(int num){
        if(num<=1000){
            return num+"";
        }

        return BigDecimalUtils.divide(num+"","1000")+"K";
    }

    /**
     * 电话号码检测
     * @param phone
     * @return
     */
    public static  boolean phoneCheck(String phone){
        return RegexUtils.isMobileExact(phone);
    }

    /**
     * 保留两位小数，并且小数变小
     * @param textSize 小数位字体大小
     * @param money 金额
     * @return
     */
    public static SpannableString num2Smart(String money, int textSize) {
        return BigDecimalUtils.to2DecimalSmart(money,textSize);
    }

    /**
     * 保留两位小数
     * @param money 金额
     * @return
     */
    public static String num2(String money) {
        return BigDecimalUtils.to2Decimal(money);
    }

    /**
     * 保留两位小数
     * @param money 金额
     * @return
     */
    public static BigDecimal bigDecimal(String money) {
        return BigDecimalUtils.getBigDecimal(money);
    }

    /**
     *比较大小
     * @param
     * @return  0 相等  1大于  负数小于
     */
    public static int compare(String num1,String num2) {
        return BigDecimalUtils.compare(num1,num2);
    }

    public static boolean isCheckPassword(String pass){
        boolean b = hasUpLetter(pass)||hasLowLetter(pass);
        return b&&hasNum(pass);
    }
    //是否包含数字，
    private static boolean hasNum(String content) {
        String pattern = ".*[0-9]+.*$";
        return Pattern.matches(pattern, content);
    }

    //是否包含大写字母
    private static boolean hasUpLetter(String content) {
        String pattern = ".*[A-Z]+.*";
        return Pattern.matches(pattern, content);
    }

    //是否包含小写字母
    private static boolean hasLowLetter(String content) {
        String pattern = ".*[a-z]+.*";
        return Pattern.matches(pattern, content);
    }

    //int单数补0
    public static String dataLong(long c) {
        if (c >= 10) return String.valueOf(c);
        else return "0" + c;
    }

}
