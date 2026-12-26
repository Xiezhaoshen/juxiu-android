package com.benben.frame.base.app;

import android.app.Application;

import androidx.multidex.MultiDexApplication;

/**
 * @Author : Ben
 * @Time : On 2021/7/22 16:43
 * @Description : BaseApp
 */
public abstract class BaseApp extends MultiDexApplication {
    /**
     * 初始化
     * @param application
     */
    public abstract void initModuleApp(Application application);

    /**
     * 初始化sdk
     * @param application
     */
    public  void initSdk(Application application){}
}