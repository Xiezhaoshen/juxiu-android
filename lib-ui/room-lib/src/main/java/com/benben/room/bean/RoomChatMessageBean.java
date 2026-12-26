package com.benben.room.bean;

public class RoomChatMessageBean {
    private String message_type;

    private String content;

    private String userName;

    private String userId;
    private String bubble;

    private String logo;
    private String targetUserName;
    private String targetUserId;

    private String level;
    private String talentImage;
    private String talentLevel;
    private String isBoundMysterious = "0";//是否是神秘人 1是，0否
    private String receiveIsBoundMysterious = "0";//是否是神秘人 1是，0否

    public String getReceiveIsBoundMysterious() {
        return receiveIsBoundMysterious;
    }

    public void setReceiveIsBoundMysterious(String receiveIsBoundMysterious) {
        this.receiveIsBoundMysterious = receiveIsBoundMysterious;
    }

    public String getIsBoundMysterious() {
        return isBoundMysterious;
    }

    public void setIsBoundMysterious(String isBoundMysterious) {
        this.isBoundMysterious = isBoundMysterious;
    }

    public String getTalentImage() {
        return talentImage;
    }

    public void setTalentImage(String talentImage) {
        this.talentImage = talentImage;
    }

    public String getTalentLevel() {
        return talentLevel;
    }

    public void setTalentLevel(String talentLevel) {
        this.talentLevel = talentLevel;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getTargetUserName() {
        return targetUserName;
    }

    public void setTargetUserName(String targetUserName) {
        this.targetUserName = targetUserName;
    }

    public String getTargetUserId() {
        return targetUserId;
    }

    public void setTargetUserId(String targetUserId) {
        this.targetUserId = targetUserId;
    }

    /**
     * "gift_number": 1,
     * "user_avatar": "https://yunan-server.oss-cn-guangzhou.aliyuncs.com/android/202412/20241210/1733818772575.jpg",
     * "receive_avatar": "https://yunan-server.oss-cn-guangzhou.aliyuncs.com/android/202412/20241210/1733818772575.jpg",
     * "gift_image": "https://xgxq.oss-cn-beijing.aliyuncs.com//2024/04/1224471783856541696.png",
     * "user_id": "1866381610898628610",
     * "user_name": "用户1369",
     * "receive_name": "用户1369",
     * "gift_name": "四叶草",
     * "message_type":
     *
     * @return
     */

    //赠送礼物
    private String gift_number;
    private String gift_image;
    private String gift_name;
    private String receive_name;
    private String receive_avatar;
    private String receive_user_id;
    private String gift_id;
    private String user_avatar;
    private String user_id;
    private String user_name;

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getReceive_user_id() {
        return receive_user_id;
    }

    public void setReceive_user_id(String receive_user_id) {
        this.receive_user_id = receive_user_id;
    }

    public String getGift_number() {
        return gift_number;
    }

    public void setGift_number(String gift_number) {
        this.gift_number = gift_number;
    }

    public String getGift_image() {
        return gift_image;
    }

    public void setGift_image(String gift_image) {
        this.gift_image = gift_image;
    }

    public String getGift_name() {
        return gift_name;
    }

    public void setGift_name(String gift_name) {
        this.gift_name = gift_name;
    }

    public String getReceive_name() {
        return receive_name;
    }

    public void setReceive_name(String receive_name) {
        this.receive_name = receive_name;
    }

    public String getReceive_avatar() {
        return receive_avatar;
    }

    public void setReceive_avatar(String receive_avatar) {
        this.receive_avatar = receive_avatar;
    }


    public String getGift_id() {
        return gift_id;
    }

    public void setGift_id(String gift_id) {
        this.gift_id = gift_id;
    }

    public String getUser_avatar() {
        return user_avatar;
    }

    public void setUser_avatar(String user_avatar) {
        this.user_avatar = user_avatar;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getMessage_type() {
        return message_type;
    }

    public void setMessage_type(String message_type) {
        this.message_type = message_type;
    }

    public String getBubble() {
        return bubble;
    }

    public void setBubble(String bubble) {
        this.bubble = bubble;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}
