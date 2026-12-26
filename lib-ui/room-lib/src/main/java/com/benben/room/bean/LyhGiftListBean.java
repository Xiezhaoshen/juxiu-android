package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class LyhGiftListBean {

    @SerializedName("bl")
    private String bl;
    @SerializedName("duration")
    private String duration;
    @SerializedName("finishingSort")
    private String finishingSort;
    @SerializedName("finishingType")
    private String finishingType;
    @SerializedName("id")
    private String id;
    @SerializedName("name")
    private String name;
    @SerializedName("image")
    private String image;
    @SerializedName("imageEffects")
    private String imageEffects;
    @SerializedName("price")
    private String price;
    @SerializedName("sort")
    private String sort;
    @SerializedName("createTime")
    private String createTime;
    @SerializedName("delFlag")
    private String delFlag;

    public String getBl() {
        return bl;
    }

    public void setBl(String bl) {
        this.bl = bl;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getFinishingSort() {
        return finishingSort;
    }

    public void setFinishingSort(String finishingSort) {
        this.finishingSort = finishingSort;
    }

    public String getFinishingType() {
        return finishingType;
    }

    public void setFinishingType(String finishingType) {
        this.finishingType = finishingType;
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getImageEffects() {
        return imageEffects;
    }

    public void setImageEffects(String imageEffects) {
        this.imageEffects = imageEffects;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
}
