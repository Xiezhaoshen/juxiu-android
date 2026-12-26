package com.benben.room.bean;

public class WheatRosePayBean {
    private boolean isRosePay=false;
    private String payRoseNum="0";
    private int isShowExclusiveRoom;
    private int isShowHideRoom;

    public int getIsShowExclusiveRoom() {
        return isShowExclusiveRoom;
    }

    public void setIsShowExclusiveRoom(int isShowExclusiveRoom) {
        this.isShowExclusiveRoom = isShowExclusiveRoom;
    }

    public int getIsShowHideRoom() {
        return isShowHideRoom;
    }

    public void setIsShowHideRoom(int isShowHideRoom) {
        this.isShowHideRoom = isShowHideRoom;
    }

    public boolean isRosePay() {
        return isRosePay;
    }

    public void setRosePay(boolean rosePay) {
        isRosePay = rosePay;
    }

    public String getPayRoseNum() {
        return payRoseNum;
    }

    public void setPayRoseNum(String payRoseNum) {
        this.payRoseNum = payRoseNum;
    }
}
