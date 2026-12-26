package com.benben.frame.wallet.bean;

import java.io.Serializable;

public class WalletBean implements Serializable {

    private String id;
    private String userId;
    private String aliName;
    private String aliAccountNo;
    private String aliQrCode;
    private int aliIsBind;
    private String wxName;
    private String wxAccountNo;
    private String wxQrCode;
    private int wxIsBind;
    private String bankCardHolder;
    private String bankName;
    private String bankCardNo;
    private String bankOpen;
    private int bankIsBind;
    private String createBy;
    private String createTime;
    private String updateBy;
    private String updateTime;
    private int delFlag;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAliName() {
        return aliName;
    }

    public void setAliName(String aliName) {
        this.aliName = aliName;
    }

    public String getAliAccountNo() {
        return aliAccountNo;
    }

    public void setAliAccountNo(String aliAccountNo) {
        this.aliAccountNo = aliAccountNo;
    }

    public String getAliQrCode() {
        return aliQrCode;
    }

    public void setAliQrCode(String aliQrCode) {
        this.aliQrCode = aliQrCode;
    }

    public int getAliIsBind() {
        return aliIsBind;
    }

    public void setAliIsBind(int aliIsBind) {
        this.aliIsBind = aliIsBind;
    }

    public String getWxName() {
        return wxName;
    }

    public void setWxName(String wxName) {
        this.wxName = wxName;
    }

    public String getWxAccountNo() {
        return wxAccountNo;
    }

    public void setWxAccountNo(String wxAccountNo) {
        this.wxAccountNo = wxAccountNo;
    }

    public String getWxQrCode() {
        return wxQrCode;
    }

    public void setWxQrCode(String wxQrCode) {
        this.wxQrCode = wxQrCode;
    }

    public int getWxIsBind() {
        return wxIsBind;
    }

    public void setWxIsBind(int wxIsBind) {
        this.wxIsBind = wxIsBind;
    }

    public String getBankCardHolder() {
        return bankCardHolder;
    }

    public void setBankCardHolder(String bankCardHolder) {
        this.bankCardHolder = bankCardHolder;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankCardNo() {
        return bankCardNo;
    }

    public void setBankCardNo(String bankCardNo) {
        this.bankCardNo = bankCardNo;
    }

    public String getBankOpen() {
        return bankOpen;
    }

    public void setBankOpen(String bankOpen) {
        this.bankOpen = bankOpen;
    }

    public int getBankIsBind() {
        return bankIsBind;
    }

    public void setBankIsBind(int bankIsBind) {
        this.bankIsBind = bankIsBind;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }
}
