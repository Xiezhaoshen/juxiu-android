package com.benben.frame.wallet.bean;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;


public class MyWalletDetailBean implements Serializable {


    /**
     * avatar
     */
    @SerializedName("avatar")
    private String avatar;
    /**
     * balance
     */
    @SerializedName("balance")
    private String balance;
    private String balanceStr = "0";
    /**
     * createTime
     */
    @SerializedName("createTime")
    private String createTime;
    /**
     * inviteBalance
     */
    @SerializedName("inviteBalance")
    private String inviteBalance;
    private String inviteBalanceStr="0";
    /**
     * inviteNickname
     */
    @SerializedName("inviteNickname")
    private String inviteNickname;
    /**
     * inviteUserCount
     */
    @SerializedName("inviteUserCount")
    private String inviteUserCount;
    /**
     * inviteUserId
     */
    @SerializedName("inviteUserId")
    private String inviteUserId;
    /**
     * inviteUserShowId
     */
    @SerializedName("inviteUserShowId")
    private String inviteUserShowId;
    /**
     * monthBalance
     */
    @SerializedName("monthBalance")
    private String monthBalance;
    /**
     * nickname
     */
    @SerializedName("nickname")
    private String nickname;
    /**
     * recommend
     */
    @SerializedName("recommend")
    private String recommend;
    /**
     * totalBalance
     */
    @SerializedName("totalBalance")
    private String totalBalance;
    private String totalBalanceStr="0";
    private String monthBalanceStr="0";
    /**
     * userId
     */
    @SerializedName("userId")
    private String userId;

    public String getInviteBalanceStr() {
        return inviteBalanceStr;
    }

    public void setInviteBalanceStr(String inviteBalanceStr) {
        this.inviteBalanceStr = inviteBalanceStr;
    }

    public String getMonthBalanceStr() {
        return monthBalanceStr;
    }

    public void setMonthBalanceStr(String monthBalanceStr) {
        this.monthBalanceStr = monthBalanceStr;
    }

    public String getTotalBalanceStr() {
        return totalBalanceStr;
    }

    public void setTotalBalanceStr(String totalBalanceStr) {
        this.totalBalanceStr = totalBalanceStr;
    }

    public String getBalanceStr() {
        return balanceStr;
    }

    public void setBalanceStr(String balanceStr) {
        this.balanceStr = balanceStr;
    }

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }

    public String getBalance() {
        return balance == null ? "" : balance;
    }

    public void setBalance(String balance) {
        this.balance = balance == null ? "" : balance;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getInviteBalance() {
        return inviteBalance == null ? "" : inviteBalance;
    }

    public void setInviteBalance(String inviteBalance) {
        this.inviteBalance = inviteBalance == null ? "" : inviteBalance;
    }

    public String getInviteNickname() {
        return inviteNickname == null ? "" : inviteNickname;
    }

    public void setInviteNickname(String inviteNickname) {
        this.inviteNickname = inviteNickname == null ? "" : inviteNickname;
    }

    public String getInviteUserCount() {
        return inviteUserCount == null ? "" : inviteUserCount;
    }

    public void setInviteUserCount(String inviteUserCount) {
        this.inviteUserCount = inviteUserCount == null ? "" : inviteUserCount;
    }

    public String getInviteUserId() {
        return inviteUserId == null ? "" : inviteUserId;
    }

    public void setInviteUserId(String inviteUserId) {
        this.inviteUserId = inviteUserId == null ? "" : inviteUserId;
    }

    public String getInviteUserShowId() {
        return inviteUserShowId == null ? "" : inviteUserShowId;
    }

    public void setInviteUserShowId(String inviteUserShowId) {
        this.inviteUserShowId = inviteUserShowId == null ? "" : inviteUserShowId;
    }

    public String getMonthBalance() {
        return monthBalance == null ? "" : monthBalance;
    }

    public void setMonthBalance(String monthBalance) {
        this.monthBalance = monthBalance == null ? "" : monthBalance;
    }

    public String getNickname() {
        return nickname == null ? "" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname == null ? "" : nickname;
    }

    public String getRecommend() {
        return recommend == null ? "" : recommend;
    }

    public void setRecommend(String recommend) {
        this.recommend = recommend == null ? "" : recommend;
    }

    public String getTotalBalance() {
        return totalBalance == null ? "" : totalBalance;
    }

    public void setTotalBalance(String totalBalance) {
        this.totalBalance = totalBalance == null ? "" : totalBalance;
    }

    public String getUserId() {
        return userId == null ? "" : userId;
    }

    public void setUserId(String userId) {
        this.userId = userId == null ? "" : userId;
    }
}
