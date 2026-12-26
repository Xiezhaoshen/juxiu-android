package com.benben.room.bean;

import java.io.Serializable;

public class UserDirectVOList implements Serializable {

    private int age;
    private String avatar;
    private int barleyNum;
    private String charmImage;
    private String charmLevel;
    private String consumeImage;
    private String consumeLevel;
    private String diamondNum;
    private int isBanned;
    private int isInvitee;
    private String joinTime;
    private int likeNum;
    private String nickname;
    private int sex;
    private String showId;
    private String  thisDiamondNum;
    private String userId;
    private int userIdentity;
    private String isBoundMysterious = "0";//是否是神秘人 1是，0否

    public String getIsBoundMysterious() {
        return isBoundMysterious;
    }

    public void setIsBoundMysterious(String isBoundMysterious) {
        this.isBoundMysterious = isBoundMysterious;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
    public String getAvatar() {
        return avatar;
    }

    public void setBarleyNum(int barleyNum) {
        this.barleyNum = barleyNum;
    }
    public int getBarleyNum() {
        return barleyNum;
    }

    public void setCharmImage(String charmImage) {
        this.charmImage = charmImage;
    }
    public String getCharmImage() {
        return charmImage;
    }

    public String getCharmLevel() {
        return charmLevel;
    }

    public void setCharmLevel(String charmLevel) {
        this.charmLevel = charmLevel;
    }

    public String getConsumeImage() {
        return consumeImage;
    }

    public void setConsumeImage(String consumeImage) {
        this.consumeImage = consumeImage;
    }

    public String getConsumeLevel() {
        return consumeLevel;
    }

    public void setConsumeLevel(String consumeLevel) {
        this.consumeLevel = consumeLevel;
    }

    public String getDiamondNum() {
        return diamondNum;
    }

    public void setDiamondNum(String diamondNum) {
        this.diamondNum = diamondNum;
    }

    public void setThisDiamondNum(String thisDiamondNum) {
        this.thisDiamondNum = thisDiamondNum;
    }

    public void setIsBanned(int isBanned) {
        this.isBanned = isBanned;
    }
    public int getIsBanned() {
        return isBanned;
    }

    public void setIsInvitee(int isInvitee) {
        this.isInvitee = isInvitee;
    }
    public int getIsInvitee() {
        return isInvitee;
    }

    public void setJoinTime(String joinTime) {
        this.joinTime = joinTime;
    }
    public String getJoinTime() {
        return joinTime;
    }

    public void setLikeNum(int likeNum) {
        this.likeNum = likeNum;
    }
    public int getLikeNum() {
        return likeNum;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    public String getNickname() {
        return nickname;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }
    public int getSex() {
        return sex;
    }

    public void setShowId(String showId) {
        this.showId = showId;
    }
    public String getShowId() {
        return showId;
    }

    public String getThisDiamondNum() {
        return thisDiamondNum;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getUserId() {
        return userId;
    }

    public void setUserIdentity(int userIdentity) {
        this.userIdentity = userIdentity;
    }
    public int getUserIdentity() {
        return userIdentity;
    }

}