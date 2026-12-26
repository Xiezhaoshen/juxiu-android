package com.phyl.app.frame.bean;

import com.google.gson.annotations.SerializedName;

public class UnReadMessageBean {

    private int allMsgNum;
    @SerializedName("interactTime")
    private String interactiveCreateTime;
    @SerializedName("interactMsg")
    private String interactiveMsg;   //互动消息最新消息
    @SerializedName("interactNum")
    private int interactiveMsgNum;   //	互动消息未读数量
    @SerializedName("systemTime")
    private String systemCreateTime;
    @SerializedName("systemMsg")
    private String systemMsg;   //系统通知最新消息

    @SerializedName("guildNum")
    private int guildMsgNum;

    public int getGuildMsgNum() {
        return guildMsgNum;
    }

    public void setGuildMsgNum(int guildMsgNum) {
        this.guildMsgNum = guildMsgNum;
    }

    @SerializedName("systemNum")
    private int systemMsgNum;    //系统通知未读数量


    public int getAllMsgNum() {
        return  interactiveMsgNum+systemMsgNum;
    }

    public void setAllMsgNum(int allMsgNum) {
        this.allMsgNum = allMsgNum;
    }

    public String getInteractiveCreateTime() {
        return interactiveCreateTime;
    }

    public void setInteractiveCreateTime(String interactiveCreateTime) {
        this.interactiveCreateTime = interactiveCreateTime;
    }

    public String getInteractiveMsg() {
        return interactiveMsg;
    }

    public void setInteractiveMsg(String interactiveMsg) {
        this.interactiveMsg = interactiveMsg;
    }

    public int getInteractiveMsgNum() {
        return interactiveMsgNum;
    }

    public void setInteractiveMsgNum(int interactiveMsgNum) {
        this.interactiveMsgNum = interactiveMsgNum;
    }

    public String getSystemCreateTime() {
        return systemCreateTime;
    }

    public void setSystemCreateTime(String systemCreateTime) {
        this.systemCreateTime = systemCreateTime;
    }

    public String getSystemMsg() {
        return systemMsg;
    }

    public void setSystemMsg(String systemMsg) {
        this.systemMsg = systemMsg;
    }

    public int getSystemMsgNum() {
        return systemMsgNum;
    }

    public void setSystemMsgNum(int systemMsgNum) {
        this.systemMsgNum = systemMsgNum;
    }
}
