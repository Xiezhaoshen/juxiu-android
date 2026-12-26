package com.benben.widget.giftview;

import java.util.Objects;

/**
 * 礼物连击数据模型
 */
public class GiftComboBean {
    private String userId;
    private String userName;
    private String userAvatar;
    private String giftId;
    private String giftName;
    private String giftImage;
    /** 连击次数（累计礼物数量） */
    private int comboCount;
    /** 本次消息赠送的礼物数量 */
    private int giftNum = 1;
    private long lastGiftTime;
    private String revicedUserName;
    private String revicedUserId;
    /** 1 = 神秘人 */
    private int isMystery;

    public String getRevicedUserId() {
        return revicedUserId;
    }

    public void setRevicedUserId(String revicedUserId) {
        this.revicedUserId = revicedUserId;
    }

    public String getRevicedUserName() {
        return revicedUserName;
    }

    public void setRevicedUserName(String revicedUserName) {
        this.revicedUserName = revicedUserName;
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

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getGiftId() {
        return giftId;
    }

    public void setGiftId(String giftId) {
        this.giftId = giftId;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }

    public String getGiftImage() {
        return giftImage;
    }

    public void setGiftImage(String giftImage) {
        this.giftImage = giftImage;
    }

    public int getComboCount() {
        return comboCount;
    }

    public void setComboCount(int comboCount) {
        this.comboCount = comboCount;
    }

    public int getGiftNum() {
        return giftNum;
    }

    public void setGiftNum(int giftNum) {
        this.giftNum = giftNum;
    }

    public long getLastGiftTime() {
        return lastGiftTime;
    }

    public void setLastGiftTime(long lastGiftTime) {
        this.lastGiftTime = lastGiftTime;
    }

    public int getIsMystery() {
        return isMystery;
    }

    public void setIsMystery(int isMystery) {
        this.isMystery = isMystery;
    }

    /**
     * 是否与另一个记录属于同一连击分组（送礼人 + 礼物 + 接收人）
     */
    public boolean isSameComboGroup(GiftComboBean other) {
        if (other == null) return false;
        return Objects.equals(userId, other.userId)
                && Objects.equals(giftId, other.giftId)
                && Objects.equals(revicedUserId, other.revicedUserId);
    }

    public void incrementComboCount() {
        incrementComboCount(1);
    }

    public void incrementComboCount(int delta) {
        this.comboCount += delta;
        this.lastGiftTime = System.currentTimeMillis();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        GiftComboBean that = (GiftComboBean) obj;
        return Objects.equals(userId, that.userId)
                && Objects.equals(giftId, that.giftId)
                && Objects.equals(revicedUserId, that.revicedUserId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, giftId, revicedUserId);
    }
}
