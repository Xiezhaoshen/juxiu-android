package com.benben.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

public class UserFriendInfoBean {
    public static final int TYPE_NORMAL = 0;
    public static final int TYPE_FRIEND = 1;
    public static final int TYPE_FRIEND_LOCK = 2;
    private String leftUserAvatar;
    private String leftUserId;
    private String leftUserName;
    private int leftUserSex;
    private String rightUserAvatar;
    private String rightUserId;
    private String rightUserName;
    private int rightUserSex;
    private String dayNum;
    private List<FriendListDTO> friendList;
    private int friendNum;
    private String grade;

    public String getLeftUserAvatar() {
        return leftUserAvatar;
    }

    public void setLeftUserAvatar(String leftUserAvatar) {
        this.leftUserAvatar = leftUserAvatar;
    }

    public String getLeftUserId() {
        return leftUserId;
    }

    public void setLeftUserId(String leftUserId) {
        this.leftUserId = leftUserId;
    }

    public String getLeftUserName() {
        return leftUserName;
    }

    public void setLeftUserName(String leftUserName) {
        this.leftUserName = leftUserName;
    }

    public int getLeftUserSex() {
        return leftUserSex;
    }

    public void setLeftUserSex(int leftUserSex) {
        this.leftUserSex = leftUserSex;
    }

    public String getRightUserAvatar() {
        return rightUserAvatar;
    }

    public void setRightUserAvatar(String rightUserAvatar) {
        this.rightUserAvatar = rightUserAvatar;
    }

    public String getRightUserId() {
        return rightUserId;
    }

    public void setRightUserId(String rightUserId) {
        this.rightUserId = rightUserId;
    }

    public String getRightUserName() {
        return rightUserName;
    }

    public void setRightUserName(String rightUserName) {
        this.rightUserName = rightUserName;
    }

    public int getRightUserSex() {
        return rightUserSex;
    }

    public void setRightUserSex(int rightUserSex) {
        this.rightUserSex = rightUserSex;
    }

    public String getDayNum() {
        return dayNum;
    }

    public void setDayNum(String dayNum) {
        this.dayNum = dayNum;
    }

    public int getFriendNum() {
        return friendNum;
    }

    public void setFriendNum(int friendNum) {
        this.friendNum = friendNum;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public List<FriendListDTO> getFriendList() {
        return friendList;
    }

    public void setFriendList(List<FriendListDTO> friendList) {
        this.friendList = friendList;
    }


    public static class FriendListDTO implements MultiItemEntity {
        private String relationId;
        private String relationName;
        private String userAvatar;
        private String userId;
        private String userName;
        private int userSex;
        private int dayNum;
        private int grade;

        public String getRelationId() {
            return relationId;
        }

        public void setRelationId(String relationId) {
            this.relationId = relationId;
        }

        public String getRelationName() {
            return relationName;
        }

        public void setRelationName(String relationName) {
            this.relationName = relationName;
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

        public int getUserSex() {
            return userSex;
        }

        public void setUserSex(int userSex) {
            this.userSex = userSex;
        }

        public int getDayNum() {
            return dayNum;
        }

        public void setDayNum(int dayNum) {
            this.dayNum = dayNum;
        }

        public int getGrade() {
            return grade;
        }

        public void setGrade(int grade) {
            this.grade = grade;
        }

        @Override
        public int getItemType() {
            if ("-1".equals(userId)) {
                return TYPE_NORMAL;
            } else if ("normal".equals(userId)) {
                return TYPE_FRIEND_LOCK;
            }
            return TYPE_FRIEND;
        }
    }
}
