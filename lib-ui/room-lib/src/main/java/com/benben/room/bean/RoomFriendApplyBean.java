package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class RoomFriendApplyBean {

    @SerializedName("relationBackground")
    private String relationBackground;
    @SerializedName("relationName")
    private String relationName;
    @SerializedName("userAvatar")
    private String userAvatar;
    @SerializedName("relationId")
    private String relationId;
    @SerializedName("message_type")
    private String messageType;
    @SerializedName("userName")
    private String userName;
    @SerializedName("userId")
    private String userId;
    @SerializedName("toUserId")
    private String toUserId;
    private String goodsName;
    private String goodsImage;
    private String goodsNum;
    private String bestFriendId;

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getGoodsImage() {
        return goodsImage;
    }

    public void setGoodsImage(String goodsImage) {
        this.goodsImage = goodsImage;
    }

    public String getGoodsNum() {
        return goodsNum;
    }

    public void setGoodsNum(String goodsNum) {
        this.goodsNum = goodsNum;
    }

    public String getBestFriendId() {
        return bestFriendId;
    }

    public void setBestFriendId(String bestFriendId) {
        this.bestFriendId = bestFriendId;
    }

    public String getRelationBackground() {
        return relationBackground;
    }

    public void setRelationBackground(String relationBackground) {
        this.relationBackground = relationBackground;
    }

    public String getRelationName() {
        return relationName;
    }

    public void setRelationName(String relationName) {
        this.relationName = relationName;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getRelationId() {
        return relationId;
    }

    public void setRelationId(String relationId) {
        this.relationId = relationId;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getToUserId() {
        return toUserId;
    }

    public void setToUserId(String toUserId) {
        this.toUserId = toUserId;
    }
}
