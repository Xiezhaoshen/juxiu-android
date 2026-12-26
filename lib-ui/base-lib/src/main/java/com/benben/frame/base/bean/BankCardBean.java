package com.benben.frame.base.bean;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class BankCardBean implements Serializable {
    @SerializedName("id")
    private String id;
    @SerializedName("cardRealName")
    private String cardRealName;
    @SerializedName("cardBankName")
    private String cardBankName;
    @SerializedName("cardBankNo")
    private String cardBankNo;
    @SerializedName("cardBankOpening")
    private String cardBankOpening;
    @SerializedName("userId")
    private String userId;
    @SerializedName("createTime")
    private String createTime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCardRealName() {
        return cardRealName;
    }

    public void setCardRealName(String cardRealName) {
        this.cardRealName = cardRealName;
    }

    public String getCardBankName() {
        return cardBankName;
    }

    public void setCardBankName(String cardBankName) {
        this.cardBankName = cardBankName;
    }

    public String getCardBankNo() {
        return cardBankNo;
    }

    public void setCardBankNo(String cardBankNo) {
        this.cardBankNo = cardBankNo;
    }

    public String getCardBankOpening() {
        return cardBankOpening;
    }

    public void setCardBankOpening(String cardBankOpening) {
        this.cardBankOpening = cardBankOpening;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
