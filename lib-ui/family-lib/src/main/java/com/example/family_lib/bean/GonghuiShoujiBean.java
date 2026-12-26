package com.example.family_lib.bean;

import com.google.gson.annotations.SerializedName;


public class GonghuiShoujiBean {


    /**
     * coinNum
     */
    @SerializedName("coinNum")
    private String coinNum;
    /**
     * createTime
     */
    @SerializedName("createTime")
    private String createTime;
    /**
     * diamondNum
     */
    @SerializedName("diamondNum")
    private String diamondNum;

    @SerializedName("avatar")
    private String avatar;
    /**
     * giftId
     */
    @SerializedName("giftId")
    private String giftId;
    /**
     * giftName
     */
    @SerializedName("giftName")
    private String giftName;
    /**
     * giftNum
     */
    @SerializedName("giftNum")
    private Integer giftNum;
    /**
     * userName
     */
    @SerializedName("userName")
    private String userName;


    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }

    public String getCoinNum() {
        return coinNum == null ? "" : coinNum;
    }

    public void setCoinNum(String coinNum) {
        this.coinNum = coinNum == null ? "" : coinNum;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getDiamondNum() {
        return diamondNum == null ? "" : diamondNum;
    }

    public void setDiamondNum(String diamondNum) {
        this.diamondNum = diamondNum == null ? "" : diamondNum;
    }

    public String getGiftId() {
        return giftId == null ? "" : giftId;
    }

    public void setGiftId(String giftId) {
        this.giftId = giftId == null ? "" : giftId;
    }

    public String getGiftName() {
        return giftName == null ? "" : giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName == null ? "" : giftName;
    }

    public Integer getGiftNum() {
        return giftNum;
    }

    public void setGiftNum(Integer giftNum) {
        this.giftNum = giftNum;
    }

    public String getUserName() {
        return userName == null ? "" : userName;
    }

    public void setUserName(String userName) {
        this.userName = userName == null ? "" : userName;
    }
}
