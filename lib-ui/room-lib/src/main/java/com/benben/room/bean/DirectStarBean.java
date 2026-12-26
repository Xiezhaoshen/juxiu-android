package com.benben.room.bean;

public class DirectStarBean {

    private String giftId;
    private String user_avatar;
    private String showId;
    private String user_id;
    private String receive_user;
    private String giftName;
    private String user_name;
    private String giftNum;
    private String giftPrice;
    private String receive_name;
    private String receive_avatar;
    private String message_type;
    private String directId;
    private String countdown;
    private String isBoundMysterious = "0";//是否是神秘人 1是，0否

    public void setIsBoundMysterious(String isBoundMysterious) {
        this.isBoundMysterious = isBoundMysterious;
    }

    public String getIsBoundMysterious() {
        return isBoundMysterious;
    }
    public String getReceive_avatar() {
        return receive_avatar;
    }

    public void setReceive_avatar(String receive_avatar) {
        this.receive_avatar = receive_avatar;
    }

    public String getCountdown() {
        return countdown;
    }

    public void setCountdown(String countdown) {
        this.countdown = countdown;
    }

    public String getGiftId() {
        return giftId;
    }

    public void setGiftId(String giftId) {
        this.giftId = giftId;
    }

    public String getUser_avatar() {
        return user_avatar;
    }

    public void setUser_avatar(String user_avatar) {
        this.user_avatar = user_avatar;
    }

    public String getShowId() {
        return showId;
    }

    public void setShowId(String showId) {
        this.showId = showId;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getReceive_user() {
        return receive_user;
    }

    public void setReceive_user(String receive_user) {
        this.receive_user = receive_user;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getGiftNum() {
        return giftNum;
    }

    public void setGiftNum(String giftNum) {
        this.giftNum = giftNum;
    }

    public String getGiftPrice() {
        return giftPrice;
    }

    public void setGiftPrice(String giftPrice) {
        this.giftPrice = giftPrice;
    }

    public String getReceive_name() {
        return receive_name;
    }

    public void setReceive_name(String receive_name) {
        this.receive_name = receive_name;
    }

    public String getMessage_type() {
        return message_type;
    }

    public void setMessage_type(String message_type) {
        this.message_type = message_type;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }
}
