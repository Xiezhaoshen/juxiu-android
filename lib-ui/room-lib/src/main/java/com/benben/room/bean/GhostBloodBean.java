package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class GhostBloodBean {

    @SerializedName("id")
    private String id;
    @SerializedName("ratio")
    private String ratio;
    @SerializedName("num")
    private String num;
    @SerializedName("maxNum")
    private String maxNum;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRatio() {
        return ratio;
    }

    public void setRatio(String ratio) {
        this.ratio = ratio;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public String getMaxNum() {
        return maxNum;
    }

    public void setMaxNum(String maxNum) {
        this.maxNum = maxNum;
    }
}
