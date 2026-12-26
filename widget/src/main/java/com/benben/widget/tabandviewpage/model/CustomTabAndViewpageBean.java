package com.benben.widget.tabandviewpage.model;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/6/18
 * Time: 11:15
 * 项目名称：BaseFramework
 * 类名称：TopBean
 */
public class CustomTabAndViewpageBean {
    private String content;//显示的内容
    private boolean isSelector;//是否被选中
    private boolean isFullScreen;//全屏
    private int imageID;//图片id
    private int imageSelectorID;//选中图片id
    private String id;
    private boolean isLive;
    private int number;
    //是否展示我的模块上的小红点
    private boolean isTips;

    public boolean isTips() {
        return isTips;
    }

    public void setTips(boolean tips) {
        isTips = tips;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public boolean isLive() {
        return isLive;
    }

    public void setLive(boolean live) {
        isLive = live;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public boolean isFullScreen() {
        return isFullScreen;
    }

    public void setFullScreen(boolean fullScreen) {
        isFullScreen = fullScreen;
    }

    public int getImageSelectorID() {
        return imageSelectorID;
    }

    public void setImageSelectorID(int imageSelectorID) {
        this.imageSelectorID = imageSelectorID;
    }

    public String getContent() {
        return content == null ? "" : content;
    }

    public void setContent(String content) {
        this.content = content == null ? "" : content;
    }

    public boolean isSelector() {
        return isSelector;
    }

    public void setSelector(boolean selector) {
        isSelector = selector;
    }

    public int getImageID() {
        return imageID;
    }

    public void setImageID(int imageID) {
        this.imageID = imageID;
    }

    public int getLogoResource() {
        return isSelector ? imageSelectorID : imageID;
    }
}
