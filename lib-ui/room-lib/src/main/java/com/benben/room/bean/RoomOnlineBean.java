package com.benben.room.bean;

import java.util.List;

public class RoomOnlineBean {
    private List<RoomDetailsBean.UserDirectVOListDTO> userDirectVOList;
    private int onlineNum;
    private String message_type;
    private String totalNumber;

    public String getTotalNumber() {
        return totalNumber;
    }

    public void setTotalNumber(String totalNumber) {
        this.totalNumber = totalNumber;
    }

    public List<RoomDetailsBean.UserDirectVOListDTO> getUserDirectVOList() {
        return userDirectVOList;
    }

    public void setUserDirectVOList(List<RoomDetailsBean.UserDirectVOListDTO> userDirectVOList) {
        this.userDirectVOList = userDirectVOList;
    }

    public int getOnlineNum() {
        return onlineNum;
    }

    public void setOnlineNum(int onlineNum) {
        this.onlineNum = onlineNum;
    }

    public String getMessage_type() {
        return message_type;
    }

    public void setMessage_type(String message_type) {
        this.message_type = message_type;
    }
}
