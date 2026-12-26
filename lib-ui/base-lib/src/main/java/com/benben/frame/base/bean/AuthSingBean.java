package com.benben.frame.base.bean;

import com.google.gson.annotations.SerializedName;

public class AuthSingBean {

    @SerializedName("faceId")
    private String faceId;
    @SerializedName("nonce")
    private String nonce;
    @SerializedName("orderNo")
    private String orderNo;
    @SerializedName("sign")
    private String sign;

    public String getFaceId() {
        return faceId;
    }

    public void setFaceId(String faceId) {
        this.faceId = faceId;
    }

    public String getNonce() {
        return nonce;
    }

    public void setNonce(String nonce) {
        this.nonce = nonce;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }
}
