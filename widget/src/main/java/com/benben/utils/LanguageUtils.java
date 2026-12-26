package com.benben.utils;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;

import com.benben.bean.WheelBaseBean;
import com.benben.bean.WheelBean;
import com.benben.dialog.WheelViewDialog;
import com.benben.widget.R;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.SPUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/7/15
 * Time: 18:34
 * 项目名称：基础框架
 * 类名称：LanguageUtils
 */
public class LanguageUtils {
    /**
     * 语言选择
     */
    public static void showLanguage(Context context, OnLanguageSelectorListener onLanguageSelectorListener) {
        List<WheelBaseBean> list = new ArrayList<>();
        list.add(new WheelBean(context.getResources().getString(R.string.language_china), "zh"));
        list.add(new WheelBean(context.getResources().getString(R.string.language_english), "en"));
        AppDialogUtils.showWheelViewMainDialog(context.getResources().getString(R.string.change_language), list, new WheelViewDialog.SelectorListener() {
            @Override
            public void selector(WheelBaseBean s, int position) {
                WheelBean bean = (WheelBean) s;
                SPUtils.getInstance().put("mylanguage", bean.getId());
                // 不再使用 updateConfiguration（会重置 density，破坏 AutoSize 适配）
                // 只保存语言偏好，recreate 后 BaseBindingActivity.attachBaseContext 会自动应用
                if (onLanguageSelectorListener != null) onLanguageSelectorListener.selector(s.wheelContent());
                for (int i = 0; i < ActivityUtils.getActivityList().size(); i++) {
                    ActivityUtils.getActivityList().get(i).recreate();
                }
            }
        });
    }

    /**
     * 根据保存的语言偏好，创建带指定 Locale 的 ContextWrapper。
     * 此方法不会触发 density 重算，不会破坏 AndroidAutoSize 适配。
     * 在 BaseBindingActivity.attachBaseContext() 中调用。
     */
    public static ContextWrapper wrapContext(Context base) {
        Locale locale = getSavedLocale();
        Configuration config = new Configuration(base.getResources().getConfiguration());
        config.setLocale(locale);
        ContextWrapper wrapper = new ContextWrapper(base.createConfigurationContext(config));
        return wrapper;
    }

    /**
     * 从 SP 读取用户选择的语言，返回对应的 Locale。
     */
    private static Locale getSavedLocale() {
        String myLanguage = SPUtils.getInstance().getString("mylanguage");
        Locale locale = Locale.getDefault();
        switch (myLanguage) {
            case "zh":
                locale = Locale.CHINA;
                break;
            case "en":
                locale = Locale.ENGLISH;
                break;
            case "TW":
            case "HK":
                locale = Locale.TAIWAN;
                break;
        }
        return locale;
    }

    /**
     * @deprecated 不要使用此方法！它会通过 updateConfiguration 重置 density，
     * 导致 AndroidAutoSize 屏幕适配完全失效。
     * 请改用 {@link #wrapContext(Context)} 配合 BaseBindingActivity.attachBaseContext()。
     */
    @Deprecated
    public static Resources getLocal(Resources res) {
        // 保留空实现避免编译报错，但不再执行 density 破坏逻辑
        return res;
    }

    public interface OnLanguageSelectorListener {
        void selector(String s);
    }
}
