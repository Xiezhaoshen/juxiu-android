package com.tencent.qcloud.tuicore.bean.message;

import java.io.Serializable;

public class ShareLiveBean implements Serializable {
    public String businessID = "share_live_message";
    private String liveCover = "";
    private String directTypeId = "";
    private String roomName = "";
    private String roomId = "";

    public String getLiveCover() {
        return liveCover;
    }

    public void setLiveCover(String liveCover) {
        this.liveCover = liveCover;
    }

    public String getDirectTypeId() {
        return directTypeId;
    }

    public void setDirectTypeId(String directTypeId) {
        this.directTypeId = directTypeId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }
}
