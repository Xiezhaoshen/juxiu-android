package com.benben.room.bean;

public class RoomPersonalDataBean {

    private String monthFansGroup="0";
    private String monthIncome="0";
    private String monthLiveTime;
    private String todayFansGroup;//今日直推主播数量
    private String todayIncome;//今日收入
    private String todayLiveTime;//今日时长

    public String getMonthFansGroup() {
        return monthFansGroup;
    }

    public void setMonthFansGroup(String monthFansGroup) {
        this.monthFansGroup = monthFansGroup;
    }

    public String getMonthIncome() {
        return monthIncome;
    }

    public void setMonthIncome(String monthIncome) {
        this.monthIncome = monthIncome;
    }

    public String getMonthLiveTime() {
        return monthLiveTime;
    }

    public void setMonthLiveTime(String monthLiveTime) {
        this.monthLiveTime = monthLiveTime;
    }

    public String getTodayFansGroup() {
        return todayFansGroup;
    }

    public void setTodayFansGroup(String todayFansGroup) {
        this.todayFansGroup = todayFansGroup;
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
}
