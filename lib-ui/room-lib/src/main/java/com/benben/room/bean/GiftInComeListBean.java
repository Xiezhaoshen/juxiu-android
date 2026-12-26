package com.benben.room.bean;

public class GiftInComeListBean {

    private String avatar;
    private String giveTime;
    private String integralNum;
    private String nickname;
    private String userId;
    private String isBoundMysterious = "0";

    public String getIsBoundMysterious() {
        return isBoundMysterious;
    }

    public void setIsBoundMysterious(String isBoundMysterious) {
        this.isBoundMysterious = isBoundMysterious;
    }
    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getGiveTime() {
        return giveTime;
    }

    public void setGiveTime(String giveTime) {
        this.giveTime = giveTime;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
    }

    public String getNickname() {
        return "1".equals(isBoundMysterious)?"神秘人":nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
