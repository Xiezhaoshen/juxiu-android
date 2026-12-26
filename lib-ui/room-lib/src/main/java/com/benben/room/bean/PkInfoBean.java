package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class PkInfoBean {

    @SerializedName("blueTeamValue")
    private String blueTeamValue;
    @SerializedName("countDown")
    private long countDown;
    @SerializedName("directPkUserList")
    private List<DirectPkUserListDTO> directPkUserList;
    @SerializedName("pkId")
    private String pkId;
    @SerializedName("pkResult")
    private int pkResult = -1;
    @SerializedName("pkStatus")
    private int pkStatus;
    @SerializedName("redTeamValue")
    private String redTeamValue;
    @SerializedName("pkType")
    private int pkType;
    @SerializedName("directId")
    private String directId;
    private List<PkSendUser> redSendUser;
    private List<PkSendUser> blueSendUser;

    public List<PkSendUser> getRedSendUser() {
        return redSendUser;
    }

    public void setRedSendUser(List<PkSendUser> redSendUser) {
        this.redSendUser = redSendUser;
    }

    public List<PkSendUser> getBlueSendUser() {
        return blueSendUser;
    }

    public void setBlueSendUser(List<PkSendUser> blueSendUser) {
        this.blueSendUser = blueSendUser;
    }

    public long tick() {
        if (countDown > 0) {
            countDown -= 1; // 减1秒
        }
        return countDown;
    }

    public String getBlueTeamValue() {
        return blueTeamValue;
    }

    public void setBlueTeamValue(String blueTeamValue) {
        this.blueTeamValue = blueTeamValue;
    }

    public long getCountDown() {
        return countDown;
    }

    public void setCountDown(long countDown) {
        this.countDown = countDown;
    }

    public List<DirectPkUserListDTO> getDirectPkUserList() {
        return directPkUserList;
    }

    public void setDirectPkUserList(List<DirectPkUserListDTO> directPkUserList) {
        this.directPkUserList = directPkUserList;
    }

    public String getPkId() {
        return pkId;
    }

    public void setPkId(String pkId) {
        this.pkId = pkId;
    }

    public int getPkResult() {
        return pkResult;
    }

    public void setPkResult(int pkResult) {
        this.pkResult = pkResult;
    }

    public int getPkStatus() {
        return pkStatus;
    }

    public void setPkStatus(int pkStatus) {
        this.pkStatus = pkStatus;
    }

    public String getRedTeamValue() {
        return redTeamValue;
    }

    public void setRedTeamValue(String redTeamValue) {
        this.redTeamValue = redTeamValue;
    }

    public int getPkType() {
        return pkType;
    }

    public void setPkType(int pkType) {
        this.pkType = pkType;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public static class DirectPkUserListDTO {
        @SerializedName("id")
        private String id;
        @SerializedName("pkId")
        private String pkId;
        @SerializedName("userId")
        private String userId;
        @SerializedName("directId")
        private String directId;
        @SerializedName("userAvatar")
        private String userAvatar;
        @SerializedName("userName")
        private String userName;
        @SerializedName("positionId")
        private String positionId;
        @SerializedName("teamSign")
        private int teamSign;
        @SerializedName("giftValue")
        private String giftValue;
        @SerializedName("pkStatus")
        private int pkStatus;
        @SerializedName("isMagnify")
        private int isMagnify;
        @SerializedName("createTime")
        private String createTime;
        @SerializedName("updateTime")
        private String updateTime;
        @SerializedName("delFlag")
        private int delFlag;
        private String integralNum;

        public String getIntegralNum() {
            return integralNum;
        }

        public void setIntegralNum(String integralNum) {
            this.integralNum = integralNum;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getPkId() {
            return pkId;
        }

        public void setPkId(String pkId) {
            this.pkId = pkId;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getDirectId() {
            return directId;
        }

        public void setDirectId(String directId) {
            this.directId = directId;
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

        public String getGiftValue() {
            return giftValue;
        }

        public void setGiftValue(String giftValue) {
            this.giftValue = giftValue;
        }

        public int getPkStatus() {
            return pkStatus;
        }

        public void setPkStatus(int pkStatus) {
            this.pkStatus = pkStatus;
        }

        public int getIsMagnify() {
            return isMagnify;
        }

        public void setIsMagnify(int isMagnify) {
            this.isMagnify = isMagnify;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public int getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }
    }

    public static class PkSendUser {

        @SerializedName("age")
        private int age;
        @SerializedName("avatar")
        private String avatar;
        @SerializedName("birthday")
        private String birthday;
        @SerializedName("cid")
        private String cid;
        @SerializedName("createBy")
        private String createBy;
        @SerializedName("createTime")
        private String createTime;
        @SerializedName("delFlag")
        private int delFlag;
        @SerializedName("id")
        private String id;
        @SerializedName("inviteCode")
        private String inviteCode;
        @SerializedName("isFirstSex")
        private int isFirstSex;
        @SerializedName("isOnline")
        private int isOnline;
        @SerializedName("isPretty")
        private int isPretty;
        @SerializedName("isShutChat")
        private int isShutChat;
        @SerializedName("isShutLive")
        private int isShutLive;
        @SerializedName("isShutScreen")
        private int isShutScreen;
        @SerializedName("isShutWheat")
        private int isShutWheat;
        @SerializedName("mobile")
        private String mobile;
        @SerializedName("mobileEncrypt")
        private String mobileEncrypt;
        @SerializedName("nickname")
        private String nickname;
        @SerializedName("password")
        private String password;
        @SerializedName("registerClient")
        private String registerClient;
        @SerializedName("salt")
        private String salt;
        @SerializedName("sex")
        private int sex;
        @SerializedName("showId")
        private String showId;
        @SerializedName("shutChatTime")
        private String shutChatTime;
        @SerializedName("shutLiveTime")
        private String shutLiveTime;
        @SerializedName("shutScreenTime")
        private String shutScreenTime;
        @SerializedName("shutTime")
        private String shutTime;
        @SerializedName("shutType")
        private int shutType;
        @SerializedName("shutWheatTime")
        private String shutWheatTime;
        @SerializedName("signature")
        private String signature;
        @SerializedName("updateBy")
        private String updateBy;
        @SerializedName("updateTime")
        private String updateTime;
        private String integralNum;

        public String getIntegralNum() {
            return integralNum;
        }

        public void setIntegralNum(String integralNum) {
            this.integralNum = integralNum;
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

        public int getIsShutChat() {
            return isShutChat;
        }

        public void setIsShutChat(int isShutChat) {
            this.isShutChat = isShutChat;
        }

        public int getIsShutLive() {
            return isShutLive;
        }

        public void setIsShutLive(int isShutLive) {
            this.isShutLive = isShutLive;
        }

        public int getIsShutScreen() {
            return isShutScreen;
        }

        public void setIsShutScreen(int isShutScreen) {
            this.isShutScreen = isShutScreen;
        }

        public int getIsShutWheat() {
            return isShutWheat;
        }

        public void setIsShutWheat(int isShutWheat) {
            this.isShutWheat = isShutWheat;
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

        public String getShutChatTime() {
            return shutChatTime;
        }

        public void setShutChatTime(String shutChatTime) {
            this.shutChatTime = shutChatTime;
        }

        public String getShutLiveTime() {
            return shutLiveTime;
        }

        public void setShutLiveTime(String shutLiveTime) {
            this.shutLiveTime = shutLiveTime;
        }

        public String getShutScreenTime() {
            return shutScreenTime;
        }

        public void setShutScreenTime(String shutScreenTime) {
            this.shutScreenTime = shutScreenTime;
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

        public String getShutWheatTime() {
            return shutWheatTime;
        }

        public void setShutWheatTime(String shutWheatTime) {
            this.shutWheatTime = shutWheatTime;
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
    }
}
