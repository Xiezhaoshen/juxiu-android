package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;



public class ClubPeopleBean {


    /**
     * avatar
     */
    @SerializedName("avatar")
    private String avatar;
    /**
     * consumeLevel
     */
    @SerializedName("consumeLevel")
    private String consumeLevel;
    /**
     * fansGroupId
     */
    @SerializedName("fansGroupId")
    private String fansGroupId;
    /**
     * homeProvince
     */
    @SerializedName("homeProvince")
    private String homeProvince;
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
     * userId
     */
    @SerializedName("userId")
    private String userId;
    private int age;
    private String consumeImage;
    private int sex;
    private int type;

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }

    public String getConsumeLevel() {
        return consumeLevel == null ? "" : consumeLevel;
    }

    public void setConsumeLevel(String consumeLevel) {
        this.consumeLevel = consumeLevel == null ? "" : consumeLevel;
    }

    public String getFansGroupId() {
        return fansGroupId == null ? "" : fansGroupId;
    }

    public void setFansGroupId(String fansGroupId) {
        this.fansGroupId = fansGroupId == null ? "" : fansGroupId;
    }

    public String getHomeProvince() {
        return homeProvince == null ? "" : homeProvince;
    }

    public void setHomeProvince(String homeProvince) {
        this.homeProvince = homeProvince == null ? "" : homeProvince;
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

    public String getUserId() {
        return userId == null ? "" : userId;
    }

    public void setUserId(String userId) {
        this.userId = userId == null ? "" : userId;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getConsumeImage() {
        return consumeImage;
    }

    public void setConsumeImage(String consumeImage) {
        this.consumeImage = consumeImage;
    }
    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }
}
