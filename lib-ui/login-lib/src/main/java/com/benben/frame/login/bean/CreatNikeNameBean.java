package com.benben.frame.login.bean;

import com.google.gson.annotations.SerializedName;

 
public class CreatNikeNameBean {

    /**
     * createBy
     */
    @SerializedName("createBy")
    private String createBy;
    /**
     * createTime
     */
    @SerializedName("createTime")
    private String createTime;
    /**
     * id
     */
    @SerializedName("id")
    private String id;
    /**
     * nickname
     */
    @SerializedName("nickname")
    private String nickname;
    /**
     * sort
     */
    @SerializedName("sort")
    private String sort;
    /**
     * updateBy
     */
    @SerializedName("updateBy")
    private String updateBy;
    /**
     * updateTime
     */
    @SerializedName("updateTime")
    private Object updateTime;

    public String getCreateBy() {
        return createBy == null ? "" : createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy == null ? "" : createBy;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getNickname() {
        return nickname == null ? "" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname == null ? "" : nickname;
    }

    public String getSort() {
        return sort == null ? "" : sort;
    }

    public void setSort(String sort) {
        this.sort = sort == null ? "" : sort;
    }

    public String getUpdateBy() {
        return updateBy == null ? "" : updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy == null ? "" : updateBy;
    }

    public Object getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Object updateTime) {
        this.updateTime = updateTime;
    }
}
