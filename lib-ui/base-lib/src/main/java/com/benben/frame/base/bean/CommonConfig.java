package com.benben.frame.base.bean;

import androidx.databinding.BaseObservable;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/4/3
 * Time: 15:25
 * 项目名称：基础框架
 * 类名称：CommonConfig
 */
public class CommonConfig extends BaseObservable {
    public static int PAGE_SIZE = 12;
    public String name;

    public String getName() {
        return name == null ? "" : name;
    }

    public void setName(String name) {
        this.name = name == null ? "" : name;

    }
}
