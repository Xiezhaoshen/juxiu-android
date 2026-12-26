package com.benben.bean;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class RoomTagBean implements Serializable {

    private String id;
    private String tagsTitle;
    private String tagsStatus;
    private String createTime;
    private String createBy;
    private String updateTime;
    private String updateBy;
    private String delFlag;
    private String name;
    private String type;
    private boolean isSelected = false;
    private int sex = -1;
    /**
     * tagIcon
     */
    @SerializedName("tagIcon")
    private String tagIcon;

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTagsTitle() {
        return tagsTitle;
    }

    public void setTagsTitle(String tagsTitle) {
        this.tagsTitle = tagsTitle;
    }

    public String getTagsStatus() {
        return tagsStatus;
    }

    public void setTagsStatus(String tagsStatus) {
        this.tagsStatus = tagsStatus;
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

    public String getTagIcon() {
        return tagIcon;
    }

    public void setTagIcon(String tagIcon) {
        this.tagIcon = tagIcon;
    }
}
