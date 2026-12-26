package com.benben.room.bean;

import java.util.List;

public class RoomResultDetails {

    private String avatar;
    private String createTime;
    private int directStatus;
    private String duration;
    private List<GiftContributionVOListDTO> giftContributionVOList;
    private String gold;
    private String newFans;
    private String nickname;
    private String onlineNumber;
    private String userId;

    public String getFormattedDuration() {
        try {
            int totalSeconds = Integer.parseInt(duration);
            int hours = totalSeconds / 3600;
            int minutes = (totalSeconds % 3600) / 60;
            int seconds = totalSeconds % 60;

            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        } catch (NumberFormatException e) {
            return "00:00:00"; // 异常处理返回默认值
        }
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public int getDirectStatus() {
        return directStatus;
    }

    public void setDirectStatus(int directStatus) {
        this.directStatus = directStatus;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public List<GiftContributionVOListDTO> getGiftContributionVOList() {
        return giftContributionVOList;
    }

    public void setGiftContributionVOList(List<GiftContributionVOListDTO> giftContributionVOList) {
        this.giftContributionVOList = giftContributionVOList;
    }

    public String getGold() {
        return gold;
    }

    public void setGold(String gold) {
        this.gold = gold;
    }

    public String getNewFans() {
        return newFans;
    }

    public void setNewFans(String newFans) {
        this.newFans = newFans;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getOnlineNumber() {
        return onlineNumber;
    }

    public void setOnlineNumber(String onlineNumber) {
        this.onlineNumber = onlineNumber;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public static class GiftContributionVOListDTO {
        private String avatar;
        private String gold;
        private String nickName;
        private int sex;
        private String userId;

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public String getGold() {
            return gold;
        }

        public void setGold(String gold) {
            this.gold = gold;
        }

        public String getNickName() {
            return nickName;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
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
    }
}
