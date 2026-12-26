package com.benben.room.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class RoomDetailsBean implements Serializable {
    public static final String ROOM_DETAILS_BEAN = "roomDetailsBean";
    private String announcement;
    private String directNotice;
    private String automatic;
    private String backdropImg;
    /** 动效背景 URL（.mp4 / .vap），有值时优先于 backdropImg */
    private String backdropEffects;
    private String directBackdropId;
    private String id;
    private String image;
    private int isAtt;
    private int isBanned;
    private int isScreenBanned;
    private String onlineNum;
    private String popularityNum;
    private String popularityNumStr;
    private String showGiftNum;
    private String showId;
    private String title;
    private String upperMackApplyNum;
    private String userAvatar;
    private List<UserDirectVOListDTO> userDirectVOList;
    private String userId;
    private int userIdentity;
    private String userName;
    private int sex;
    private int directType;
    private int roomType;
    private int userSex;
    private String isSuper;
    private String nowTime;
    private String superEndTime;
    private String superStartTime;
    private String trigonalGameId;
    private int isPat;
    private int stage;//（1-等待邂逅，2-心动连线，3-牵手良缘）
    private String pkId;
    private String pkStatus;
    private boolean isFrontCamera=true;
    private int hourRank;
    private int previewType;
    private String livePullUrl;
    private String livePushUrl;


    public boolean isFrontCamera() {
        return isFrontCamera;
    }

    public void setFrontCamera(boolean frontCamera) {
        isFrontCamera = frontCamera;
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

    public int getStage() {
        return stage;
    }

    public void setStage(int stage) {
        this.stage = stage;
    }

    public int getIsPat() {
        return isPat;
    }

    public void setIsPat(int isPat) {
        this.isPat = isPat;
    }

    public String getTrigonalGameId() {
        return trigonalGameId;
    }

    public void setTrigonalGameId(String trigonalGameId) {
        this.trigonalGameId = trigonalGameId;
    }

    public int getIsScreenBanned() {
        return isScreenBanned;
    }

    public void setIsScreenBanned(int isScreenBanned) {
        this.isScreenBanned = isScreenBanned;
    }

    public String getIsSuper() {
        return isSuper;
    }

    public void setIsSuper(String isSuper) {
        this.isSuper = isSuper;
    }

    public String getNowTime() {
        return nowTime;
    }

    public void setNowTime(String nowTime) {
        this.nowTime = nowTime;
    }

    public String getSuperEndTime() {
        return superEndTime;
    }

    public void setSuperEndTime(String superEndTime) {
        this.superEndTime = superEndTime;
    }

    public String getSuperStartTime() {
        return superStartTime;
    }

    public void setSuperStartTime(String superStartTime) {
        this.superStartTime = superStartTime;
    }

    public String getDirectNotice() {
        return directNotice;
    }

    public void setDirectNotice(String directNotice) {
        this.directNotice = directNotice;
    }

    public int getUserSex() {
        return userSex;
    }

    public void setUserSex(int userSex) {
        this.userSex = userSex;
    }

    public int getDirectType() {
        return directType;
    }

    public void setDirectType(int directType) {
        this.directType = directType;
    }

    public int getRoomType() {
        return roomType;
    }

    public void setRoomType(int roomType) {
        this.roomType = roomType;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public String getAnnouncement() {
        return announcement;
    }

    public void setAnnouncement(String announcement) {
        this.announcement = announcement;
    }

    public String getAutomatic() {
        return automatic;
    }

    public void setAutomatic(String automatic) {
        this.automatic = automatic;
    }

    public String getBackdropImg() {
        return backdropImg;
    }

    public void setBackdropImg(String backdropImg) {
        this.backdropImg = backdropImg;
    }

    public String getBackdropEffects() {
        return backdropEffects;
    }

    public void setBackdropEffects(String backdropEffects) {
        this.backdropEffects = backdropEffects;
    }

    public String getDirectBackdropId() {
        return directBackdropId;
    }

    public void setDirectBackdropId(String directBackdropId) {
        this.directBackdropId = directBackdropId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getIsAtt() {
        return isAtt;
    }

    public void setIsAtt(int isAtt) {
        this.isAtt = isAtt;
    }

    public int getIsBanned() {
        return isBanned;
    }

    public void setIsBanned(int isBanned) {
        this.isBanned = isBanned;
    }

    public String getOnlineNum() {
        return onlineNum;
    }

    public void setOnlineNum(String onlineNum) {
        this.onlineNum = onlineNum;
    }

    public String getPopularityNum() {
        return popularityNum;
    }

    public void setPopularityNum(String popularityNum) {
        this.popularityNum = popularityNum;
    }

    public String getPopularityNumStr() {
        return popularityNumStr;
    }

    public void setPopularityNumStr(String popularityNumStr) {
        this.popularityNumStr = popularityNumStr;
    }

    public String getShowGiftNum() {
        return showGiftNum;
    }

    public void setShowGiftNum(String showGiftNum) {
        this.showGiftNum = showGiftNum;
    }

    public String getShowId() {
        return showId;
    }

    public void setShowId(String showId) {
        this.showId = showId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getHourRank() {
        return hourRank;
    }

    public void setHourRank(int hourRank) {
        this.hourRank = hourRank;
    }

    public int getPreviewType() {
        return previewType;
    }

    public void setPreviewType(int previewType) {
        this.previewType = previewType;
    }

    public String getLivePullUrl() {
        return livePullUrl;
    }

    public void setLivePullUrl(String livePullUrl) {
        this.livePullUrl = livePullUrl;
    }

    public String getLivePushUrl() {
        return livePushUrl;
    }

    public void setLivePushUrl(String livePushUrl) {
        this.livePushUrl = livePushUrl;
    }

    public String getUpperMackApplyNum() {
        return upperMackApplyNum;
    }

    public void setUpperMackApplyNum(String upperMackApplyNum) {
        this.upperMackApplyNum = upperMackApplyNum;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public List<UserDirectVOListDTO> getUserDirectVOList() {
        return userDirectVOList == null ? new ArrayList<>() : userDirectVOList;
    }

    public void setUserDirectVOList(List<UserDirectVOListDTO> userDirectVOList) {
        this.userDirectVOList = userDirectVOList;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getUserIdentity() {
        return userIdentity;
    }

    public void setUserIdentity(int userIdentity) {
        this.userIdentity = userIdentity;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public static class UserDirectVOListDTO implements Serializable {
        private String avatar;
        private String barleyNum;
        private String charmImage;
        private String isBanned;
        private String isBarley;
        private String joinTime;
        private String kingName;
        private String nameplateEffects;
        private String nameplateImage;
        private String nameplateName;
        private String nickname;
        private String peerageImage;
        private String peerageName;
        private int sex;
        private String userId;
        private String userIdentity;
        private String wealthImage;

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public String getBarleyNum() {
            return barleyNum;
        }

        public void setBarleyNum(String barleyNum) {
            this.barleyNum = barleyNum;
        }

        public String getCharmImage() {
            return charmImage;
        }

        public void setCharmImage(String charmImage) {
            this.charmImage = charmImage;
        }

        public String getIsBanned() {
            return isBanned;
        }

        public void setIsBanned(String isBanned) {
            this.isBanned = isBanned;
        }

        public String getIsBarley() {
            return isBarley;
        }

        public void setIsBarley(String isBarley) {
            this.isBarley = isBarley;
        }

        public String getJoinTime() {
            return joinTime;
        }

        public void setJoinTime(String joinTime) {
            this.joinTime = joinTime;
        }

        public String getKingName() {
            return kingName;
        }

        public void setKingName(String kingName) {
            this.kingName = kingName;
        }

        public String getNameplateEffects() {
            return nameplateEffects;
        }

        public void setNameplateEffects(String nameplateEffects) {
            this.nameplateEffects = nameplateEffects;
        }

        public String getNameplateImage() {
            return nameplateImage;
        }

        public void setNameplateImage(String nameplateImage) {
            this.nameplateImage = nameplateImage;
        }

        public String getNameplateName() {
            return nameplateName;
        }

        public void setNameplateName(String nameplateName) {
            this.nameplateName = nameplateName;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getPeerageImage() {
            return peerageImage;
        }

        public void setPeerageImage(String peerageImage) {
            this.peerageImage = peerageImage;
        }

        public String getPeerageName() {
            return peerageName;
        }

        public void setPeerageName(String peerageName) {
            this.peerageName = peerageName;
        }

        public int getSex() {
            return sex;
        }

        public void setSex(int sex) {
            this.sex = sex;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getUserIdentity() {
            return userIdentity;
        }

        public void setUserIdentity(String userIdentity) {
            this.userIdentity = userIdentity;
        }

        public String getWealthImage() {
            return wealthImage;
        }

        public void setWealthImage(String wealthImage) {
            this.wealthImage = wealthImage;
        }
    }
}
