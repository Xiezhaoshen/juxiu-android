package com.example.family_lib.bean;

import com.google.gson.annotations.SerializedName;

public class FamilyRoomListBean {

    @SerializedName("id")
    private String id;
    @SerializedName("title")
    private String title;
    @SerializedName("image")
    private String image;
    @SerializedName("userAvatar")
    private String userAvatar;
    @SerializedName("userName")
    private String userName;
    @SerializedName("userSex")
    private int userSex;
    @SerializedName("dayIntegralNum")
    private String dayIntegralNum;
    @SerializedName("directTypeIcon")
    private String directTypeIcon;
    @SerializedName("directTypeId")
    private String directTypeId;
    @SerializedName("integralNum")
    private String integralNum;
    @SerializedName("lastMonthIntegralNum")
    private String lastMonthIntegralNum;
    @SerializedName("lastWeekIntegralNum")
    private String lastWeekIntegralNum;
    @SerializedName("monthIntegralNum")
    private String monthIntegralNum;
    @SerializedName("weekIntegralNum")
    private String weekIntegralNum;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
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

    public String getDayIntegralNum() {
        return dayIntegralNum;
    }

    public void setDayIntegralNum(String dayIntegralNum) {
        this.dayIntegralNum = dayIntegralNum;
    }

    public String getDirectTypeIcon() {
        return directTypeIcon;
    }

    public void setDirectTypeIcon(String directTypeIcon) {
        this.directTypeIcon = directTypeIcon;
    }

    public String getDirectTypeId() {
        return directTypeId;
    }

    public void setDirectTypeId(String directTypeId) {
        this.directTypeId = directTypeId;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
    }

    public String getLastMonthIntegralNum() {
        return lastMonthIntegralNum;
    }

    public void setLastMonthIntegralNum(String lastMonthIntegralNum) {
        this.lastMonthIntegralNum = lastMonthIntegralNum;
    }

    public String getLastWeekIntegralNum() {
        return lastWeekIntegralNum;
    }

    public void setLastWeekIntegralNum(String lastWeekIntegralNum) {
        this.lastWeekIntegralNum = lastWeekIntegralNum;
    }

    public String getMonthIntegralNum() {
        return monthIntegralNum;
    }

    public void setMonthIntegralNum(String monthIntegralNum) {
        this.monthIntegralNum = monthIntegralNum;
    }

    public String getWeekIntegralNum() {
        return weekIntegralNum;
    }

    public void setWeekIntegralNum(String weekIntegralNum) {
        this.weekIntegralNum = weekIntegralNum;
    }
}
