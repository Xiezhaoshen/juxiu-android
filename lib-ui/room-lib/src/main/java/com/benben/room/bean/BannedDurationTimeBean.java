package com.benben.room.bean;

public class BannedDurationTimeBean {

    private String id;
    private int minuteNum;
    private int sort;
    private String createTime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getMinuteNum() {
        return minuteNum;
    }

    public void setMinuteNum(int minuteNum) {
        this.minuteNum = minuteNum;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
