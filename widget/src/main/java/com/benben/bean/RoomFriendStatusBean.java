package com.benben.bean;

import com.google.gson.annotations.SerializedName;

public class RoomFriendStatusBean {
    @SerializedName("applyStatus")
    private int applyStatus;
    @SerializedName("relationName")
    private String relationName;
    private String relationId;
    @SerializedName("toUserId")
    private String toUserId;
    @SerializedName("userId")
    private String userId;

    public String getRelationId() {
        return relationId;
    }

    public void setRelationId(String relationId) {
        this.relationId = relationId;
    }

    public int getApplyStatus() {
        return applyStatus;
    }

    public void setApplyStatus(int applyStatus) {
        this.applyStatus = applyStatus;
    }

    public String getRelationName() {
        return relationName;
    }

    public void setRelationName(String relationName) {
        this.relationName = relationName;
    }

    public String getToUserId() {
        return toUserId;
    }

    public void setToUserId(String toUserId) {
        this.toUserId = toUserId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
