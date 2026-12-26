package com.benben.dome.settings.app;

import android.app.Application;
import android.content.Context;

import com.benben.frame.base.app.BaseApp;


/**
 * @Author : Ben
 * @Time : On 2021/7/22 16:43
 * @Description : SettingsApplication
 */
public class SettingsApplication extends BaseApp {
    public static Context mContext;
    public static Application instance;

    @Override
    public void onCreate() {
        super.onCreate();
        initModuleApp(this);
    }


    @Override
    public void initModuleApp(Application application) {
        instance = application;
        mContext = application.getApplicationContext();
    }

    @Override
    public void initSdk(Application application) {

    }
}
