package com.benben.room.bean;

public class FlowWaterListBean {

    private String avatar;
    private String createTime;
    private String directId;
    private String inOut;//	收入/支出（1.收入，-1.支出）
    private String integralNum;
    private String nickname;
    private String userId;
    private String originalIntegralNum;

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public String getInOut() {
        return inOut;
    }

    public void setInOut(String inOut) {
        this.inOut = inOut;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
    }

    public String getNickname() {
        return nickname;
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

    public String getOriginalIntegralNum() {
        return originalIntegralNum;
    }

    public void setOriginalIntegralNum(String originalIntegralNum) {
        this.originalIntegralNum = originalIntegralNum;
    }
}
