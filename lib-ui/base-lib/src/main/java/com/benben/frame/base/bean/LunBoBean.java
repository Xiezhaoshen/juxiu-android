package com.benben.frame.base.bean;

public class LunBoBean {
    String url;//图片地址
    String tag;//区分图片 和视频

    public LunBoBean(String url, String tag) {
        this.url = url;
        this.tag = tag;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }
}
