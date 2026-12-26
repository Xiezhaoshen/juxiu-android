package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class PkEndCaseListBean {

    @SerializedName("id")
    private String id;
    @SerializedName("name")
    private String name;
    @SerializedName("sort")
    private int sort;
    @SerializedName("createTime")
    private String createTime;
    @SerializedName("delFlag")
    private int delFlag;
    private boolean isSelect;


    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }
}
