package com.benben.room.bean;

import java.util.List;

public class RedPacketResultBean {

    private String avatar;
    private String command;
    private String createTime;
    private String directId;
    private List<DirectRedEnvelopeListDTO> directRedEnvelopeList;
    private String envelopeId;
    private String integralNum;
    private int isOver;
    private int isOverdue;
    private int isPast;
    private String leftAmount;
    private String nickname;
    private int participation;
    private String pastPeopleNum;
    private String quantity;
    private String selfAmount;
    private int time;
    private String toUserAvatar;
    private String toUserId;
    private String toUserName;
    private String userId;

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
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

    public List<DirectRedEnvelopeListDTO> getDirectRedEnvelopeList() {
        return directRedEnvelopeList;
    }

    public void setDirectRedEnvelopeList(List<DirectRedEnvelopeListDTO> directRedEnvelopeList) {
        this.directRedEnvelopeList = directRedEnvelopeList;
    }

    public String getEnvelopeId() {
        return envelopeId;
    }

    public void setEnvelopeId(String envelopeId) {
        this.envelopeId = envelopeId;
    }

    public String getIntegralNum() {
        return integralNum;
    }

    public void setIntegralNum(String integralNum) {
        this.integralNum = integralNum;
    }

    public int getIsOver() {
        return isOver;
    }

    public void setIsOver(int isOver) {
        this.isOver = isOver;
    }

    public int getIsOverdue() {
        return isOverdue;
    }

    public void setIsOverdue(int isOverdue) {
        this.isOverdue = isOverdue;
    }

    public int getIsPast() {
        return isPast;
    }

    public void setIsPast(int isPast) {
        this.isPast = isPast;
    }

    public String getLeftAmount() {
        return leftAmount;
    }

    public void setLeftAmount(String leftAmount) {
        this.leftAmount = leftAmount;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public int getParticipation() {
        return participation;
    }

    public void setParticipation(int participation) {
        this.participation = participation;
    }

    public String getPastPeopleNum() {
        return pastPeopleNum;
    }

    public void setPastPeopleNum(String pastPeopleNum) {
        this.pastPeopleNum = pastPeopleNum;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getSelfAmount() {
        return selfAmount;
    }

    public void setSelfAmount(String selfAmount) {
        this.selfAmount = selfAmount;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public String getToUserAvatar() {
        return toUserAvatar;
    }

    public void setToUserAvatar(String toUserAvatar) {
        this.toUserAvatar = toUserAvatar;
    }

    public String getToUserId() {
        return toUserId;
    }

    public void setToUserId(String toUserId) {
        this.toUserId = toUserId;
    }

    public String getToUserName() {
        return toUserName;
    }

    public void setToUserName(String toUserName) {
        this.toUserName = toUserName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public static class DirectRedEnvelopeListDTO {
        private String avatar;
        private long currentTime;
        private String id;
        private String nickname;
        private long startTime;
        private String directId;
        private String userId;
        private int quantity;
        private String integralNum;
        private int countDown;
        private String toUserId;
        private String participation;
        private String createTime;
        private String command;

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public long getCurrentTime() {
            return currentTime;
        }

        public void setCurrentTime(long currentTime) {
            this.currentTime = currentTime;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public long getStartTime() {
            return startTime;
        }

        public void setStartTime(long startTime) {
            this.startTime = startTime;
        }

        public String getDirectId() {
            return directId;
        }

        public void setDirectId(String directId) {
            this.directId = directId;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public String getIntegralNum() {
            return integralNum;
        }

        public void setIntegralNum(String integralNum) {
            this.integralNum = integralNum;
        }

        public int getCountDown() {
            return countDown;
        }

        public void setCountDown(int countDown) {
            this.countDown = countDown;
        }

        public String getToUserId() {
            return toUserId;
        }

        public void setToUserId(String toUserId) {
            this.toUserId = toUserId;
        }

        public String getParticipation() {
            return participation;
        }

        public void setParticipation(String participation) {
            this.participation = participation;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getCommand() {
            return command;
        }

        public void setCommand(String command) {
            this.command = command;
        }
    }
}
