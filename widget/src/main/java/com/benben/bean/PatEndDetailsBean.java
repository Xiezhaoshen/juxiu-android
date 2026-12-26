package com.benben.bean;

import com.google.gson.annotations.SerializedName;

public class PatEndDetailsBean {

    @SerializedName("userId")
    private String userId;
    @SerializedName("userName")
    private String userName;
    @SerializedName("userAvatar")
    private String userAvatar;
    @SerializedName("userSex")
    private String userSex;
    @SerializedName("integralNum")
    private String integralNum;
    @SerializedName("status")
    private int status;
    @SerializedName("patUserId")
    private String patUserId;
    @SerializedName("patUserName")
    private String patUserName;
    @SerializedName("patUserAvatar")
    private String patUserAvatar;
    @SerializedName("dayNum")
    private String dayNum;
    @SerializedName("relationId")
    private String relationId;
    @SerializedName("relationName")
    private String relationName;
    @SerializedName("message_type")
    private String messageType;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getUserSex() {
        return userSex;
    }

    public void setUserSex(String userSex) {
        this.userSex = userSex;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getPatUserId() {
        return patUserId;
    }

    public void setPatUserId(String patUserId) {
        this.patUserId = patUserId;
    }

    public String getPatUserName() {
        return patUserName;
    }

    public void setPatUserName(String patUserName) {
        this.patUserName = patUserName;
    }

    public String getPatUserAvatar() {
        return patUserAvatar;
    }

    public void setPatUserAvatar(String patUserAvatar) {
        this.patUserAvatar = patUserAvatar;
    }

    public String getDayNum() {
        return dayNum;
    }

    public void setDayNum(String dayNum) {
        this.dayNum = dayNum;
    }

    public String getRelationId() {
        return relationId;
    }

    public void setRelationId(String relationId) {
        this.relationId = relationId;
    }

    public String getRelationName() {
        return relationName;
    }

    public void setRelationName(String relationName) {
        this.relationName = relationName;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }
}
