package com.benben.frame.wallet.bean;

import com.google.gson.annotations.SerializedName;

public class BindingAccDetailsBean {


    private String wxAccountNo;
    private int wxIsBind;  //	是否绑定微信0未绑定1绑定
    private String wxName;
    private String wxQrCode;
    private String zfbAccountNo;
    private int zfbIsBind;  //是否绑定支付宝0未绑定1绑定
    private String zfbName;

    private String zfbQrCode;
    private String alipayCode;
    private String alipayName;
    private String wechatCode;
    private String wechatName;

    private String id;
    private String payPassword;
    private int cardIsBind;
    private String cardRealName;
    private String cardBankName;
    private String cardBankNo;
    private String cardBankOpening;
    private String createTime;
    private String updateTime;
    private String aliAccountNo;

    public String getAliAccountNo() {
        return aliAccountNo;
    }

    public void setAliAccountNo(String aliAccountNo) {
        this.aliAccountNo = aliAccountNo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPayPassword() {
        return payPassword;
    }

    public void setPayPassword(String payPassword) {
        this.payPassword = payPassword;
    }

    public int getCardIsBind() {
        return cardIsBind;
    }

    public void setCardIsBind(int cardIsBind) {
        this.cardIsBind = cardIsBind;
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

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getWxAccountNo() {
        return wxAccountNo;
    }

    public void setWxAccountNo(String wxAccountNo) {
        this.wxAccountNo = wxAccountNo;
    }

    public int getWxIsBind() {
        return wxIsBind;
    }

    public void setWxIsBind(int wxIsBind) {
        this.wxIsBind = wxIsBind;
    }

    public String getWxName() {
        return wxName;
    }

    public void setWxName(String wxName) {
        this.wxName = wxName;
    }

    public String getWxQrCode() {
        return wxQrCode;
    }

    public void setWxQrCode(String wxQrCode) {
        this.wxQrCode = wxQrCode;
    }

    public String getZfbAccountNo() {
        return zfbAccountNo;
    }

    public void setZfbAccountNo(String zfbAccountNo) {
        this.zfbAccountNo = zfbAccountNo;
    }

    public int getZfbIsBind() {
        return zfbIsBind;
    }

    public void setZfbIsBind(int zfbIsBind) {
        this.zfbIsBind = zfbIsBind;
    }

    public String getZfbName() {
        return zfbName;
    }

    public void setZfbName(String zfbName) {
        this.zfbName = zfbName;
    }

    public String getZfbQrCode() {
        return zfbQrCode;
    }

    public void setZfbQrCode(String zfbQrCode) {
        this.zfbQrCode = zfbQrCode;
    }

    public String getAlipayCode() {
        return alipayCode;
    }

    public void setAlipayCode(String alipayCode) {
        this.alipayCode = alipayCode;
    }

    public String getAlipayName() {
        return alipayName;
    }

    public void setAlipayName(String alipayName) {
        this.alipayName = alipayName;
    }

    public String getWechatCode() {
        return wechatCode;
    }

    public void setWechatCode(String wechatCode) {
        this.wechatCode = wechatCode;
    }

    public String getWechatName() {
        return wechatName;
    }

    public void setWechatName(String wechatName) {
        this.wechatName = wechatName;
    }
}
