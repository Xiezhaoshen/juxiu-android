package com.benben.frame.wallet.bean;

public class RechargeBean extends RechargeBaseBean {


    /**
     * createTime : 2023-11-06 10:59:06
     * id : 41241241241
     * iosId :
     * money : 50
     * num : 58
     * type : 0
     */

    private String createTime;
    private String id;
    private String iosId;
    private String money;
    private String num;
    private String type;

    @Override
    public String rechargeName() {
        return getNum();
    }

    @Override
    public String rechargeMoney() {
        return getMoney();
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getIosId() {
        return iosId == null ? "" : iosId;
    }

    public void setIosId(String iosId) {
        this.iosId = iosId == null ? "" : iosId;
    }

    public String getMoney() {
        return money == null ? "" : money;
    }

    public void setMoney(String money) {
        this.money = money == null ? "" : money;
    }

    public String getNum() {
        return num == null ? "" : num;
    }

    public void setNum(String num) {
        this.num = num == null ? "" : num;
    }

    public String getType() {
        return type == null ? "" : type;
    }

    public void setType(String type) {
        this.type = type == null ? "" : type;
    }
}
