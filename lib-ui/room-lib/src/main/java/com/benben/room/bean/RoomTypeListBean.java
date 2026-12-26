package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

 
public class RoomTypeListBean {


    /**
     * description
     */
    @SerializedName("description")
    private String description;
    /**
     * id
     */
    @SerializedName("id")
    private String id;
    /**
     * isPay
     */
    @SerializedName("isPay")
    private String isPay;
    /**
     * isSmallWheat
     */
    @SerializedName("isSmallWheat")
    private String isSmallWheat;
    /**
     * name
     */
    @SerializedName("name")
    private String name;
    /**
     * wheatNum
     */
    @SerializedName("wheatNum")
    private String wheatNum;

    public String getDescription() {
        return description == null ? "" : description;
    }

    public void setDescription(String description) {
        this.description = description == null ? "" : description;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getIsPay() {
        return isPay == null ? "" : isPay;
    }

    public void setIsPay(String isPay) {
        this.isPay = isPay == null ? "" : isPay;
    }

    public String getIsSmallWheat() {
        return isSmallWheat == null ? "" : isSmallWheat;
    }

    public void setIsSmallWheat(String isSmallWheat) {
        this.isSmallWheat = isSmallWheat == null ? "" : isSmallWheat;
    }

    public String getName() {
        return name == null ? "" : name;
    }

    public void setName(String name) {
        this.name = name == null ? "" : name;
    }

    public String getWheatNum() {
        return wheatNum == null ? "" : wheatNum;
    }

    public void setWheatNum(String wheatNum) {
        this.wheatNum = wheatNum == null ? "" : wheatNum;
    }
}
