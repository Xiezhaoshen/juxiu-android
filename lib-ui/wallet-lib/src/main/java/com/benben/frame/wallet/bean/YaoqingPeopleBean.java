package com.benben.frame.wallet.bean;

import com.google.gson.annotations.SerializedName;

 
public class YaoqingPeopleBean {

    /**
     * avatar
     */
    @SerializedName("avatar")
    private String avatar;
    /**
     * totalBalance
     */
    @SerializedName("totalBalance")
    private String totalBalance;
    /**
     * userId
     */
    @SerializedName("userId")
    private String userId;
    /**
     * userName
     */
    @SerializedName("userName")
    private String userName;
    /**
     * showId
     */
    @SerializedName("showId")
    private String showId;
    /**
     * createTime
     */
    @SerializedName("createTime")
    private String createTime;

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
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

    public String getUserName() {
        return userName == null ? "" : userName;
    }

    public void setUserName(String userName) {
        this.userName = userName == null ? "" : userName;
    }

    public String getShowId() {
        return showId == null ? "" : showId;
    }

    public void setShowId(String showId) {
        this.showId = showId == null ? "" : showId;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }
}
