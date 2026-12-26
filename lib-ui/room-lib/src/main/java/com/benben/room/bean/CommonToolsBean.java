package com.benben.room.bean;

public class CommonToolsBean {
    private String title;
    private int icon;
    private int isOpen = 0;
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getIsOpen() {
        return isOpen;
    }

    public void setIsOpen(int isOpen) {
        this.isOpen = isOpen;
    }

    public CommonToolsBean(String title, int icon,String id) {
        this.title = title;
        this.icon = icon;
        this.id = id;
    }

    public CommonToolsBean(String title, int icon) {
        this.title = title;
        this.icon = icon;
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
}
