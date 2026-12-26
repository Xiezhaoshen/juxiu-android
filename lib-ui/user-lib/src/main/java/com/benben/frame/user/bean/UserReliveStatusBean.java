package com.benben.frame.user.bean;

import com.google.gson.annotations.SerializedName;

public class UserReliveStatusBean {

    @SerializedName("status")
    private int status;
    @SerializedName("surplusDuration")
    private String surplusDuration;
    @SerializedName("createTime")
    private String createTime;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getSurplusDuration() {
        return surplusDuration;
    }

    public void setSurplusDuration(String surplusDuration) {
        this.surplusDuration = surplusDuration;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
