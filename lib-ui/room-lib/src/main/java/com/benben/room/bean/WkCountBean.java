package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class WkCountBean {

    @SerializedName("id")
    private String id;
    @SerializedName("type")
    private int type;
    @SerializedName("num")
    private String num;
    @SerializedName("createTime")
    private String createTime;
    private boolean isSelect;
    @SerializedName("draftNum")
    private String draftNum;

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

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getDraftNum() {
        return draftNum;
    }

    public void setDraftNum(String draftNum) {
        this.draftNum = draftNum;
    }
}
