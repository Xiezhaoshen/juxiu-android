package com.benben.bean;

import java.util.List;

public class RoomPkSeatBean {

    private String createTime;
    private int delFlag;
    private String directId;
    private int giftValue;
    private String id;
    private int isMagnify;
    private String pkId;
    private String pkStatus;
    private String positionId;
    private int teamSign;
    private String updateTime;
    private String userAvatar;
    private String userId;
    private String userName;
    private List<DirectGiftContributorVOList> directGiftContributorVOList;
    private String pkWinId;
    private String totalNum;
    private String totalGiftValue;
    private String microphone;

    public String getMicrophone() {
        return microphone;
    }

    public void setMicrophone(String microphone) {
        this.microphone = microphone;
    }

    public String getTotalGiftValue() {
        return totalGiftValue;
    }

    public void setTotalGiftValue(String totalGiftValue) {
        this.totalGiftValue = totalGiftValue;
    }

    public String getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(String totalNum) {
        this.totalNum = totalNum;
    }

    public String getPkWinId() {
        return pkWinId;
    }

    public void setPkWinId(String pkWinId) {
        this.pkWinId = pkWinId;
    }

    public List<DirectGiftContributorVOList> getDirectGiftContributorVOList() {
        return directGiftContributorVOList;
    }

    public void setDirectGiftContributorVOList(List<DirectGiftContributorVOList> directGiftContributorVOList) {
        this.directGiftContributorVOList = directGiftContributorVOList;
    }

    public class  DirectGiftContributorVOList{
        private String age;
        private String avatar;
        private String nickname;
        private int rank;
        private int sex;
        private String totalNum;
        private String userId;
        private String isBoundMysterious;

        public String getIsBoundMysterious() {
            return isBoundMysterious;
        }

        public void setIsBoundMysterious(String isBoundMysterious) {
            this.isBoundMysterious = isBoundMysterious;
        }

        public String getAge() {
            return age;
        }

        public void setAge(String age) {
            this.age = age;
        }

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public int getRank() {
            return rank;
        }

        public void setRank(int rank) {
            this.rank = rank;
        }

        public int getSex() {
            return sex;
        }

        public void setSex(int sex) {
            this.sex = sex;
        }

        public String getTotalNum() {
            return totalNum;
        }

        public void setTotalNum(String totalNum) {
            this.totalNum = totalNum;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public int getGiftValue() {
        return giftValue;
    }

    public void setGiftValue(int giftValue) {
        this.giftValue = giftValue;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getIsMagnify() {
        return isMagnify;
    }

    public void setIsMagnify(int isMagnify) {
        this.isMagnify = isMagnify;
    }

    public String getPkId() {
        return pkId;
    }

    public void setPkId(String pkId) {
        this.pkId = pkId;
    }

    public String getPkStatus() {
        return pkStatus;
    }

    public void setPkStatus(String pkStatus) {
        this.pkStatus = pkStatus;
    }

    public String getPositionId() {
        return positionId;
    }

    public void setPositionId(String positionId) {
        this.positionId = positionId;
    }

    public int getTeamSign() {
        return teamSign;
    }

    public void setTeamSign(int teamSign) {
        this.teamSign = teamSign;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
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

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
