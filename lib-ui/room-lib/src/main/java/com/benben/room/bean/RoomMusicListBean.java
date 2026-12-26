package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class RoomMusicListBean {
    private String id;
    private String userId;
    private String musicName;
    private String musicUrl;
    private String singer;
    private String musicNum;
    private String musicCover;
    private int isPlay;
    private int sort;
    private String createTime;
    private String playTime;
    private int delFlag;
    @SerializedName("musicId")
    private String musicId;
    @SerializedName("playStatus")
    private int playStatus;
    @SerializedName("directId")
    private String directId;
    @SerializedName("directUserId")
    private String directUserId;

    public boolean isPlaying() {
        return playStatus==1;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getMusicName() {
        return musicName;
    }

    public void setMusicName(String musicName) {
        this.musicName = musicName;
    }

    public String getMusicUrl() {
        return musicUrl;
    }

    public void setMusicUrl(String musicUrl) {
        this.musicUrl = musicUrl;
    }

    public String getSinger() {
        return singer;
    }

    public void setSinger(String singer) {
        this.singer = singer;
    }

    public String getMusicNum() {
        return musicNum;
    }

    public void setMusicNum(String musicNum) {
        this.musicNum = musicNum;
    }

    public String getMusicCover() {
        return musicCover;
    }

    public void setMusicCover(String musicCover) {
        this.musicCover = musicCover;
    }

    public int getIsPlay() {
        return isPlay;
    }

    public void setIsPlay(int isPlay) {
        this.isPlay = isPlay;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getPlayTime() {
        return playTime;
    }

    public void setPlayTime(String playTime) {
        this.playTime = playTime;
    }

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }

    public String getMusicId() {
        return musicId;
    }

    public void setMusicId(String musicId) {
        this.musicId = musicId;
    }

    public int getPlayStatus() {
        return playStatus;
    }

    public void setPlayStatus(int playStatus) {
        this.playStatus = playStatus;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public String getDirectUserId() {
        return directUserId;
    }

    public void setDirectUserId(String directUserId) {
        this.directUserId = directUserId;
    }
}
