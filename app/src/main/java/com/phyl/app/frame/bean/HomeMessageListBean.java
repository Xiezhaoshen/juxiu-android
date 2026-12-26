package com.phyl.app.frame.bean;

public class HomeMessageListBean {
    /**
     *  "content": "<p>热烈欢迎大家来到追心大家庭</p>",
     *     "createTime": "2024-09-28",
     *     "imgUrl": "",
     *     "subtitle": "热烈欢迎大家来到追心大家庭",
     *     "title":热烈欢迎大家来到追心大家庭
     */

    private String content;
    private String createTime;
    private String imgUrl;
    private String subtitle;
    private String title;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
