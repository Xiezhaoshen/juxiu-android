package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class KillGhostRecordsBean {

    @SerializedName("id")
    private String id;
    @SerializedName("goodsName")
    private String goodsName;
    @SerializedName("userId")
    private String userId;
    @SerializedName("goodsImage")
    private String goodsImage;
    @SerializedName("guiziId")
    private String guiziId;
    @SerializedName("goodsId")
    private String goodsId;
    @SerializedName("goodsNum")
    private String goodsNum;
    @SerializedName("createTime")
    private String createTime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getGoodsImage() {
        return goodsImage;
    }

    public void setGoodsImage(String goodsImage) {
        this.goodsImage = goodsImage;
    }

    public String getGuiziId() {
        return guiziId;
    }

    public void setGuiziId(String guiziId) {
        this.guiziId = guiziId;
    }

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
    }

    public String getGoodsNum() {
        return goodsNum;
    }

    public void setGoodsNum(String goodsNum) {
        this.goodsNum = goodsNum;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
