package com.phyl.app.frame.ui.mine.bean;

public class SettingItemBean {
    private String title;
    private int resId;
    private int type;

    public SettingItemBean(int type, String title, int resId) {
        this.type = type;
        this.title = title;
        this.resId = resId;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getResId() {
        return resId;
    }

    public void setResId(int resId) {
        this.resId = resId;
    }
}
