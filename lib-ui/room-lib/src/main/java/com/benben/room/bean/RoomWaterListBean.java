package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class RoomWaterListBean {

    @SerializedName("diamondNum")
    private String diamondNum;
    @SerializedName("nickname")
    private String nickname;
    @SerializedName("showId")
    private String showId;
    @SerializedName("userId")
    private String userId;

    public String getDiamondNum() {
        return diamondNum;
    }

    public void setDiamondNum(String diamondNum) {
        this.diamondNum = diamondNum;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getShowId() {
        return showId;
    }

    public void setShowId(String showId) {
        this.showId = showId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
