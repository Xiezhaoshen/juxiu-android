package com.benben.room.bean;

public class EnterRoomBean {
    /**
     *  "user_sex": 2,
     *         "enter_arena": null,
     *         "user_head": "https://yunan-server.oss-cn-guangzhou.aliyuncs.com/android/202412/20241211/1733896239065.jpg",
     *         "user_id": "1866722144922058754",
     *         "user_name": "用户1999",
     *         "message_type":
     */
    private String user_sex;
    private String enter_arena;   //座驾
    private String user_head;
    private String user_id;
    private String user_name;
    private String message_type;
    private String isBoundMysterious = "0";//是否是神秘人 1是，0否
    private String enter_banner;//横幅进场特效

    public String getEnterBanner() {
        return enter_banner;
    }

    public void setEnterBanner(String enterBanner) {
        this.enter_banner = enterBanner;
    }

    public String getIsBoundMysterious() {
        return isBoundMysterious;
    }

    public void setIsBoundMysterious(String isBoundMysterious) {
        this.isBoundMysterious = isBoundMysterious;
    }

    public String getUser_sex() {
        return user_sex;
    }

    public void setUser_sex(String user_sex) {
        this.user_sex = user_sex;
    }

    public String getEnter_arena() {
        return enter_arena;
    }

    public void setEnter_arena(String enter_arena) {
        this.enter_arena = enter_arena;
    }

    public String getUser_head() {
        return user_head;
    }

    public void setUser_head(String user_head) {
        this.user_head = user_head;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getMessage_type() {
        return message_type;
    }

    public void setMessage_type(String message_type) {
        this.message_type = message_type;
    }
}
