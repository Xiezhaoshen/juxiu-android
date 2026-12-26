package com.benben.bean;

import com.blankj.utilcode.util.ObjectUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ChatRoomListBean {
    private String avatar;
    private int directStatus;
    private String directTypeIcon;
    private String directTypeTinctTone;
    private String directTypeTitle;
    private String id;
    private String image;
    private String nickName;
    private String popularityNum;
    private String popularityNumStr;
    private int sex;
    private String showId;
    private String title;
    private String userId;
    private int directType;
    private String userAvatar;
    private int userIdentity;
    private String userName;
    private String tagIcon;
    private int userSex;
    private String userAvatars;
    private String userNum;
    private int hourRank;
    private int previewType;
    private String livePullUrl;

    public int getHourRank() {
        return hourRank;
    }

    public void setHourRank(int hourRank) {
        this.hourRank = hourRank;
    }

    public int getPreviewType() {
        return previewType;
    }

    public void setPreviewType(int previewType) {
        this.previewType = previewType;
    }

    public String getLivePullUrl() {
        return livePullUrl;
    }

    public void setLivePullUrl(String livePullUrl) {
        this.livePullUrl = livePullUrl;
    }

    public String getDirectTypeTinctTone() {
        return directTypeTinctTone;
    }

    public void setDirectTypeTinctTone(String directTypeTinctTone) {
        this.directTypeTinctTone = directTypeTinctTone;
    }

    public String getUserNum() {
        return userNum;
    }

    public void setUserNum(String userNum) {
        this.userNum = userNum;
    }

    public List<String> getUserAvatars() {
        if (ObjectUtils.isNotEmpty(userAvatars)) {
            return Arrays.asList(userAvatars.split(","));
        }
        return new ArrayList<>();
    }

    public void setUserAvatars(String userAvatars) {
        this.userAvatars = userAvatars;
    }

    public String getPopularityNumStr() {
        return popularityNumStr;
    }

    public void setPopularityNumStr(String popularityNumStr) {
        this.popularityNumStr = popularityNumStr;
    }

    public String getTagIcon() {
        return tagIcon;
    }

    public void setTagIcon(String tagIcon) {
        this.tagIcon = tagIcon;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public int getDirectStatus() {
        return directStatus;
    }

    public void setDirectStatus(int directStatus) {
        this.directStatus = directStatus;
    }

    public String getDirectTypeIcon() {
        return directTypeIcon;
    }

    public void setDirectTypeIcon(String directTypeIcon) {
        this.directTypeIcon = directTypeIcon;
    }

    public String getDirectTypeTitle() {
        return directTypeTitle;
    }

    public void setDirectTypeTitle(String directTypeTitle) {
        this.directTypeTitle = directTypeTitle;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getPopularityNum() {
        return popularityNum;
    }

    public void setPopularityNum(String popularityNum) {
        this.popularityNum = popularityNum;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public String getShowId() {
        return showId;
    }

    public void setShowId(String showId) {
        this.showId = showId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getDirectType() {
        return directType;
    }

    public void setDirectType(int directType) {
        this.directType = directType;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public int getUserIdentity() {
        return userIdentity;
    }

    public void setUserIdentity(int userIdentity) {
        this.userIdentity = userIdentity;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public int getUserSex() {
        return userSex;
    }

    public void setUserSex(int userSex) {
        this.userSex = userSex;
    }
}
