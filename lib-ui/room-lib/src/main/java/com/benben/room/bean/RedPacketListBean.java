package com.benben.room.bean;

public class RedPacketListBean {

    private long remainingTime;// 剩余时间（毫秒）
    private long countdownTime;// 倒计时的时间（毫秒）
    private long currentTime;
    private String id;
    private long startTime;
    private String directId;
    private String userId;
    private String quantity;
    private String integralNum;
    private int countDown;
    private int participation;
    private String createTime;
    private String command;
    private String nickname;
    private int isPast;

    public int getIsPast() {
        return isPast;
    }

    public void setIsPast(int isPast) {
        this.isPast = isPast;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public long getRemainingTime() {
        return remainingTime;
    }

    public void setRemainingTime(long remainingTime) {
        this.remainingTime = remainingTime;
    }

    public long getCountdownTime() {
        return countdownTime;
    }

    public void setCountdownTime(long countdownTime) {
        this.countdownTime = countdownTime;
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
        // 列表文案：未结束用「分秒」；入口 MM:SS 由 BaseRoomView 单独格式化
        return String.format("%02d分%02d秒", minutes, seconds);
    }

    public String getFormattedRemainingTime2() {
        if (remainingTime <= 0) {
            return "0分钟0秒";
        }
        long totalSeconds = remainingTime / 1000;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        return String.format("%d分钟%d秒", minutes, seconds);
    }

    public long getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(long currentTime) {
        this.currentTime = currentTime;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
    }

    public int getCountDown() {
        return countDown;
    }

    public void setCountDown(int countDown) {
        this.countDown = countDown;
    }

    public int getParticipation() {
        return participation;
    }

    public void setParticipation(int participation) {
        this.participation = participation;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }
}
