package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class CatShopBean {

    @SerializedName("id")
    private String id;
    @SerializedName("goodsId")
    private String goodsId;
    @SerializedName("goodsImage")
    private String goodsImage;
    @SerializedName("goodsName")
    private String goodsName;
    @SerializedName("fishNum")
    private String fishNum;
    @SerializedName("sort")
    private int sort;
    @SerializedName("createTime")
    private String createTime;
    @SerializedName("delFlag")
    private int delFlag;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public String getFishNum() {
        return fishNum;
    }

    public void setFishNum(String fishNum) {
        this.fishNum = fishNum;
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
