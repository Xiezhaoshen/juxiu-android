package com.example.family_lib.bean;

import com.google.gson.annotations.SerializedName;

//FamilyUserBean
public class ZhuboListBean {


    /**
     * age
     */
    @SerializedName("age")
    private Integer age;
    /**
     * applyStatus
     */
    @SerializedName("applyStatus")
    private Integer applyStatus;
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
    private Integer charmLevel;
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
     * incomeMonthNum
     */
    @SerializedName("incomeMonthNum")
    private Integer incomeMonthNum;
    /**
     * incomePlaceNum
     */
    @SerializedName("incomePlaceNum")
    private Integer incomePlaceNum;
    /**
     * inviteNum
     */
    @SerializedName("inviteNum")
    private Integer inviteNum;
    /**
     * monthDuration
     */
    @SerializedName("monthDuration")
    private String monthDuration;
    /**
     * nickname
     */
    @SerializedName("nickname")
    private String nickname;
    /**
     * sex
     */
    @SerializedName("sex")
    private Integer sex;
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
    private Integer wealthLevel;


    private int identity;   //	身份（0.用户，1.公会长，2.管理员）

    private String monthIntegralNum;
    private String monthDirectDuration;
    private String inboxMum;

    private String allDiamondNum;

    private String allWithdrawNum;

    private String peerageImage;
    private String colorTone;

    private String nameplateImage;
    private String nameplateName;
    private String labelImage;
    private String wealthImage;
    private String charmImage;

    public String getCharmImage() {
        return charmImage;
    }

    public void setCharmImage(String charmImage) {
        this.charmImage = charmImage;
    }

    public String getWealthImage() {
        return wealthImage;
    }

    public void setWealthImage(String wealthImage) {
        this.wealthImage = wealthImage;
    }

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

    public String getMonthIntegralNum() {
        return monthIntegralNum;
    }

    public void setMonthIntegralNum(String monthIntegralNum) {
        this.monthIntegralNum = monthIntegralNum;
    }

    public String getMonthDirectDuration() {
        return monthDirectDuration;
    }

    public void setMonthDirectDuration(String monthDirectDuration) {
        this.monthDirectDuration = monthDirectDuration;
    }

    public String getInboxMum() {
        return inboxMum;
    }

    public void setInboxMum(String inboxMum) {
        this.inboxMum = inboxMum;
    }

    public String getAllDiamondNum() {
        return allDiamondNum;
    }

    public void setAllDiamondNum(String allDiamondNum) {
        this.allDiamondNum = allDiamondNum;
    }

    public String getAllWithdrawNum() {
        return allWithdrawNum;
    }

    public void setAllWithdrawNum(String allWithdrawNum) {
        this.allWithdrawNum = allWithdrawNum;
    }

    public int getIdentity() {
        return identity;
    }

    public void setIdentity(int identity) {
        this.identity = identity;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getApplyStatus() {
        return applyStatus;
    }

    public void setApplyStatus(Integer applyStatus) {
        this.applyStatus = applyStatus;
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

    public Integer getCharmLevel() {
        return charmLevel;
    }

    public void setCharmLevel(Integer charmLevel) {
        this.charmLevel = charmLevel;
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

    public Integer getIncomeMonthNum() {
        return incomeMonthNum;
    }

    public void setIncomeMonthNum(Integer incomeMonthNum) {
        this.incomeMonthNum = incomeMonthNum;
    }

    public Integer getIncomePlaceNum() {
        return incomePlaceNum;
    }

    public void setIncomePlaceNum(Integer incomePlaceNum) {
        this.incomePlaceNum = incomePlaceNum;
    }

    public Integer getInviteNum() {
        return inviteNum;
    }

    public void setInviteNum(Integer inviteNum) {
        this.inviteNum = inviteNum;
    }

    public String getMonthDuration() {
        return monthDuration == null ? "" : monthDuration;
    }

    public void setMonthDuration(String monthDuration) {
        this.monthDuration = monthDuration == null ? "" : monthDuration;
    }

    public String getNickname() {
        return nickname == null ? "" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname == null ? "" : nickname;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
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

    public Integer getWealthLevel() {
        return wealthLevel;
    }

    public void setWealthLevel(Integer wealthLevel) {
        this.wealthLevel = wealthLevel;
    }
}
