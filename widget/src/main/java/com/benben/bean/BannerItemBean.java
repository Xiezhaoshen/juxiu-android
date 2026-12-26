package com.benben.bean;

import com.benben.adapter.BannerBean;
import com.benben.basecommon.imageload.ImageLoader;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/2
 * Time: 15:47
 * 项目名称：木火通明
 * 类名称：BannerBean
 */
public class BannerItemBean extends BannerBean {
    private String business;
    private String content;
    private String createBy;
    private String createTime;
    private int delFlag;
    private String id;
    private String image;
    private int place;
    private String resourceId;
    private int skipType;
    private int sort;
    private int type;
    private String updateBy;
    private String updateTime;

    @Override
    public String imageUrl() {
        String url = "";
        if (getType() == 0) {
            url = getImage();
        } else {
            url = getImage() + "?x-oss-process=video/snapshot,t_0,m_fast";
        }
        return ImageLoader.getOSSURL(url);
    }

    public String getBusiness() {
        return business;
    }

    public void setBusiness(String business) {
        this.business = business;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getPlace() {
        return place;
    }

    public void setPlace(int place) {
        this.place = place;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public int getSkipType() {
        return skipType;
    }

    public void setSkipType(int skipType) {
        this.skipType = skipType;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
}
