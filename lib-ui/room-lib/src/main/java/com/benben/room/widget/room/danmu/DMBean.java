package com.benben.room.widget.room.danmu;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class DMBean {
    private String type;//1：普通喇叭弹幕，2：爵位进场弹幕
    private String nickname;
    @SerializedName(value = "directId", alternate = {"direct_id", "roomId", "room_id"})
    private String directId;
    private String userName;
    private String userAvatar;
    private String userId;
    private String peerageImage;
    private String nameplateName;
    private String nameplateImage;
    private String content;
    private String enterImage;
    private String wealthImage;
    private String giftName;
    private String giftNum;
    private String giftImage;
    private String cmd;
    @SerializedName("title")
    private String title;
    private List<GiftUser> toUserList;
    private String message_type;
    private String peerageName;
    /** 开通天数文案，如 "1000天"（open_peerage） */
    private String dayNum;
    /** 服务端拼好的开通文案，如 "恭喜xx开通VIP6*1000天"（open_peerage） */
    private String message;
    private String imageMd5;
    /**
     * 横幅特效资源 URL。
     * open_peerage / big_gift 等用 {@code imageEffects}；
     * {@code send_big_gift} 服务端字段为 {@code effects}，反序列化一并收。
     */
    @SerializedName(value = "imageEffects", alternate = {"effects"})
    private String imageEffects;

    public String getWealthImage() {
        return wealthImage;
    }

    public void setWealthImage(String wealthImage) {
        this.wealthImage = wealthImage;
    }

    public String getImageEffects() {
        return imageEffects;
    }

    public void setImageEffects(String imageEffects) {
        this.imageEffects = imageEffects;
    }

    public String getImageMd5() {
        return imageMd5;
    }

    public void setImageMd5(String imageMd5) {
        this.imageMd5 = imageMd5;
    }

    public String getPeerageName() {
        return peerageName;
    }

    public void setPeerageName(String peerageName) {
        this.peerageName = peerageName;
    }

    public String getDayNum() {
        return dayNum;
    }

    public void setDayNum(String dayNum) {
        this.dayNum = dayNum;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessageType() {
        return message_type;
    }

    public void setMessageType(String messageType) {
        this.message_type = messageType;
    }


    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }

    public String getGiftNum() {
        return giftNum;
    }

    public void setGiftNum(String giftNum) {
        this.giftNum = giftNum;
    }

    public String getGiftImage() {
        return giftImage;
    }

    public void setGiftImage(String giftImage) {
        this.giftImage = giftImage;
    }

    public List<GiftUser> getToUserList() {
        return toUserList;
    }

    public void setToUserList(List<GiftUser> toUserList) {
        this.toUserList = toUserList;
    }

    public String getCmd() {
        return cmd;
    }

    public void setCmd(String cmd) {
        this.cmd = cmd;
    }

    public String getEnterImage() {
        return enterImage;
    }

    public void setEnterImage(String enterImage) {
        this.enterImage = enterImage;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPeerageImage() {
        return peerageImage;
    }

    public void setPeerageImage(String peerageImage) {
        this.peerageImage = peerageImage;
    }

    public String getNameplateName() {
        return nameplateName;
    }

    public void setNameplateName(String nameplateName) {
        this.nameplateName = nameplateName;
    }

    public String getNameplateImage() {
        return nameplateImage;
    }

    public void setNameplateImage(String nameplateImage) {
        this.nameplateImage = nameplateImage;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public static class GiftUser {
        private String userName;
        private String userAvatar;
        private String userId;

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getUserAvatar() {
            return userAvatar;
        }

        public void setUserAvatar(String userAvatar) {
            this.userAvatar = userAvatar;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
    }
}
