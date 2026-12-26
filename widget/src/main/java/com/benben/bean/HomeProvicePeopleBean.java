package com.benben.bean;

import com.google.gson.annotations.SerializedName;

 
public class HomeProvicePeopleBean {


    /**
     * age
     */
    @SerializedName("age")
    private String age;
    /**
     * avatar
     */
    @SerializedName("avatar")
    private String avatar;
    /**
     * directId
     */
    @SerializedName("directId")
    private String directId;
    /**
     * directTitle
     */
    @SerializedName("directTitle")
    private String directTitle;
    /**
     * directTypeId
     */
    @SerializedName("directTypeId")
    private String directTypeId;
    /**
     * directTypeName
     */
    @SerializedName("directTypeName")
    private String directTypeName;
    /**
     * homeProvince
     */
    @SerializedName("homeProvince")
    private String homeProvince;
    /**
     * liveStatus
     */
    @SerializedName("liveStatus")
    private String liveStatus;
    /**
     * nickname
     */
    @SerializedName("nickname")
    private String nickname;
    /**
     * showId
     */
    @SerializedName("showId")
    private String showId;
    /**
     * signature
     */
    @SerializedName("signature")
    private String signature;
    /**
     * userId
     */
    @SerializedName("userId")
    private String userId;

    public String getAge() {
        return age == null ? "" : age;
    }

    public void setAge(String age) {
        this.age = age == null ? "" : age;
    }

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }

    public String getDirectId() {
        return directId == null ? "" : directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId == null ? "" : directId;
    }

    public String getDirectTitle() {
        return directTitle == null ? "" : directTitle;
    }

    public void setDirectTitle(String directTitle) {
        this.directTitle = directTitle == null ? "" : directTitle;
    }

    public String getDirectTypeId() {
        return directTypeId == null ? "" : directTypeId;
    }

    public void setDirectTypeId(String directTypeId) {
        this.directTypeId = directTypeId == null ? "" : directTypeId;
    }

    public String getDirectTypeName() {
        return directTypeName == null ? "" : directTypeName;
    }

    public void setDirectTypeName(String directTypeName) {
        this.directTypeName = directTypeName == null ? "" : directTypeName;
    }

    public String getHomeProvince() {
        return homeProvince == null ? "" : homeProvince;
    }

    public void setHomeProvince(String homeProvince) {
        this.homeProvince = homeProvince == null ? "" : homeProvince;
    }

    public String getLiveStatus() {
        return liveStatus == null ? "" : liveStatus;
    }

    public void setLiveStatus(String liveStatus) {
        this.liveStatus = liveStatus == null ? "" : liveStatus;
    }

    public String getNickname() {
        return nickname == null ? "" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname == null ? "" : nickname;
    }

    public String getShowId() {
        return showId == null ? "" : showId;
    }

    public void setShowId(String showId) {
        this.showId = showId == null ? "" : showId;
    }

    public String getSignature() {
        return signature == null ? "" : signature;
    }

    public void setSignature(String signature) {
        this.signature = signature == null ? "" : signature;
    }

    public String getUserId() {
        return userId == null ? "" : userId;
    }

    public void setUserId(String userId) {
        this.userId = userId == null ? "" : userId;
    }
}
