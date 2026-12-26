package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class RoomRankingBean {

    private String integralNum;
    @SerializedName("userRank")
    private int rank;
    private List<RankListDTO> rankList;
    private List<RankListDTO> lastRankList;
    private String userAvatar;
    private String userId;
    private String userName;

    public List<RankListDTO> getLastRankList() {
        return lastRankList;
    }

    public void setLastRankList(List<RankListDTO> lastRankList) {
        this.lastRankList = lastRankList;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public List<RankListDTO> getRankList() {
        return rankList;
    }

    public void setRankList(List<RankListDTO> rankList) {
        this.rankList = rankList;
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

    public static class RankListDTO {
        private int age;
        private String avatar;
        private String birthday;
        private String cid;
        private String createBy;
        private String createTime;
        private int delFlag;
        private String id;
        private String inviteCode;
        private int isFirstSex;
        private int isOnline;
        private int isPretty;
        private String mobile;
        private String mobileEncrypt;
        private String nickname;
        private String password;
        private String registerClient;
        private String salt;
        private int sex;
        private String showId;
        private String shutTime;
        private int shutType;
        private String signature;
        private String updateBy;
        private String updateTime;
        private int isLast;
        @SerializedName("userRank")
        private int rank;
        private String rankIntegralNum;
        private String gapIntegralNum;
        private String charmId;
        private String charmImage;
        private String wealthId;
        private String wealthImage;
        private String colorTone;
        private String peerageId;
        private String peerageImage;
        private String kingName;

        public String getKingName() {
            return kingName;
        }

        public void setKingName(String kingName) {
            this.kingName = kingName;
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

        public String getBirthday() {
            return birthday;
        }

        public void setBirthday(String birthday) {
            this.birthday = birthday;
        }

        public String getCid() {
            return cid;
        }

        public void setCid(String cid) {
            this.cid = cid;
        }

        public String getCreateBy() {
            return createBy;
        }

        public void setCreateBy(String createBy) {
            this.createBy = createBy;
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

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getInviteCode() {
            return inviteCode;
        }

        public void setInviteCode(String inviteCode) {
            this.inviteCode = inviteCode;
        }

        public int getIsFirstSex() {
            return isFirstSex;
        }

        public void setIsFirstSex(int isFirstSex) {
            this.isFirstSex = isFirstSex;
        }

        public int getIsOnline() {
            return isOnline;
        }

        public void setIsOnline(int isOnline) {
            this.isOnline = isOnline;
        }

        public int getIsPretty() {
            return isPretty;
        }

        public void setIsPretty(int isPretty) {
            this.isPretty = isPretty;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getMobileEncrypt() {
            return mobileEncrypt;
        }

        public void setMobileEncrypt(String mobileEncrypt) {
            this.mobileEncrypt = mobileEncrypt;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getRegisterClient() {
            return registerClient;
        }

        public void setRegisterClient(String registerClient) {
            this.registerClient = registerClient;
        }

        public String getSalt() {
            return salt;
        }

        public void setSalt(String salt) {
            this.salt = salt;
        }

        public int getSex() {
            return sex;
        }

        public void setSex(int sex) {
            this.sex = sex;
        }

        public String getShowId() {
            return showId;
        }

        public void setShowId(String showId) {
            this.showId = showId;
        }

        public String getShutTime() {
            return shutTime;
        }

        public void setShutTime(String shutTime) {
            this.shutTime = shutTime;
        }

        public int getShutType() {
            return shutType;
        }

        public void setShutType(int shutType) {
            this.shutType = shutType;
        }

        public String getSignature() {
            return signature;
        }

        public void setSignature(String signature) {
            this.signature = signature;
        }

        public String getUpdateBy() {
            return updateBy;
        }

        public void setUpdateBy(String updateBy) {
            this.updateBy = updateBy;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public int getIsLast() {
            return isLast;
        }

        public void setIsLast(int isLast) {
            this.isLast = isLast;
        }

        public int getRank() {
            return rank;
        }

        public void setRank(int rank) {
            this.rank = rank;
        }

        public String getRankIntegralNum() {
            return rankIntegralNum;
        }

        public void setRankIntegralNum(String rankIntegralNum) {
            this.rankIntegralNum = rankIntegralNum;
        }

        public String getGapIntegralNum() {
            return gapIntegralNum;
        }

        public void setGapIntegralNum(String gapIntegralNum) {
            this.gapIntegralNum = gapIntegralNum;
        }

        public String getCharmId() {
            return charmId;
        }

        public void setCharmId(String charmId) {
            this.charmId = charmId;
        }

        public String getCharmImage() {
            return charmImage;
        }

        public void setCharmImage(String charmImage) {
            this.charmImage = charmImage;
        }

        public String getWealthId() {
            return wealthId;
        }

        public void setWealthId(String wealthId) {
            this.wealthId = wealthId;
        }

        public String getWealthImage() {
            return wealthImage;
        }

        public void setWealthImage(String wealthImage) {
            this.wealthImage = wealthImage;
        }

        public String getColorTone() {
            return colorTone;
        }

        public void setColorTone(String colorTone) {
            this.colorTone = colorTone;
        }

        public String getPeerageId() {
            return peerageId;
        }

        public void setPeerageId(String peerageId) {
            this.peerageId = peerageId;
        }

        public String getPeerageImage() {
            return peerageImage;
        }

        public void setPeerageImage(String peerageImage) {
            this.peerageImage = peerageImage;
        }
    }
}
