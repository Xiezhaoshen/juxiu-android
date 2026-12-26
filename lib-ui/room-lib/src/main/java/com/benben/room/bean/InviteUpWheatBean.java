package com.benben.room.bean;

public class InviteUpWheatBean {
    private String mackId;
    private String user_id;
    private String user_name;
    private String message_type;
    private String avatar;
    private String userAvatar;
    private int barleyNum;
    private String wheatId;

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public void setMackId(String mackId) {
        this.mackId = mackId;
    }
    public String getMackId() {
        return mackId;
    }

    public int getBarleyNum() {
        return barleyNum;
    }

    public void setBarleyNum(int barleyNum) {
        this.barleyNum = barleyNum;
    }

    public String getWheatId() {
        return wheatId;
    }

    public void setWheatId(String wheatId) {
        this.wheatId = wheatId;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }
    public String getUser_id() {
        return user_id;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }
    public String getUser_name() {
        return user_name;
    }

    public void setMessage_type(String message_type) {
        this.message_type = message_type;
    }
    public String getMessage_type() {
        return message_type;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
    public String getAvatar() {
        return avatar;
    }

}
