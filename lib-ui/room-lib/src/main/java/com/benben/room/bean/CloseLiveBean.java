package com.benben.room.bean;

public class CloseLiveBean {
    /**
     * "addFansNum":0,
     * "closeTime":"43时04分42秒",
     * "giftNum":130,
     * "giftPrice":129,
     * "likeNum":0,
     * "totalNumber":79
     */
    public String addFansNum;
    public String closeTime;
    public String giftNum;
    public String giftPrice;
    public String likeNum;
    public String totalNumber;

    public String avatar;
    public String nickName;
    private String todayIncome = "0元";
    private String todayLiveTime = "0小时";
    private String todayTotalFlow = "0";

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getAddFansNum() {
        return addFansNum;
    }

    public void setAddFansNum(String addFansNum) {
        this.addFansNum = addFansNum;
    }

    public String getCloseTime() {
        return closeTime;
    }

    public void setCloseTime(String closeTime) {
        this.closeTime = closeTime;
    }

    public String getGiftNum() {
        return giftNum;
    }

    public void setGiftNum(String giftNum) {
        this.giftNum = giftNum;
    }

    public String getGiftPrice() {
        return giftPrice;
    }

    public void setGiftPrice(String giftPrice) {
        this.giftPrice = giftPrice;
    }

    public String getLikeNum() {
        return likeNum;
    }

    public void setLikeNum(String likeNum) {
        this.likeNum = likeNum;
    }

    public String getTotalNumber() {
        return totalNumber;
    }

    public void setTotalNumber(String totalNumber) {
        this.totalNumber = totalNumber;
    }

    public String getTodayIncome() {
        return todayIncome;
    }

    public void setTodayIncome(String todayIncome) {
        this.todayIncome = todayIncome;
    }

    public String getTodayLiveTime() {
        return todayLiveTime;
    }

    public void setTodayLiveTime(String todayLiveTime) {
        this.todayLiveTime = todayLiveTime;
    }

    public String getTodayTotalFlow() {
        return todayTotalFlow;
    }

    public void setTodayTotalFlow(String todayTotalFlow) {
        this.todayTotalFlow = todayTotalFlow;
    }
}
