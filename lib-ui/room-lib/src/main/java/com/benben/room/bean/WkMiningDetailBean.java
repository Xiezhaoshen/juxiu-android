package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class WkMiningDetailBean {

    @SerializedName("extractNum")
    private String extractNum;
    @SerializedName("minSuperNum")
    private String minSuperNum;
    @SerializedName("thisSuperNum")
    private String thisSuperNum;
    private String isSuper;
    private String nowTime;
    private String superEndTime;
    private String superStartTime;
    private long remainingTime;

    public long getRemainingTime() {
        return remainingTime;
    }

    public void setRemainingTime(long remainingTime) {
        this.remainingTime = remainingTime;
    }

    public void tick() {
        if (remainingTime > 0) {
            remainingTime -= 1000; // 每次调用减少1秒
        }
    }

    public boolean isFinished() {
        return remainingTime <= 0;
    }

    public String getFormattedRemainingTime() {
        if (remainingTime <= 0) {
            return "00:00";
        }
        long totalSeconds = remainingTime / 1000;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public String getIsSuper() {
        return isSuper;
    }

    public void setIsSuper(String isSuper) {
        this.isSuper = isSuper;
    }

    public String getNowTime() {
        return nowTime;
    }

    public void setNowTime(String nowTime) {
        this.nowTime = nowTime;
    }

    public String getSuperEndTime() {
        return superEndTime;
    }

    public void setSuperEndTime(String superEndTime) {
        this.superEndTime = superEndTime;
    }

    public String getSuperStartTime() {
        return superStartTime;
    }

    public void setSuperStartTime(String superStartTime) {
        this.superStartTime = superStartTime;
    }

    public String getExtractNum() {
        return extractNum;
    }

    public void setExtractNum(String extractNum) {
        this.extractNum = extractNum;
    }

    public String getMinSuperNum() {
        return minSuperNum;
    }

    public void setMinSuperNum(String minSuperNum) {
        this.minSuperNum = minSuperNum;
    }

    public String getThisSuperNum() {
        return thisSuperNum;
    }

    public void setThisSuperNum(String thisSuperNum) {
        this.thisSuperNum = thisSuperNum;
    }
}
