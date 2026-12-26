package com.benben.room.bean;

import com.benben.bean.RoomPkSeatBean;

import java.util.List;

public class VideoPkRoomBean {
    private String pkId;
    private String pkResultDirectId;
    private int giveValue;
    private String pkResult;
    private List<RoomPkSeatBean> directPkUserList;
    private String message_type;
    private int countDown;
    private int pkStatus;   //PK状态 0-邀请Pk中;1-准备中 2-pk中 3-惩罚中 4-pk结束 5-提前结束 6-取消（邀请PK中和准备中可去取消）
    private String directId;
    private int pkType;   //   //pk类型（1-2人pk，2-3人pk，3-4人pk，4.5人pk，5.6人pk）


    public void setPkId(String pkId) {
        this.pkId = pkId;
    }

    public String getPkId() {
        return pkId;
    }

    public void setPkResultDirectId(String pkResultDirectId) {
        this.pkResultDirectId = pkResultDirectId;
    }

    public String getPkResultDirectId() {
        return pkResultDirectId;
    }

    public void setGiveValue(int giveValue) {
        this.giveValue = giveValue;
    }

    public int getGiveValue() {
        return giveValue;
    }

    public void setPkResult(String pkResult) {
        this.pkResult = pkResult;
    }

    public String getPkResult() {
        return pkResult;
    }

    public void setDirectPkUserList(List<RoomPkSeatBean> directPkUserList) {
        this.directPkUserList = directPkUserList;
    }

    public List<RoomPkSeatBean> getDirectPkUserList() {
        return directPkUserList;
    }

    public void setMessage_type(String message_type) {
        this.message_type = message_type;
    }

    public String getMessage_type() {
        return message_type;
    }

    public void setCountDown(int countDown) {
        this.countDown = countDown;
    }

    public int getCountDown() {
        return countDown;
    }

    public void setPkStatus(int pkStatus) {
        this.pkStatus = pkStatus;
    }

    public int getPkStatus() {
        return pkStatus;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public String getDirectId() {
        return directId;
    }

    public void setPkType(int pkType) {
        this.pkType = pkType;
    }

    public int getPkType() {
        return pkType;
    }
}
