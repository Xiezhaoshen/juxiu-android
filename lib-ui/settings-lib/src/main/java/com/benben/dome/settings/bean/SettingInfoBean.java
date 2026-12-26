package com.benben.dome.settings.bean;

import com.google.gson.annotations.SerializedName;

public class SettingInfoBean {

    @SerializedName("id")
    private String id;
    @SerializedName("isSite")
    private int isSite;
    @SerializedName("isShieldEffects")
    private int isShieldEffects;
    @SerializedName("isShieldGiftEffects")
    private int isShieldGiftEffects;
    @SerializedName("isShieldEnterEffects")
    private int isShieldEnterEffects;
    @SerializedName("isShieldWholeStation")
    private int isShieldWholeStation;
    @SerializedName("draftNum")
    private int draftNum;
    @SerializedName("fishnetNum")
    private int fishnetNum;
    @SerializedName("isCloseChat")
    private int isCloseChat;
    @SerializedName("isShowCloseChat")
    private int isShowCloseChat;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getIsSite() {
        return isSite;
    }

    public void setIsSite(int isSite) {
        this.isSite = isSite;
    }

    public int getIsShieldEffects() {
        return isShieldEffects;
    }

    public void setIsShieldEffects(int isShieldEffects) {
        this.isShieldEffects = isShieldEffects;
    }

    public int getIsShieldGiftEffects() {
        return isShieldGiftEffects;
    }

    public void setIsShieldGiftEffects(int isShieldGiftEffects) {
        this.isShieldGiftEffects = isShieldGiftEffects;
    }

    public int getIsShieldEnterEffects() {
        return isShieldEnterEffects;
    }

    public void setIsShieldEnterEffects(int isShieldEnterEffects) {
        this.isShieldEnterEffects = isShieldEnterEffects;
    }

    public int getIsShieldWholeStation() {
        return isShieldWholeStation;
    }

    public void setIsShieldWholeStation(int isShieldWholeStation) {
        this.isShieldWholeStation = isShieldWholeStation;
    }

    public int getDraftNum() {
        return draftNum;
    }

    public void setDraftNum(int draftNum) {
        this.draftNum = draftNum;
    }

    public int getFishnetNum() {
        return fishnetNum;
    }

    public void setFishnetNum(int fishnetNum) {
        this.fishnetNum = fishnetNum;
    }

    public int getIsCloseChat() {
        return isCloseChat;
    }

    public void setIsCloseChat(int isCloseChat) {
        this.isCloseChat = isCloseChat;
    }

    public int getIsShowCloseChat() {
        return isShowCloseChat;
    }

    public void setIsShowCloseChat(int isShowCloseChat) {
        this.isShowCloseChat = isShowCloseChat;
    }
}
