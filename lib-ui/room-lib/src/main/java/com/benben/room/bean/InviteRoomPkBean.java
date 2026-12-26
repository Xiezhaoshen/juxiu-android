package com.benben.room.bean;

public class InviteRoomPkBean {
    /** Reserved invitation-place value used to distinguish video multi-anchor PK. */
    public static final int PLACE_MULTI_PK = -1;

    private int userSex;
    private String userAvatar;
    private String inviteUserAvatar;
    private String userName;
    private String inviteUserName;
    private String inviteUserSex;
    private String userId;
    private String inviteUserId;
    private String toUserId;
    private String directId;
    private String directTitle;
    private String directImage;
    private String inviteDirectId;
    private String inviteDirectTitle;
    private String inviteDirectImage;
    private Integer place;

    public Integer getPlace() {
        return place;
    }

    public void setPlace(Integer place) {
        this.place = place;
    }

    public boolean isMultiPk() {
        return place != null && place == PLACE_MULTI_PK;
    }


    public int getUserSex() {
        return userSex;
    }

    public void setUserSex(int userSex) {
        this.userSex = userSex;
    }

    public String getInviteUserSex() {
        return inviteUserSex;
    }

    public void setInviteUserSex(String inviteUserSex) {
        this.inviteUserSex = inviteUserSex;
    }

    public String getDirectTitle() {
        return directTitle;
    }

    public void setDirectTitle(String directTitle) {
        this.directTitle = directTitle;
    }

    public String getDirectImage() {
        return directImage;
    }

    public void setDirectImage(String directImage) {
        this.directImage = directImage;
    }

    public String getInviteDirectTitle() {
        return inviteDirectTitle;
    }

    public void setInviteDirectTitle(String inviteDirectTitle) {
        this.inviteDirectTitle = inviteDirectTitle;
    }

    public String getInviteDirectImage() {
        return inviteDirectImage;
    }

    public void setInviteDirectImage(String inviteDirectImage) {
        this.inviteDirectImage = inviteDirectImage;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getInviteUserAvatar() {
        return inviteUserAvatar;
    }

    public void setInviteUserAvatar(String inviteUserAvatar) {
        this.inviteUserAvatar = inviteUserAvatar;
    }

    public String getInviteUserName() {
        return inviteUserName;
    }

    public void setInviteUserName(String inviteUserName) {
        this.inviteUserName = inviteUserName;
    }

    public String getInviteUserId() {
        return inviteUserId;
    }

    public void setInviteUserId(String inviteUserId) {
        this.inviteUserId = inviteUserId;
    }

    public String getInviteDirectId() {
        return inviteDirectId;
    }

    public void setInviteDirectId(String inviteDirectId) {
        this.inviteDirectId = inviteDirectId;
    }


    public String getAvatar() {
        return userAvatar;
    }

    public void setAvatar(String avatar) {
        this.userAvatar = avatar;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getToUserId() {
        return toUserId;
    }

    public void setToUserId(String toUserId) {
        this.toUserId = toUserId;
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }
}
