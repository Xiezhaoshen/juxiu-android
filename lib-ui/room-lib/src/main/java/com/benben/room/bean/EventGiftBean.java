package com.benben.room.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.gson.annotations.SerializedName;

public class EventGiftBean implements MultiItemEntity {


    @SerializedName("id")
    private String id;
    @SerializedName("goodsId")
    private String goodsId;
    @SerializedName("gainDayNum")
    private String gainDayNum;
    @SerializedName("gainGoodsId")
    private String gainGoodsId;
    @SerializedName("gainGoodsImage")
    private String gainGoodsImage;
    @SerializedName("gainGoodsImageEffects")
    private String gainGoodsImageEffects;
    @SerializedName("gainType")
    private int gainType;
    @SerializedName("goodsImage")
    private String goodsImage;
    @SerializedName("goodsImageEffects")
    private String goodsImageEffects;
    @SerializedName("integralNum")
    private String integralNum;
    @SerializedName("sort")
    private int sort;
    @SerializedName("createTime")
    private String createTime;
    @SerializedName("gainGoodsName")
    private String gainGoodsName;
    @SerializedName("goodsName")
    private String goodsName;
    @SerializedName("userAvatar")
    private String userAvatar;
    @SerializedName("createBy")
    private String createBy;
    @SerializedName("updateTime")
    private String updateTime;
    @SerializedName("updateBy")
    private String updateBy;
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

    public String getGainDayNum() {
        return gainDayNum;
    }

    public void setGainDayNum(String gainDayNum) {
        this.gainDayNum = gainDayNum;
    }

    public String getGainGoodsId() {
        return gainGoodsId;
    }

    public void setGainGoodsId(String gainGoodsId) {
        this.gainGoodsId = gainGoodsId;
    }

    public String getGainGoodsImage() {
        return gainGoodsImage;
    }

    public void setGainGoodsImage(String gainGoodsImage) {
        this.gainGoodsImage = gainGoodsImage;
    }

    public String getGainGoodsImageEffects() {
        return gainGoodsImageEffects;
    }

    public void setGainGoodsImageEffects(String gainGoodsImageEffects) {
        this.gainGoodsImageEffects = gainGoodsImageEffects;
    }

    public int getGainType() {
        return gainType;
    }

    public void setGainType(int gainType) {
        this.gainType = gainType;
    }

    public String getGoodsImage() {
        return goodsImage;
    }

    public void setGoodsImage(String goodsImage) {
        this.goodsImage = goodsImage;
    }

    public String getGoodsImageEffects() {
        return goodsImageEffects;
    }

    public void setGoodsImageEffects(String goodsImageEffects) {
        this.goodsImageEffects = goodsImageEffects;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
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

    public String getGainGoodsName() {
        return gainGoodsName;
    }

    public void setGainGoodsName(String gainGoodsName) {
        this.gainGoodsName = gainGoodsName;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }

    @Override
    public int getItemType() {
        return gainType;
    }
}
