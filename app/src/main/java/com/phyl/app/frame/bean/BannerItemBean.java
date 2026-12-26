package com.phyl.app.frame.bean;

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


    /**
     * content
     */
    private String content;
    /**
     * createBy
     */
    private String createBy;
    /**
     * createTime
     */
    private String createTime;
    /**
     * delFlag
     */
    private int delFlag;
    /**
     * id
     */
    private String id;
    /**
     * image
     */
    private String image;
    /**
     * sort
     */
    private int sort;
    /**
     * updateBy
     */
    private String updateBy;
    /**
     * updateTime
     */
    private String updateTime;
    /**
     * title : 动物节
     * type : 0
     */

    private String title;
    private String linkData;
    private int type;//0图片 1-视频
    private int linkType;//0-不跳转 1-动态 2-外链

    public String getLinkData() {
        return linkData == null ? "" : linkData;
    }

    public void setLinkData(String linkData) {
        this.linkData = linkData == null ? "" : linkData;
    }

    public int getLinkType() {
        return linkType;
    }

    public void setLinkType(int linkType) {
        this.linkType = linkType;
    }

    @Override
    public String imageUrl()
    {
        String url = "";
        if (getType()==0){
            url = getImage();
        }else {
            url = getImage()+"?x-oss-process=video/snapshot,t_0,m_fast";
        }
        return ImageLoader.getOSSURL(url);
    }

    public String getContent() {
        return content == null ? "" : content;
    }

    public void setContent(String content) {
        this.content = content == null ? "" : content;
    }

    public String getCreateBy() {
        return createBy == null ? "" : createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy == null ? "" : createBy;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getImage() {
        return image == null ? "" : image;
    }

    public void setImage(String image) {
        this.image = image == null ? "" : image;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public String getUpdateBy() {
        return updateBy == null ? "" : updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy == null ? "" : updateBy;
    }

    public String getUpdateTime() {
        return updateTime == null ? "" : updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime == null ? "" : updateTime;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
