package com.benben.frame.base.upload;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/28
 * Time: 15:18
 * 项目名称：base-demo
 * 类名称：ImageBean
 */
public class upLoadBean {
    String upUrl ;
    String webUrl;
    String key;

    public upLoadBean(String upUrl, String key) {
        this.upUrl = upUrl;

        this.key = key;
    }

    public String getUpUrl() {
        return upUrl == null ? "" : upUrl;
    }

    public void setUpUrl(String upUrl) {
        this.upUrl = upUrl == null ? "" : upUrl;
    }

    public String getWebUrl() {
        return webUrl == null ? "" : webUrl;
    }

    public void setWebUrl(String webUrl) {
        this.webUrl = webUrl == null ? "" : webUrl;
    }

    public String getKey() {
        return key == null ? "" : key;
    }

    public void setKey(String key) {
        this.key = key == null ? "" : key;
    }
}
