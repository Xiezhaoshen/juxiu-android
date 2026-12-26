package com.benben.frame.dynamic.bean;

import com.google.gson.annotations.SerializedName;

public class DynamicDetailsBean {

    private int age;
    @SerializedName("userAvatar")
    private String avatar;
    private String characterTag;
    private String characterTagName;
    @SerializedName("discussNum")
    private int commentNum;
    private String discussNumStr;
    private String content;
    private String createTime;
    private String createDate;
    private String createTimeStr;
    @SerializedName("isPraise")
    private int existLike;
    private int followers;
    @SerializedName("isAtt")
    private int whetherFollow;
    @SerializedName("detailedAddress")
    private String homeCity;
    private String id;
    private String commentId;
    private String images;
    private String juli;
    @SerializedName("praiseNum")
    private int likeNum;
    @SerializedName("nickname")
    private String nickName;
    private int readNum;
    private int realNameStatus;
    private int sex;
    private int shareNum;
    private int type;
    private String userId;
    @SerializedName("video")
    private String videoUrl;


    private int isPosition;

    private String directId;

    private String cityName;

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public String getDiscussNumStr() {
        return discussNumStr;
    }

    public void setDiscussNumStr(String discussNumStr) {
        this.discussNumStr = discussNumStr;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public int getIsPosition() {
        return isPosition;
    }

    public void setIsPosition(int isPosition) {
        this.isPosition = isPosition;
    }

    public String getCommentId() {
        return commentId == null ? "" : commentId;
    }

    public void setCommentId(String commentId) {
        this.commentId = commentId == null ? "" : commentId;
    }

    public int getWhetherFollow() {
        return whetherFollow;
    }

    public void setWhetherFollow(int whetherFollow) {
        this.whetherFollow = whetherFollow;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getCharacterTag() {
        return characterTag;
    }

    public void setCharacterTag(String characterTag) {
        this.characterTag = characterTag;
    }

    public String getCharacterTagName() {
        return characterTagName;
    }

    public void setCharacterTagName(String characterTagName) {
        this.characterTagName = characterTagName;
    }

    public int getCommentNum() {
        return commentNum;
    }

    public void setCommentNum(int commentNum) {
        this.commentNum = commentNum;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getCreateTimeStr() {
        return createTimeStr;
    }

    public void setCreateTimeStr(String createTimeStr) {
        this.createTimeStr = createTimeStr;
    }

    public int getExistLike() {
        return existLike;
    }

    public void setExistLike(int existLike) {
        this.existLike = existLike;
    }

    public int getFollowers() {
        return followers;
    }

    public void setFollowers(int followers) {
        this.followers = followers;
    }

    public String getHomeCity() {
        return homeCity;
    }

    public void setHomeCity(String homeCity) {
        this.homeCity = homeCity;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getImgs() {
        return images;
    }

    public void setImgs(String imgs) {
        this.images = imgs;
    }

    public String getJuli() {
        return juli;
    }

    public void setJuli(String juli) {
        this.juli = juli;
    }

    public int getLikeNum() {
        return likeNum;
    }

    public void setLikeNum(int likeNum) {
        this.likeNum = likeNum;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public int getReadNum() {
        return readNum;
    }

    public void setReadNum(int readNum) {
        this.readNum = readNum;
    }

    public int getRealNameStatus() {
        return realNameStatus;
    }

    public void setRealNameStatus(int realNameStatus) {
        this.realNameStatus = realNameStatus;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public int getShareNum() {
        return shareNum;
    }

    public void setShareNum(int shareNum) {
        this.shareNum = shareNum;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }
}
