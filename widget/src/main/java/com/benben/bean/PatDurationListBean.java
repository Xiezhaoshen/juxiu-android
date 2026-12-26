package com.benben.bean;

import com.google.gson.annotations.SerializedName;

public class PatDurationListBean {

    @SerializedName("id")
    private String id;
    @SerializedName("minuteNum")
    private String minuteNum;
    @SerializedName("sort")
    private int sort;
    @SerializedName("createTime")
    private String createTime;
    private boolean isSelect;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMinuteNum() {
        return minuteNum;
    }

    public void setMinuteNum(String minuteNum) {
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

    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }
}
