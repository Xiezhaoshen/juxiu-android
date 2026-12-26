package com.benben.room.bean;

public class SettingItemBean {
    private String title;
    private int icon;
    private int id;
    private boolean isSelected;
    private int value;
    private boolean isShowTips;

    public SettingItemBean() {
    }

    public SettingItemBean(String title, int icon, int id, boolean isSelected) {
        this.title = title;
        this.icon = icon;
        this.id = id;
        this.isSelected = isSelected;
    }

    public SettingItemBean(String title, int icon, int id, boolean isSelected, boolean isShowTips) {
        this.title = title;
        this.icon = icon;
        this.id = id;
        this.isSelected = isSelected;
        this.isShowTips = isShowTips;
    }

    public SettingItemBean(String title, int icon, int id, boolean isSelected, int value) {
        this.title = title;
        this.icon = icon;
        this.id = id;
        this.isSelected = isSelected;
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getIcon() {
        return icon;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    public boolean isShowTips() {
        return isShowTips;
    }

    public void setShowTips(boolean showTips) {
        isShowTips = showTips;
    }
}
