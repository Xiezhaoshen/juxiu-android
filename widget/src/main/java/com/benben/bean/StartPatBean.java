package com.benben.bean;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class StartPatBean {

    @SerializedName("patDetail")
    private PatDetailDTO patDetail;
    @SerializedName("wheatList")
    private List<RoomSeatBean> wheatList;
    @SerializedName("message_type")
    private String messageType;

    public PatDetailDTO getPatDetail() {
        return patDetail;
    }

    public void setPatDetail(PatDetailDTO patDetail) {
        this.patDetail = patDetail;
    }

    public List<RoomSeatBean> getWheatList() {
        return wheatList;
    }

    public void setWheatList(List<RoomSeatBean> wheatList) {
        this.wheatList = wheatList;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public static class PatDetailDTO {

        @SerializedName("applyStatus")
        private int applyStatus;
        @SerializedName("auctionDuration")
        private int auctionDuration;
        @SerializedName("createTime")
        private String createTime;
        @SerializedName("dayNum")
        private String dayNum;
        @SerializedName("delFlag")
        private int delFlag;
        @SerializedName("directId")
        private String directId;
        @SerializedName("giftId")
        private String giftId;
        @SerializedName("giftImage")
        private String giftImage;
        @SerializedName("giftName")
        private String giftName;
        @SerializedName("giftNum")
        private String giftNum;
        @SerializedName("id")
        private String id;
        @SerializedName("integralNum")
        private String integralNum;
        @SerializedName("relationId")
        private String relationId;
        @SerializedName("relationName")
        private String relationName;
        @SerializedName("remainSecondsNum")
        private String remainSecondsNum = "0";
        @SerializedName("startTime")
        private String startTime;
        @SerializedName("type")
        private int type;
        @SerializedName("userId")
        private String userId;
        @SerializedName("userName")
        private String userName;
        @SerializedName("winUserId")
        private String winUserId;
        private long remainingTime;
        private List<PatUserBean> patUserBeans;

        public List<PatUserBean> getPatUserBeans() {
            return patUserBeans;
        }

        public void setPatUserBeans(List<PatUserBean> patUserBeans) {
            this.patUserBeans = patUserBeans;
        }
        public int getApplyStatus() {
            return applyStatus;
        }

        public void setApplyStatus(int applyStatus) {
            this.applyStatus = applyStatus;
        }

        public int getAuctionDuration() {
            return auctionDuration;
        }

        public void setAuctionDuration(int auctionDuration) {
            this.auctionDuration = auctionDuration;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getDayNum() {
            return dayNum;
        }

        public void setDayNum(String dayNum) {
            this.dayNum = dayNum;
        }

        public int getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }

        public String getDirectId() {
            return directId;
        }

        public void setDirectId(String directId) {
            this.directId = directId;
        }

        public String getGiftId() {
            return giftId;
        }

        public void setGiftId(String giftId) {
            this.giftId = giftId;
        }

        public String getGiftImage() {
            return giftImage;
        }

        public void setGiftImage(String giftImage) {
            this.giftImage = giftImage;
        }

        public String getGiftName() {
            return giftName;
        }

        public void setGiftName(String giftName) {
            this.giftName = giftName;
        }

        public String getGiftNum() {
            return giftNum;
        }

        public void setGiftNum(String giftNum) {
            this.giftNum = giftNum;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getIntegralNum() {
            return integralNum;
        }

        public void setIntegralNum(String integralNum) {
            this.integralNum = integralNum;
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

        public String getRemainSecondsNum() {
            return remainSecondsNum;
        }

        public void setRemainSecondsNum(String remainSecondsNum) {
            this.remainSecondsNum = remainSecondsNum;
        }

        public Object getStartTime() {
            return startTime;
        }

        public void setStartTime(String startTime) {
            this.startTime = startTime;
        }

        public int getType() {
            return type;
        }

        public void setType(int type) {
            this.type = type;
        }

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

        public String getWinUserId() {
            return winUserId;
        }

        public void setWinUserId(String winUserId) {
            this.winUserId = winUserId;
        }

        public void setRemainingTime(long remainingTime) {
            this.remainingTime = remainingTime;
        }

        public long getRemainingTime() {
            return remainingTime;
        }
        public String formatSecondsToHHMMSS(long totalSeconds) {
            long minutes = totalSeconds / 60;
            long seconds = totalSeconds % 60;
            return String.format("%02d%02d",  minutes, seconds);
        }
    }
}
