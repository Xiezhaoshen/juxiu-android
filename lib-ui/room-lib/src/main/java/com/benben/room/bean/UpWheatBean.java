package com.benben.room.bean;

import com.benben.bean.RoomSeatBean;

import java.util.List;

public class UpWheatBean {
    private String user_id;
    private String userId;
    private String message_type;
    private int position;
    private List<RoomSeatBean> wheatList;
    private List<RoomSeatBean> barleyList;
    private List<RoomDetailsBean.UserDirectVOListDTO> userDirectVOList;
    private int roomType;

    public int getRoomType() {
        return roomType;
    }

    public void setRoomType(int roomType) {
        this.roomType = roomType;
    }

    public List<RoomDetailsBean.UserDirectVOListDTO> getUserDirectVOList() {
        return userDirectVOList;
    }

    public void setUserDirectVOList(List<RoomDetailsBean.UserDirectVOListDTO> userDirectVOList) {
        this.userDirectVOList = userDirectVOList;
    }

    public List<RoomSeatBean> getBarleyList() {
        return barleyList;
    }

    public void setBarleyList(List<RoomSeatBean> barleyList) {
        this.barleyList = barleyList;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<RoomSeatBean> getWheatList() {
        return wheatList;
    }

    public void setWheatList(List<RoomSeatBean> wheatList) {
        this.wheatList = wheatList;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getMessage_type() {
        return message_type;
    }

    public void setMessage_type(String message_type) {
        this.message_type = message_type;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}
