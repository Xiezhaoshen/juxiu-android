package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class GameBannerBean {

    @SerializedName("id")
    private String id;
    @SerializedName("gameId")
    private String gameId;
    @SerializedName("icon")
    private String icon;
    @SerializedName("isTrigonal")
    private int isTrigonal;
    @SerializedName("name")
    private String name;
    @SerializedName("sort")
    private int sort;
    @SerializedName("createTime")
    private String createTime;
    @SerializedName("delFlag")
    private int delFlag;
    @SerializedName("status")
    private int status;
    @SerializedName("type")
    private int type;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public int getIsTrigonal() {
        return isTrigonal;
    }

    public void setIsTrigonal(int isTrigonal) {
        this.isTrigonal = isTrigonal;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
