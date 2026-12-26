package com.benben.room.bean;

import com.benben.bean.RoomSeatBean;

import java.util.List;

public class PlanetStatusBean {
    private String residueTime;
    private int stage;
    private List<String> heartRateValue;
    private List<RoomSeatBean> barleyList;
    private String result;//牵手结果 1:成功,0:失败
    private String svga;//牵手动效

    public String getSvga() {
        return svga;
    }

    public void setSvga(String svga) {
        this.svga = svga;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public List<RoomSeatBean> getBarleyList() {
        return barleyList;
    }

    public void setBarleyList(List<RoomSeatBean> barleyList) {
        this.barleyList = barleyList;
    }

    public List<String> getHeartRateValue() {
        return heartRateValue;
    }

    public void setHeartRateValue(List<String> heartRateValue) {
        this.heartRateValue = heartRateValue;
    }

    public String getResidueTime() {
        return residueTime;
    }

    public long getResidueTimeLong() {
        return Long.parseLong(residueTime);
    }

    public void setResidueTimeLong(long residueTime) {
        this.residueTime = String.valueOf(residueTime);
    }

    public void setResidueTime(String residueTime) {
        this.residueTime = residueTime;
    }

    public int getStage() {
        return stage;
    }

    public void setStage(int stage) {
        this.stage = stage;
    }
}
