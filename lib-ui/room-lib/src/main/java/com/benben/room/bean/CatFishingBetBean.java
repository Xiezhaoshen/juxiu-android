package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class CatFishingBetBean {

    @SerializedName("id")
    private String id;
    @SerializedName("userId")
    private String userId;
    @SerializedName("type")
    private int type;
    @SerializedName("pointNum")
    private String pointNum;
    @SerializedName("isExtract")
    private String isExtract;
    @SerializedName("createTime")
    private String createTime;
    @SerializedName("betTime")
    private String betTime;
    @SerializedName("extractTime")
    private String extractTime;
    @SerializedName("updateTime")
    private String updateTime;
    @SerializedName("delFlag")
    private int delFlag;
    private long minuteNum;

    public long getMinuteNum() {
        return minuteNum;
    }

    public void setMinuteNum(long minuteNum) {
        this.minuteNum = minuteNum;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getPointNum() {
        return pointNum;
    }

    public void setPointNum(String pointNum) {
        this.pointNum = pointNum;
    }

    public String getIsExtract() {
        return isExtract;
    }

    public void setIsExtract(String isExtract) {
        this.isExtract = isExtract;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getBetTime() {
        return betTime;
    }

    public void setBetTime(String betTime) {
        this.betTime = betTime;
    }

    public String getExtractTime() {
        return extractTime;
    }

    public void setExtractTime(String extractTime) {
        this.extractTime = extractTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }
}
