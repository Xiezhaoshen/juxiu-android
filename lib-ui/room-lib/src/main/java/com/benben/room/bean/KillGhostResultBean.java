package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class KillGhostResultBean {

    @SerializedName("goodsId")
    private String goodsId;
    @SerializedName("goodsImage")
    private String goodsImage;
    @SerializedName("goodsName")
    private String goodsName;
    @SerializedName("goodsNum")
    private String goodsNum;
    @SerializedName("type")
    private int type;

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
    }

    public String getGoodsImage() {
        return goodsImage;
    }

    public void setGoodsImage(String goodsImage) {
        this.goodsImage = goodsImage;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getGoodsNum() {
        return goodsNum;
    }

    public void setGoodsNum(String goodsNum) {
        this.goodsNum = goodsNum;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
