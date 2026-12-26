package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

 
public class HomeLivePeopleBean {


    /**
     * announcement
     */
    @SerializedName("announcement")
    private String announcement;
    private String directTypeName;
    private String userName;
    private String age;
    private String province;
    /**
     * directTypeId
     */
    @SerializedName("directTypeId")
    private String directTypeId;
    /**
     * goldNum
     */
    @SerializedName("goldNum")
    private String goldNum;
    /**
     * headsImages
     */
    @SerializedName("headsImages")
    private String headsImages;
    /**
     * hotNum
     */
    @SerializedName("hotNum")
    private String hotNum;
    /**
     * id
     */
    @SerializedName("id")
    private String id;
    /**
     * image
     */
    @SerializedName("image")
    private String image;

    /**
     * avatar
     */
    @SerializedName("avatar")
    private String avatar;

    /**
     * isPassword
     */
    @SerializedName("isPassword")
    private String isPassword;
    /**
     * juli
     */
    @SerializedName("juli")
    private String juli;
    /**
     * likeNum
     */
    @SerializedName("likeNum")
    private String likeNum;
    /**
     * onlineNumber
     */
    @SerializedName("onlineNumber")
    private String onlineNumber;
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
     * title
     */
    @SerializedName("title")
    private String title;
    /**
     * wheatUserList
     */
    @SerializedName("wheatUserList")
    private List<WheatUserList> wheatUserList;
    /**
     * createTime
     */
    @SerializedName("createTime")
    private String createTime;


    /**
     * WheatUserListDTO
     */

    public static class WheatUserList  {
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
         * id
         */
        @SerializedName("id")
        private String id;
        /**
         * nickname
         */
        @SerializedName("nickname")
        private String nickname;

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
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getAge() {
        return age == null ? "" : age;
    }

    public void setAge(String age) {
        this.age = age == null ? "" : age;
    }

    public String getProvince() {
        return province == null ? "" : province;
    }

    public void setProvince(String province) {
        this.province = province == null ? "" : province;
    }

    public String getUserName() {
        return userName == null ? "" : userName;
    }

    public void setUserName(String userName) {
        this.userName = userName == null ? "" : userName;
    }

    public String getDirectTypeName() {
        return directTypeName == null ? "" : directTypeName;
    }

    public void setDirectTypeName(String directTypeName) {
        this.directTypeName = directTypeName == null ? "" : directTypeName;
    }

    public String getAnnouncement() {
        return announcement == null ? "" : announcement;
    }

    public void setAnnouncement(String announcement) {
        this.announcement = announcement == null ? "" : announcement;
    }

    public String getDirectTypeId() {
        return directTypeId == null ? "" : directTypeId;
    }

    public void setDirectTypeId(String directTypeId) {
        this.directTypeId = directTypeId == null ? "" : directTypeId;
    }

    public String getGoldNum() {
        return goldNum == null ? "" : goldNum;
    }

    public void setGoldNum(String goldNum) {
        this.goldNum = goldNum == null ? "" : goldNum;
    }

    public String getHeadsImages() {
        return headsImages == null ? "" : headsImages;
    }

    public void setHeadsImages(String headsImages) {
        this.headsImages = headsImages == null ? "" : headsImages;
    }

    public String getHotNum() {
        return hotNum == null ? "" : hotNum;
    }

    public void setHotNum(String hotNum) {
        this.hotNum = hotNum == null ? "" : hotNum;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getImage() {
        return image == null ? "" : image;
    }

    public void setImage(String image) {
        this.image = image == null ? "" : image;
    }

    public String getIsPassword() {
        return isPassword == null ? "" : isPassword;
    }

    public void setIsPassword(String isPassword) {
        this.isPassword = isPassword == null ? "" : isPassword;
    }

    public String getJuli() {
        return juli == null ? "" : juli;
    }

    public void setJuli(String juli) {
        this.juli = juli == null ? "" : juli;
    }

    public String getLikeNum() {
        return likeNum == null ? "" : likeNum;
    }

    public void setLikeNum(String likeNum) {
        this.likeNum = likeNum == null ? "" : likeNum;
    }

    public String getOnlineNumber() {
        return onlineNumber == null ? "" : onlineNumber;
    }

    public void setOnlineNumber(String onlineNumber) {
        this.onlineNumber = onlineNumber == null ? "" : onlineNumber;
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

    public String getTitle() {
        return title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public List<WheatUserList> getWheatUserList() {
        if (wheatUserList == null) {
            return new ArrayList<>();
        }
        return wheatUserList;
    }

    public void setWheatUserList(List<WheatUserList> wheatUserList) {
        this.wheatUserList = wheatUserList;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }
}
