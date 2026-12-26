package com.benben.frame.base.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.benben.frame.base.app.BaseApplication;

public class CacheUtil {

    private static final String PRENAME = "QiShiBao_DaShi";
    private Context mContext;

    private SharedPreferences userInfoPref;
    private SharedPreferences.Editor editor;

    public CacheUtil() {
        this.mContext = BaseApplication.mContext;
        userInfoPref = mContext.getSharedPreferences(PRENAME, Context.MODE_PRIVATE);
        editor = userInfoPref.edit();
    }

    /**
     * 获取用户是否是第一次打开页面
     * @return
     */
    public int getUserStatus() {
        int guidelines = userInfoPref.getInt("UserStatus", -1);
        if (guidelines == -1) {
            return -1;
        }
        return guidelines;
    }

    /**
     * 用户第一次打开应用状态保存
     * @param guidelines
     */
    public void saveUserStatus(int guidelines) {
        editor.putInt("UserStatus", guidelines);
        editor.commit();
    }

}
