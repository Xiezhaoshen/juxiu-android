package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class UserSongListBean {

    /**
     * id
     */
    @SerializedName("id")
    private String id;
    /**
     * name
     */
    @SerializedName("name")
    private String name;
    /**
     * price
     */
    @SerializedName("price")
    private String price;
    /**
     * directId
     */
    @SerializedName("directId")
    private String directId;
    /**
     * createTime
     */
    @SerializedName("createTime")
    private String createTime;
    /**
     * updateTime
     */
    @SerializedName("updateTime")
    private String updateTime;
    /**
     * delFlag
     */
    @SerializedName("delFlag")
    private String delFlag;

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

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
}
