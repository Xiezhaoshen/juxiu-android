package com.benben.room.bean;

public class LeaderBoardsBean {

    private String avatar;
    private String id;
    private int    sex;
    private int    level;
    private String nickname;
    private String name;
    private String num;
    private int    type;
    private String cityName;
    private int    age;
    private String signature;
    private String consumeImage;
    private String isBoundMysterious = "0";//是否是神秘人 1是，0否

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIsBoundMysterious() {
        return isBoundMysterious;
    }

    public void setIsBoundMysterious(String isBoundMysterious) {
        this.isBoundMysterious = isBoundMysterious;
    }

    public String getConsumeImage() {
        return consumeImage;
    }

    public void setConsumeImage(String consumeImage) {
        this.consumeImage = consumeImage;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getNickname() {
        return "1".equals(isBoundMysterious) ? "神秘人" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
