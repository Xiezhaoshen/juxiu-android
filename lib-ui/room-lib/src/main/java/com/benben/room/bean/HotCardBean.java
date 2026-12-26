package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

public class HotCardBean {

    @SerializedName("cardName")
    private String cardName;
    @SerializedName("cardNum")
    private String cardNum;
    @SerializedName("cardUrl")
    private String cardUrl;
    @SerializedName("heat")
    private String heat;
    @SerializedName("id")
    private String id;
    @SerializedName("introduction")
    private String introduction;

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public String getCardNum() {
        return cardNum;
    }

    public void setCardNum(String cardNum) {
        this.cardNum = cardNum;
    }

    public String getCardUrl() {
        return cardUrl;
    }

    public void setCardUrl(String cardUrl) {
        this.cardUrl = cardUrl;
    }

    public String getHeat() {
        return heat;
    }

    public void setHeat(String heat) {
        this.heat = heat;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }
}
