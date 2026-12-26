package com.benben.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/7/15
 * Time: 18:08
 * 项目名称：基础框架
 * 类名称：WheelBean
 */
public class WheelBean extends WheelBaseBean{
    String name;
    String id;
    public WheelBean(String name) {
        this.name = name;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public WheelBean(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name == null ? "" : name;
    }

    public void setName(String name) {
        this.name = name == null ? "" : name;
    }

    @Override
    public String wheelContent() {
        return getName();
    }
}
