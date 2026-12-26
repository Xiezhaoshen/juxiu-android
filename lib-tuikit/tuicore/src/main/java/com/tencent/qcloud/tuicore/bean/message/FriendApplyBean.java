package com.tencent.qcloud.tuicore.bean.message;

import com.google.gson.annotations.SerializedName;

public class FriendApplyBean {

    @SerializedName("msgType")
    private String msgType;
    @SerializedName("businessID")
    private String businessID;
    @SerializedName("userId")
    private String userId;
    @SerializedName("content")
    private String content;

    public String getMsgType() {
        return msgType;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType;
    }

    public String getBusinessID() {
        return businessID;
    }

    public void setBusinessID(String businessID) {
        this.businessID = businessID;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
    public static class FriendContentBean{

        @SerializedName("relationBackground")
        private String relationBackground;
        @SerializedName("toUserAvatar")
        private String toUserAvatar;
        @SerializedName("relationName")
        private String relationName;
        @SerializedName("userAvatar")
        private String userAvatar;
        @SerializedName("toUserName")
        private String toUserName;
        @SerializedName("relationId")
        private String relationId;
        @SerializedName("userName")
        private String userName;
        @SerializedName("userId")
        private String userId;
        @SerializedName("toUserId")
        private String toUserId;
        private int isShowMessage;

        public int getIsShowMessage() {
            return isShowMessage;
        }

        public void setIsShowMessage(int isShowMessage) {
            this.isShowMessage = isShowMessage;
        }

        public String getRelationBackground() {
            return relationBackground;
        }

        public void setRelationBackground(String relationBackground) {
            this.relationBackground = relationBackground;
        }

        public String getToUserAvatar() {
            return toUserAvatar;
        }

        public void setToUserAvatar(String toUserAvatar) {
            this.toUserAvatar = toUserAvatar;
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

        public String getToUserName() {
            return toUserName;
        }

        public void setToUserName(String toUserName) {
            this.toUserName = toUserName;
        }

        public String getRelationId() {
            return relationId;
        }

        public void setRelationId(String relationId) {
            this.relationId = relationId;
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
}
