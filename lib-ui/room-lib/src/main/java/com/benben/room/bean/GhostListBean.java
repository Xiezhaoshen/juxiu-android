package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class GhostListBean {

    @SerializedName("id")
    private String id;
    @SerializedName("name")
    private String name;
    @SerializedName("image")
    private String image;
    @SerializedName("sort")
    private int sort;
    @SerializedName("discountIntegralNum")
    private String discountIntegralNum;
    @SerializedName("integralNum")
    private String integralNum;
    @SerializedName("createTime")
    private String createTime;
    @SerializedName("delFlag")
    private int delFlag;
    private boolean isSelect;
    private String price;

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public String getDiscountIntegralNum() {
        return discountIntegralNum;
    }

    public void setDiscountIntegralNum(String discountIntegralNum) {
        this.discountIntegralNum = discountIntegralNum;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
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
