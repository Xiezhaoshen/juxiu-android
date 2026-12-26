package com.benben.dialog;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/10/6
 * Time: 15:37
 * 项目名称：loverv
 * 类名称：ShareBean
 */
public class ShareBean {
    private String shareName;
    private int res;

    public ShareBean(String shareName, int res) {
        this.shareName = shareName;
        this.res = res;
    }

    public String getShareName() {
        return shareName == null ? "" : shareName;
    }

    public void setShareName(String shareName) {
        this.shareName = shareName == null ? "" : shareName;
    }

    public int getRes() {
        return res;
    }

    public void setRes(int res) {
        this.res = res;
    }
}
