package com.benben.room.bean;

public class LightUpBean {
    private String user_id;
    private String id;
    private int position;
    private int isLightUp;

    public int getIsLightUp() {
        return isLightUp;
    }

    public void setIsLightUp(int isLightUp) {
        this.isLightUp = isLightUp;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}
