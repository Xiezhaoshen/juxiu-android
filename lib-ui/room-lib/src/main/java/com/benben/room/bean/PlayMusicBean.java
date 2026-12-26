package com.benben.room.bean;

import java.util.List;

public class PlayMusicBean {

    private MusicDataDTO musicData;
    private String wheatId;
    private String message_type;
    private List<MusicNumBean> musicNumList;

    public List<MusicNumBean> getMusicNumList() {
        return musicNumList;
    }

    public void setMusicNumList(List<MusicNumBean> musicNumList) {
        this.musicNumList = musicNumList;
    }

    public MusicDataDTO getMusicData() {
        return musicData;
    }

    public void setMusicData(MusicDataDTO musicData) {
        this.musicData = musicData;
    }

    public String getWheatId() {
        return wheatId;
    }

    public void setWheatId(String wheatId) {
        this.wheatId = wheatId;
    }

    public String getMessage_type() {
        return message_type;
    }

    public void setMessage_type(String message_type) {
        this.message_type = message_type;
    }

    public static class MusicDataDTO {
        private String createTime;
        private String directId;
        private String id;
        private String musicCover;
        private String musicId;
        private String musicName;
        private int musicNum;
        private String musicUrl;
        private String playNum;
        private int playStatus;
        private String singer;
        private int sort;
        private String toUserId;
        private String toUserNickname;
        private String toUserAvatar;
        private String userAvatar;
        private String userId;
        private String userNickname;
        private String accompanyUrl;

        public String getToUserNickname() {
            return toUserNickname;
        }

        public void setToUserNickname(String toUserNickname) {
            this.toUserNickname = toUserNickname;
        }

        public String getToUserAvatar() {
            return toUserAvatar;
        }

        public void setToUserAvatar(String toUserAvatar) {
            this.toUserAvatar = toUserAvatar;
        }

        public String getAccompanyUrl() {
            return accompanyUrl;
        }

        public void setAccompanyUrl(String accompanyUrl) {
            this.accompanyUrl = accompanyUrl;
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

        public int getMusicNum() {
            return musicNum;
        }

        public void setMusicNum(int musicNum) {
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
    public static class MusicNumBean {
        private String count;
        private String userId;

        public String getCount() {
            return count;
        }

        public void setCount(String count) {
            this.count = count;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
    }
}
