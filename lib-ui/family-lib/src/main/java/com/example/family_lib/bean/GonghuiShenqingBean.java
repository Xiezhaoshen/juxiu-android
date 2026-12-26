package com.example.family_lib.bean;

import com.google.gson.annotations.SerializedName;

 
public class GonghuiShenqingBean {


    /**
     * age
     */
    @SerializedName("age")
    private String age;
    /**
     * applyStatus
     */
    @SerializedName("applyStatus")
    private String applyStatus;
    /**
     * avatar
     */
    @SerializedName("avatar")
    private String avatar;
    /**
     * birthday
     */
    @SerializedName("birthday")
    private String birthday;
    /**
     * charmLevel
     */
    @SerializedName("charmLevel")
    private String charmLevel;
    /**
     * city
     */
    @SerializedName("city")
    private String city;
    /**
     * id
     */
    @SerializedName("id")
    private String id;
    /**
     * nickname
     */
    @SerializedName("nickname")
    private String nickname;
    /**
     * sex
     */
    @SerializedName("sex")
    private String sex;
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
     * wealthLevel
     */
    @SerializedName("wealthLevel")
    private String wealthLevel;

    private String applyId;



    private String peerageImage;
    private String colorTone;

    private String nameplateImage;
    private String nameplateName;
    private String labelImage;
    private String wealthImage;
    private String charmImage;


    public String getPeerageImage() {
        return peerageImage;
    }

    public void setPeerageImage(String peerageImage) {
        this.peerageImage = peerageImage;
    }

    public String getColorTone() {
        return colorTone;
    }

    public void setColorTone(String colorTone) {
        this.colorTone = colorTone;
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

    public String getLabelImage() {
        return labelImage;
    }

    public void setLabelImage(String labelImage) {
        this.labelImage = labelImage;
    }

    public String getWealthImage() {
        return wealthImage;
    }

    public void setWealthImage(String wealthImage) {
        this.wealthImage = wealthImage;
    }

    public String getCharmImage() {
        return charmImage;
    }

    public void setCharmImage(String charmImage) {
        this.charmImage = charmImage;
    }

    public String getApplyId() {
        return applyId;
    }

    public void setApplyId(String applyId) {
        this.applyId = applyId;
    }

    public String getAge() {
        return age == null ? "" : age;
    }

    public void setAge(String age) {
        this.age = age == null ? "" : age;
    }

    public String getApplyStatus() {
        return applyStatus == null ? "" : applyStatus;
    }

    public void setApplyStatus(String applyStatus) {
        this.applyStatus = applyStatus == null ? "" : applyStatus;
    }

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }

    public String getBirthday() {
        return birthday == null ? "" : birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday == null ? "" : birthday;
    }

    public String getCharmLevel() {
        return charmLevel == null ? "" : charmLevel;
    }

    public void setCharmLevel(String charmLevel) {
        this.charmLevel = charmLevel == null ? "" : charmLevel;
    }

    public String getCity() {
        return city == null ? "" : city;
    }

    public void setCity(String city) {
        this.city = city == null ? "" : city;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getNickname() {
        return nickname == null ? "" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname == null ? "" : nickname;
    }

    public String getSex() {
        return sex == null ? "" : sex;
    }

    public void setSex(String sex) {
        this.sex = sex == null ? "" : sex;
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

    public String getWealthLevel() {
        return wealthLevel == null ? "" : wealthLevel;
    }

    public void setWealthLevel(String wealthLevel) {
        this.wealthLevel = wealthLevel == null ? "" : wealthLevel;
    }
}
