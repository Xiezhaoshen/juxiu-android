package com.tencent.qcloud.tuikit.tuichat.bean;

public class OnlineStatusBean {
    /**
     * {
     *     "userId": "280347265506398294",
     *     "onlineStatus": 2,
     *     "isBlack": 0,
     *     "isFollow": 1
     * }
     */

    private String userId;
    private int onlineStatus;  //用户在线状态（0-不在线 1-在线）
    private int isBlack;      //	是否被拉黑（0否 1是）
    private int isFollow;     //是否关注（0否 1是）

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getOnlineStatus() {
        return onlineStatus;
    }

    public void setOnlineStatus(int onlineStatus) {
        this.onlineStatus = onlineStatus;
    }

    public int getIsBlack() {
        return isBlack;
    }

    public void setIsBlack(int isBlack) {
        this.isBlack = isBlack;
    }

    public int getIsFollow() {
        return isFollow;
    }

    public void setIsFollow(int isFollow) {
        this.isFollow = isFollow;
    }
}
