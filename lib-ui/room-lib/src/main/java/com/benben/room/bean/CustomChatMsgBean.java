package com.benben.room.bean;

/**
 * Created by Android Studio.
 * User: ywh
 * Date: 2022/3/24 0024
 * Time: 11:18
 * 类名称：讲解货品
 */
public class CustomChatMsgBean {

    /**
     * cmd : CustomCmdMsg
     * data : {"cmd":"21","goodsId":"a5aded0d6ae3442e86701bb0e32f6f0e","goodsName":"冰丝九分灯笼裤","picture":"841817873306488832.png","price":399}
     */

    private String cmd;
    private ChatMsgBean data;

    public String getCmd() {
        return cmd;
    }

    public void setCmd(String cmd) {
        this.cmd = cmd;
    }

    public ChatMsgBean getData() {
        return data;
    }

    public void setData(ChatMsgBean data) {
        this.data = data;
    }

    public static class ChatMsgBean {
        private String cmd;         //事件

        private String message_type;


        private String logo;

        private String content;  //发的话

        private String bubble; //聊天气泡
        private String chatBubbleImageIos; //聊天气泡
        private String userId;

        private String userName;

        private String targetUserName;
        private String targetUserId;

        private String gifUrl;


        private int type;

        private String level;
        private String imgUrl;
        private String giftName;
        private String giftNumber;
        private String giftImage;
        private String giftId;
        private String receiveName;
        private String receiveUserId;
        private String userAvatar;
        private String receiveAvatar;
        private String userIdentity;
        private String wealthImage;
        private String nameplateImage;
        private String nameplateName;
        private String kingName;
        private String avatarFrameImage;
        private String charmImage;
        private String peerageImage;
        private String wheatId;
        private int isNew;
        private int isMystery;
        private int receiveIsMystery;
        private String sex;
        private String age;
        private String isMember;
        private String isPretty;
        private String colorTone;

        public String getChatBubbleImageIos() {
            return chatBubbleImageIos;
        }

        public void setChatBubbleImageIos(String chatBubbleImageIos) {
            this.chatBubbleImageIos = chatBubbleImageIos;
        }

        public String getColorTone() {
            return colorTone;
        }

        public void setColorTone(String colorTone) {
            this.colorTone = colorTone;
        }

        public String getIsMember() {
            return isMember;
        }

        public void setIsMember(String isMember) {
            this.isMember = isMember;
        }

        public String getIsPretty() {
            return isPretty;
        }

        public void setIsPretty(String isPretty) {
            this.isPretty = isPretty;
        }

        public String getSex() {
            return sex;
        }

        public void setSex(String sex) {
            this.sex = sex;
        }

        public String getAge() {
            return age;
        }

        public void setAge(String age) {
            this.age = age;
        }

        public int getReceiveIsMystery() {
            return receiveIsMystery;
        }

        public void setReceiveIsMystery(int receiveIsMystery) {
            this.receiveIsMystery = receiveIsMystery;
        }

        public int getIsMystery() {
            return isMystery;
        }

        public void setIsMystery(int isMystery) {
            this.isMystery = isMystery;
        }

        public String getGiftId() {
            return giftId;
        }

        public void setGiftId(String giftId) {
            this.giftId = giftId;
        }

        public int getIsNew() {
            return isNew;
        }

        public void setIsNew(int isNew) {
            this.isNew = isNew;
        }

        public String getWheatId() {
            return wheatId;
        }

        public void setWheatId(String wheatId) {
            this.wheatId = wheatId;
        }

        public String getGifUrl() {
            return gifUrl;
        }

        public void setGifUrl(String gifUrl) {
            this.gifUrl = gifUrl;
        }

        public String getReceiveUserId() {
            return receiveUserId;
        }

        public void setReceiveUserId(String receiveUserId) {
            this.receiveUserId = receiveUserId;
        }

        public String getPeerageImage() {
            return peerageImage;
        }

        public void setPeerageImage(String peerageImage) {
            this.peerageImage = peerageImage;
        }

        public String getCharmImage() {
            return charmImage;
        }

        public void setCharmImage(String charmImage) {
            this.charmImage = charmImage;
        }

        public String getAvatarFrameImage() {
            return avatarFrameImage;
        }

        public void setAvatarFrameImage(String avatarFrameImage) {
            this.avatarFrameImage = avatarFrameImage;
        }

        public String getKingName() {
            return kingName;
        }

        public void setKingName(String kingName) {
            this.kingName = kingName;
        }

        public String getNameplateImage() {
            return nameplateImage;
        }

        public void setNameplateImage(String nameplateImage) {
            this.nameplateImage = nameplateImage;
        }

        public String getNameplateName() {
            return nameplateName;
        }

        public void setNameplateName(String nameplateName) {
            this.nameplateName = nameplateName;
        }

        public String getWealthImage() {
            return wealthImage;
        }

        public void setWealthImage(String wealthImage) {
            this.wealthImage = wealthImage;
        }

        public String getUserIdentity() {
            return userIdentity;
        }

        public void setUserIdentity(String userIdentity) {
            this.userIdentity = userIdentity;
        }

        public String getGiftNumber() {
            return giftNumber;
        }

        public void setGiftNumber(String giftNumber) {
            this.giftNumber = giftNumber;
        }

        public String getGiftName() {
            return giftName;
        }

        public void setGiftName(String giftName) {
            this.giftName = giftName;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getLevel() {
            return level;
        }

        public void setLevel(String level) {
            this.level = level;
        }

        public String getMessage_type() {
            return message_type;
        }

        public void setMessage_type(String message_type) {
            this.message_type = message_type;
        }

        public int getType() {
            return type;
        }

        public void setType(int type) {
            this.type = type;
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

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getUserName() {
            return isMystery == 1 ? "神秘人" : userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getCmd() {
            return cmd;
        }

        public void setCmd(String cmd) {
            this.cmd = cmd;
        }

        public String getLogo() {
            return logo;
        }

        public void setLogo(String logo) {
            this.logo = logo;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getBubble() {
            return bubble;
        }

        public void setBubble(String bubble) {
            this.bubble = bubble;
        }

        public String getGiftImage() {
            return giftImage;
        }

        public void setGiftImage(String giftImage) {
            this.giftImage = giftImage;
        }

        public String getReceiveName() {
            return receiveName;
        }

        public void setReceiveName(String receiveName) {
            this.receiveName = receiveName;
        }

        public String getUserAvatar() {
            return userAvatar;
        }

        public void setUserAvatar(String userAvatar) {
            this.userAvatar = userAvatar;
        }

        public String getReceiveAvatar() {
            return receiveAvatar;
        }

        public void setReceiveAvatar(String receiveAvatar) {
            this.receiveAvatar = receiveAvatar;
        }

    }
}
