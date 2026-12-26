package com.benben.room.bean;

import com.alibaba.fastjson.serializer.SerializeBeanInfo;

import java.io.Serializable;

public class RoomBgBean implements Serializable {

    private String id;
    private String backdropImg;
    /** 动效背景 URL（.mp4 / .vap），有值时优先于 backdropImg 播放 */
    private String backdropEffects;
    private String backdropStatus;
    private String backdropName;
    private String sort;
    private String createTime;
    private String createBy;
    private String updateTime;
    private String updateBy;
    private String delFlag;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBackdropName() {
        return backdropName;
    }

    public void setBackdropName(String backdropName) {
        this.backdropName = backdropName;
    }

    public String getBackdropImg() {
        return backdropImg;
    }

    public void setBackdropImg(String backdropImg) {
        this.backdropImg = backdropImg;
    }

    public String getBackdropEffects() {
        return backdropEffects;
    }

    public void setBackdropEffects(String backdropEffects) {
        this.backdropEffects = backdropEffects;
    }

    public String getBackdropStatus() {
        return backdropStatus;
    }

    public void setBackdropStatus(String backdropStatus) {
        this.backdropStatus = backdropStatus;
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

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
}
