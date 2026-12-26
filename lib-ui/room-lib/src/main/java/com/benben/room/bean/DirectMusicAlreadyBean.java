package com.benben.room.bean;

import java.util.List;

public class DirectMusicAlreadyBean {

    private PlayMusicDTO playMusic;
    private List<WaitMusicListDTO> waitMusicList;

    public PlayMusicDTO getPlayMusic() {
        return playMusic;
    }

    public void setPlayMusic(PlayMusicDTO playMusic) {
        this.playMusic = playMusic;
    }

    public List<WaitMusicListDTO> getWaitMusicList() {
        return waitMusicList;
    }

    public void setWaitMusicList(List<WaitMusicListDTO> waitMusicList) {
        this.waitMusicList = waitMusicList;
    }

    public static class PlayMusicDTO {
        private String createTime;
        private String directId;
        private String id;
        private String musicCover;
        private String musicId;
        private String musicName;
        private String musicNum;
        private String musicUrl;
        private String playNum;
        private int playStatus;
        private String singer;
        private int sort;
        private String toUserId;
        private String toUserName;
        private String userAvatar;
        private String userId;
        private String userNickname;

        public String getToUserName() {
            return toUserName;
        }

        public void setToUserName(String toUserName) {
            this.toUserName = toUserName;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getDirectId() {
            return directId;
        }

        public void setDirectId(String directId) {
            this.directId = directId;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getMusicCover() {
            return musicCover;
        }

        public void setMusicCover(String musicCover) {
            this.musicCover = musicCover;
        }

        public String getMusicId() {
            return musicId;
        }

        public void setMusicId(String musicId) {
            this.musicId = musicId;
        }

        public String getMusicName() {
            return musicName;
        }

        public void setMusicName(String musicName) {
            this.musicName = musicName;
        }

        public String getMusicNum() {
            return musicNum;
        }

        public void setMusicNum(String musicNum) {
            this.musicNum = musicNum;
        }

        public String getMusicUrl() {
            return musicUrl;
        }

        public void setMusicUrl(String musicUrl) {
            this.musicUrl = musicUrl;
        }

        public String getPlayNum() {
            return playNum;
        }

        public void setPlayNum(String playNum) {
            this.playNum = playNum;
        }

        public int getPlayStatus() {
            return playStatus;
        }

        public void setPlayStatus(int playStatus) {
            this.playStatus = playStatus;
        }

        public String getSinger() {
            return singer;
        }

        public void setSinger(String singer) {
            this.singer = singer;
        }

        public int getSort() {
            return sort;
        }

        public void setSort(int sort) {
            this.sort = sort;
        }

        public String getToUserId() {
            return toUserId;
        }

        public void setToUserId(String toUserId) {
            this.toUserId = toUserId;
        }

        public String getUserAvatar() {
            return userAvatar;
        }

        public void setUserAvatar(String userAvatar) {
            this.userAvatar = userAvatar;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getUserNickname() {
            return userNickname;
        }

        public void setUserNickname(String userNickname) {
            this.userNickname = userNickname;
        }
    }

    public static class WaitMusicListDTO {
        private String createTime;
        private String directId;
        private String id;
        private String musicCover;
        private String musicId;
        private String musicName;
        private String musicNum;
        private String musicUrl;
        private String playNum;
        private int playStatus;
        private String singer;
        private int sort;
        private String toUserId;
        private String userAvatar;
        private String userId;
        private String userNickname;
        private String toUserName;
        private String toUserAvatar;

        public String getToUserAvatar() {
            return toUserAvatar;
        }

        public void setToUserAvatar(String toUserAvatar) {
            this.toUserAvatar = toUserAvatar;
        }

        public void setToUserName(String toUserName) {
            this.toUserName = toUserName;
        }
        public String getToUserName() {
            return toUserName;
        }
        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getDirectId() {
            return directId;
        }

        public void setDirectId(String directId) {
            this.directId = directId;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getMusicCover() {
            return musicCover;
        }

        public void setMusicCover(String musicCover) {
            this.musicCover = musicCover;
        }

        public String getMusicId() {
            return musicId;
        }

        public void setMusicId(String musicId) {
            this.musicId = musicId;
        }

        public String getMusicName() {
            return musicName;
        }

        public void setMusicName(String musicName) {
            this.musicName = musicName;
        }

        public String getMusicNum() {
            return musicNum;
        }

        public void setMusicNum(String musicNum) {
            this.musicNum = musicNum;
        }

        public String getMusicUrl() {
            return musicUrl;
        }

        public void setMusicUrl(String musicUrl) {
            this.musicUrl = musicUrl;
        }

        public String getPlayNum() {
            return playNum;
        }

        public void setPlayNum(String playNum) {
            this.playNum = playNum;
        }

        public int getPlayStatus() {
            return playStatus;
        }

        public void setPlayStatus(int playStatus) {
            this.playStatus = playStatus;
        }

        public String getSinger() {
            return singer;
        }

        public void setSinger(String singer) {
            this.singer = singer;
        }

        public int getSort() {
            return sort;
        }

        public void setSort(int sort) {
            this.sort = sort;
        }

        public String getToUserId() {
            return toUserId;
        }

        public void setToUserId(String toUserId) {
            this.toUserId = toUserId;
        }

        public String getUserAvatar() {
            return userAvatar;
        }

        public void setUserAvatar(String userAvatar) {
            this.userAvatar = userAvatar;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getUserNickname() {
            return userNickname;
        }

        public void setUserNickname(String userNickname) {
            this.userNickname = userNickname;
        }
    }
}
