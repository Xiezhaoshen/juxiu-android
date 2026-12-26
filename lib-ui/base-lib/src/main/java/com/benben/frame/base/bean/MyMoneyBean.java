package com.benben.frame.base.bean;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class MyMoneyBean implements Serializable {

    /**
     * id : 378569900656087041
     * money : 0
     * isZfbBind : false
     * zfbName : null
     * zfbQrCode : null
     * isWxBind : false
     * wxName : null
     * wxQrCode : null
     * cateName :
     * createTime : 2024-04-10 15:41:38
     * remark : null
     * password : null
     * minMoney : 50
     * userServiceChargeRatio : null
     * rules : admin
     */
    private String money;
    private String id;
    private boolean isZfbBind;
    private String zfbName;
    private String zfbQrCode;
    private boolean isWxBind;
    private String wxName;
    private String wxQrCode;
    private String cateName;
    private String createTime;
    private String remark;
    private String password;
    private String minMoney;
    private String userServiceChargeRatio;
    private String rules;





    public String getMoney() {
        return money == null ? "" : money;
    }

    public void setMoney(String money) {
        this.money = money == null ? "" : money;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public boolean isZfbBind() {
        return isZfbBind;
    }

    public void setZfbBind(boolean zfbBind) {
        isZfbBind = zfbBind;
    }

    public String getZfbName() {
        return zfbName == null ? "" : zfbName;
    }

    public void setZfbName(String zfbName) {
        this.zfbName = zfbName == null ? "" : zfbName;
    }

    public String getZfbQrCode() {
        return zfbQrCode == null ? "" : zfbQrCode;
    }

    public void setZfbQrCode(String zfbQrCode) {
        this.zfbQrCode = zfbQrCode == null ? "" : zfbQrCode;
    }

    public boolean isWxBind() {
        return isWxBind;
    }

    public void setWxBind(boolean wxBind) {
        isWxBind = wxBind;
    }

    public String getWxName() {
        return wxName == null ? "" : wxName;
    }

    public void setWxName(String wxName) {
        this.wxName = wxName == null ? "" : wxName;
    }

    public String getWxQrCode() {
        return wxQrCode == null ? "" : wxQrCode;
    }

    public void setWxQrCode(String wxQrCode) {
        this.wxQrCode = wxQrCode == null ? "" : wxQrCode;
    }

    public String getCateName() {
        return cateName == null ? "" : cateName;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName == null ? "" : cateName;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getRemark() {
        return remark == null ? "" : remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? "" : remark;
    }

    public String getPassword() {
        return password == null ? "" : password;
    }

    public void setPassword(String password) {
        this.password = password == null ? "" : password;
    }

    public String getMinMoney() {
        return minMoney == null ? "" : minMoney;
    }

    public void setMinMoney(String minMoney) {
        this.minMoney = minMoney == null ? "" : minMoney;
    }

    public String getUserServiceChargeRatio() {
        return userServiceChargeRatio == null ? "" : userServiceChargeRatio;
    }

    public void setUserServiceChargeRatio(String userServiceChargeRatio) {
        this.userServiceChargeRatio = userServiceChargeRatio == null ? "" : userServiceChargeRatio;
    }

    public String getRules() {
        return rules == null ? "" : rules;
    }

    public void setRules(String rules) {
        this.rules = rules == null ? "" : rules;
    }
}
