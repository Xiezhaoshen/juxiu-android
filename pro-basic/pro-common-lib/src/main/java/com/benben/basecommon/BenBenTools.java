package com.benben.basecommon;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.basecommon.common.DateUtils;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.ClipboardUtils;
import com.blankj.utilcode.util.RegexUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.BuildConfig;

import java.math.BigDecimal;
import java.util.regex.Pattern;

/**
 * 包名: com.benben.base.widget
 * 时间: 2023-12-11 17:24
 * 描述：基础工具类
 * 使用之前必须在Application中初始化这个工具类
 */
public class BenBenTools {


    /**
     * 上下文，需要使用全局上下文的时候可以直接使用这个
     */
    @SuppressLint("StaticFieldLeak")
    private static Context context;

    /**
     * 是否开启DeBug
     */
    public static Boolean isDebug = BuildConfig.DEBUG;

    /**
     * 私有化示例对象  不允许未初始化时使用此对象
     */
    private BenBenTools() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /**
     * 初始化对象 Application
     */
    public static void init(Context context, Boolean isDebug) {
        BenBenTools.context = context.getApplicationContext();
        BenBenTools.isDebug = isDebug;
    }

    /**
     * 获取上下文
     */
    public static Context getContext() {
        if (context != null) {
            return context;
        }
        throw new NullPointerException("请在Application中初始化操作");
    }


    /**
     * 获取字符串
     * 如果是多语言这种方式获取String资源会有问题
     * 需要再BaseActivity重新初始化上下文
     */
    public static String getString(int id) {
        return getContext().getResources().getString(id);
    }

    public static String getString(AppCompatActivity activity, int id) {
        return activity.getResources().getString(id);
    }

    public static String getString(Fragment fragment, int id) {
        return fragment.getResources().getString(id);
    }

    /**
     * 获取图片资源
     */
    @SuppressLint("UseCompatLoadingForDrawables")
    public static Drawable getDrawable(int id) {
        return getContext().getResources().getDrawable(id);
    }

    /**
     * 获取颜色
     */
    public static int getColor(int id) {
        return ContextCompat.getColor(context, id);
    }

    /**
     * 显示Toash
     */
    public static void showToast(String toast) {
        ToastUtils.showLong(toast);
    }

    /**
     * 获取屏幕尺寸
     */
    public static int getScreenWidth(Context context) {
        DisplayMetrics dm = context.getResources().getDisplayMetrics();
        return dm.widthPixels;
    }


    public static int getScreenHeight(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics outMetrics = new DisplayMetrics();// 创建了一张白纸
        windowManager.getDefaultDisplay().getMetrics(outMetrics);// 给白纸设置宽高
        return outMetrics.heightPixels;
    }


    /**
     * 比较SDK
     */
    public static boolean compareSDK(int SDKVersion) {
        return Build.VERSION.SDK_INT >= SDKVersion;
    }

    /**
     * 获取手机型号
     */
    public static String getSystemModel() {
        return Build.MODEL;
    }

    /**
     * 获取当前时间戳
     */
    public static long getCurTimeLong() {
        return System.currentTimeMillis();
    }

    /**
     * 判断系统是否安装某app
     *
     * @param packageName 包名
     * @return true 安装 false 未安装
     */
    public static boolean appIsInstalled(String packageName) {
        return AppUtils.isAppInstalled(packageName);
    }


    /**
     * 复制
     */
    public static void copyText(String copyText) {
        ClipboardUtils.copyText(copyText);
    }


    /**
     * 获取当前版本名称
     */
    public static String getPackageVersionName() {
        return AppUtils.getAppVersionName();
    }

    /**
     * 获取当前版本号
     */
    public static int getPackageVersionCode() {
        return AppUtils.getAppVersionCode();
    }


    public static boolean isStringEmpty(String sandboxPath) {
        if ("null".equals(sandboxPath)) return true;
        if (TextUtils.isEmpty(sandboxPath)) return true;
        if (sandboxPath == null) return true;

        return false;
    }

    /**
     * 获取状态栏的高度
     *
     * @param context
     * @return
     */
    public int getStatusBarHeight(Context context) {
        // 获得状态栏高度
        int resourceId = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return context.getResources().getDimensionPixelSize(resourceId);
    }
/******************数字相关**************************************************************************/
    /**
     * 去掉小数
     *
     * @param money 金额
     * @return
     */
    public static String num(String money) {
        return BigDecimalUtils.toDecimal(money);
    }

    /**
     * 数字转万 保留两位小数 2.34w
     *
     * @param num
     * @return
     */
    public static String num2W(int num) {
        if (num <= 10000) {
            return num + "";
        }

        return BigDecimalUtils.divide(num + "", "10000") + "w";
    }

    /**
     * 数字转K 保留两位小数 2.34k
     *
     * @param num
     * @return
     */
    public static String num2K(int num) {
        if (num <= 1000) {
            return num + "";
        }

        return BigDecimalUtils.divide(num + "", "1000") + "K";
    }


    /**
     * 保留两位小数，并且小数变小
     *
     * @param textSize 小数位字体大小
     * @param money    金额
     * @return
     */
    public static SpannableString num2Smart(String money, int textSize) {
        return BigDecimalUtils.to2DecimalSmart(money, textSize);
    }

    /**
     * 保留两位小数
     *
     * @param money 金额
     * @return
     */
    public static String num2(String money) {
        return BigDecimalUtils.to2Decimal(money);
    }

    /**
     * 保留两位小数
     *
     * @param money 金额
     * @return
     */
    public static BigDecimal num2Decimal(String money) {
        return BigDecimalUtils.getBigDecimal(money);
    }

    /**
     * 比较大小
     *
     * @param
     * @return 0 相等  1大于  负数小于
     */
    public static int compare(String num1, String num2) {
        return BigDecimalUtils.compare(num1, num2);
    }

    /**
     * dp 与 px之间的转换
     */
    public static int dip2px(float dip) {
        //获取屏幕的密度
        return SizeUtils.dp2px(dip);
    }

    /**
     * px转DP
     */
    public static float px2dip(float px) {
        return SizeUtils.px2dp(px);
    }

    /******************正则判断相关**************************************************************************/
    public static boolean isCheckPassword(String pass) {
        boolean b = hasUpLetter(pass) || hasLowLetter(pass);
        return b && hasNum(pass);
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

    /**
     * 邮箱检测
     *
     * @param email
     * @return
     */
    public static boolean isEmail(String email) {
        return RegexUtils.isEmail(email);
    }
    public static String encryptionEmail(String email) {
        if (isStringEmpty(email)) {
            return "";
        }
        int indexOf = email.indexOf("@");
        String str = "";
        if(indexOf>3){
            str = email.replace(email.substring(2,indexOf),"****");
        }else str = email.replace(email.substring(0,indexOf),"****");

        return str;
    }

/******************电话号码相关**************************************************************************/
    /**
     * 加密电话
     *
     * @param phone
     * @return
     */
    public static String encryptionPhone(String phone) {
        if (isStringEmpty(phone)) {
            return "";
        }
        String str = "";
        if (phone.length() > 7) {
            String fore = phone.substring(0, 3);
            String bac = phone.substring(phone.length() - 4, phone.length());
            str = fore + "****" + bac;
        } else {
            if (phone.length() > 5) {
                String fore = phone.substring(0, 2);
                String bac = phone.substring(phone.length() - 3, phone.length());
                str = fore + "****" + bac;
            } else {
                str = phone;
            }
        }
        return str;
    }

    /**
     * 调用拨号界面
     *
     * @param phone 电话号码
     */
    public static void callPhone(Context context, String phone) {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone));
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }

    /**
     * 电话号码检测
     *
     * @param phone
     * @return
     */
    public static boolean phoneCheck(String phone) {
        return RegexUtils.isMobileExact(phone);
    }


/******************时间日期转换**************************************************************************/
    /**
     * 时间格式转换
     *
     * @param time    yyyy-MM-dd HH:mm:s
     * @param pattern 要转换的时间格式
     * @return
     */
    public static String timeFormat(String time, String pattern) {

        return DateUtils.dateFormat(time, pattern);
    }

    /**
     * 时间格式转换
     *
     * @param time yyyy-MM-dd HH:mm:s
     * @return x秒前 /x小时前 /x天前 /昨天 /前天 /  01-29 / 2024-01-29
     */
    public static String dateFormatDynamics(String time) {

        return DateUtils.dateFormatDynamics(time);
    }

/********************************************************************************************/
    /**
     * 获取缓存大小
     */

    /////////////////////////上方方法可以直接调用////////////////////////////////////////////////


    /////////////////////////下方方法需要调用类////////////////////////////////////////////////


}

















