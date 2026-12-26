package com.benben.dome.settings.bean;

import java.io.Serializable;

public class FeedbackRecordBean implements Serializable {


    /**
     * avatar : logo.png
     * contactWay :
     * content : 哈啊哈
     * createTime : 2023-04-04
     * handleContent :
     * handleFlag : 0
     * handleTime : null
     * id : 1643175186993786882
     * image : chalkboard/202304/20230404/1642715131609632770/1680598468067_CMP_20230404165421009.jpg,chalkboard/202304/20230404/1642715131609632770/1680598468339_IMG_20230404165425507.png,
     * nickname : 用户1065
     * type : 会员付费问题
     * userId : 1642715131609632770
     */

    private String avatar;
    private String contactWay;
    private String content;
    private String createTime;
    private String handleContent;
    private int handleFlag;
    private Object handleTime;
    private String id;
    private String imgUrl;
    private String nickname;
    private String type;
    private String userId;
    private String feedbackType;

    public String getFeedbackType() {
        return feedbackType == null ? "" : feedbackType;
    }

    public void setFeedbackType(String feedbackType) {
        this.feedbackType = feedbackType == null ? "" : feedbackType;
    }

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }

    public String getContactWay() {
        return contactWay == null ? "" : contactWay;
    }

    public void setContactWay(String contactWay) {
        this.contactWay = contactWay == null ? "" : contactWay;
    }

    public String getContent() {
        return content == null ? "" : content;
    }

    public void setContent(String content) {
        this.content = content == null ? "" : content;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getHandleContent() {
        return handleContent == null ? "" : handleContent;
    }

    public void setHandleContent(String handleContent) {
        this.handleContent = handleContent == null ? "" : handleContent;
    }

    public int getHandleFlag() {
        return handleFlag;
    }

    public void setHandleFlag(int handleFlag) {
        this.handleFlag = handleFlag;
    }

    public Object getHandleTime() {
        return handleTime;
    }

    public void setHandleTime(Object handleTime) {
        this.handleTime = handleTime;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getNickname() {
        return nickname == null ? "" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname == null ? "" : nickname;
    }

    public String getType() {
        return type == null ? "" : type;
    }

    public void setType(String type) {
        this.type = type == null ? "" : type;
    }

    public String getUserId() {
        return userId == null ? "" : userId;
    }

    public void setUserId(String userId) {
        this.userId = userId == null ? "" : userId;
    }
}
