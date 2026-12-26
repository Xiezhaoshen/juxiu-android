package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class SongRecordListBean {


    /**
     * id
     */
    @SerializedName("id")
    private String id;
    /**
     * originalId
     */
    @SerializedName("originalId")
    private String originalId;
    /**
     * originalName
     */
    @SerializedName("originalName")
    private String originalName;
    /**
     * originalPrice
     */
    @SerializedName("originalPrice")
    private String originalPrice;
    /**
     * directId
     */
    @SerializedName("directId")
    private String directId;
    /**
     * userId
     */
    @SerializedName("userId")
    private String userId;
    /**
     * userName
     */
    @SerializedName("userName")
    private String userName;
    /**
     * clickUserId
     */
    @SerializedName("clickUserId")
    private String clickUserId;
    /**
     * clickUserName
     */
    @SerializedName("clickUserName")
    private String clickUserName;
    /**
     * addDiamondNum
     */
    @SerializedName("addDiamondNum")
    private String addDiamondNum;
    /**
     * gapDiamondNum
     */
    @SerializedName("gapDiamondNum")
    private String gapDiamondNum;
    /**
     * status
     */
    @SerializedName("status")
    private String status;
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
    private String gapIntegralNum;
    private String addIntegralNum;

    public String getAddIntegralNum() {
        return addIntegralNum;
    }

    public void setAddIntegralNum(String addIntegralNum) {
        this.addIntegralNum = addIntegralNum;
    }

    public String getGapIntegralNum() {
        return gapIntegralNum;
    }

    public void setGapIntegralNum(String gapIntegralNum) {
        this.gapIntegralNum = gapIntegralNum;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOriginalId() {
        return originalId;
    }

    public void setOriginalId(String originalId) {
        this.originalId = originalId;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(String originalPrice) {
        this.originalPrice = originalPrice;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getClickUserId() {
        return clickUserId;
    }

    public void setClickUserId(String clickUserId) {
        this.clickUserId = clickUserId;
    }

    public String getClickUserName() {
        return clickUserName;
    }

    public void setClickUserName(String clickUserName) {
        this.clickUserName = clickUserName;
    }

    public String getAddDiamondNum() {
        return addDiamondNum;
    }

    public void setAddDiamondNum(String addDiamondNum) {
        this.addDiamondNum = addDiamondNum;
    }

    public String getGapDiamondNum() {
        return gapDiamondNum;
    }

    public void setGapDiamondNum(String gapDiamondNum) {
        this.gapDiamondNum = gapDiamondNum;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
