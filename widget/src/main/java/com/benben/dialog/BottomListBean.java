package com.benben.dialog;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/1/6
 * Time: 9:29
 * 项目名称：LoveStreet
 * 类名称：BottomListBean
 */
public class BottomListBean {
    private int textColor = -1;
    private String name;
    private int resourceID = -1;
    private boolean isShowRed;
    private String id;

    public BottomListBean(String name) {
        this.name = name;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public boolean isShowRed() {
        return isShowRed;
    }

    public void setShowRed(boolean showRed) {
        isShowRed = showRed;
    }

    public int getTextColor() {
        return textColor == 0 ? -1 : textColor;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }

    public String getName() {
        return name == null ? "" : name;
    }

    public void setName(String name) {
        this.name = name == null ? "" : name;
    }

    public int getResourceID() {
        return resourceID;
    }

    public void setResourceID(int resourceID) {
        this.resourceID = resourceID;
    }
}
