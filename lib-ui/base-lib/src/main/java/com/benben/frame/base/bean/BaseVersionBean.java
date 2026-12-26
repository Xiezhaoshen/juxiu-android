package com.benben.frame.base.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/5/3
 * Time: 09:37
 * 项目名称：base-demo
 * 类名称：BaseVersionBean
 */
public abstract class BaseVersionBean {
    public abstract String versionContent();
    public abstract boolean  isUpdateVersion();
    public abstract boolean  isCompulsionVersion();
    public abstract String  versionURL();
}
