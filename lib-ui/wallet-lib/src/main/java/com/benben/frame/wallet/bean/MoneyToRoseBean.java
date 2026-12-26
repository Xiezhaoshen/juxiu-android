package com.benben.frame.wallet.bean;

import com.google.gson.annotations.SerializedName;

 
public class MoneyToRoseBean {


    /**
     * id
     */
    @SerializedName("id")
    private String id;
    /**
     * money
     */
    @SerializedName("money")
    private String money;
    @SerializedName("price")
    private String price;
    /**
     * num
     */
    @SerializedName("num")
    private String num;
    /**
     * createTime
     */
    @SerializedName("createTime")
    private String createTime;
    /**
     * createBy
     */
    @SerializedName("createBy")
    private String createBy;
    /**
     * updateTime
     */
    @SerializedName("updateTime")
    private String updateTime;
    /**
     * updateBy
     */
    @SerializedName("updateBy")
    private String updateBy;
    /**
     * delFlag
     */
    @SerializedName("delFlag")
    private String delFlag;

    private boolean isSelect;


    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getPrice() {
        return price == null ? "" : price;
    }

    public void setPrice(String price) {
        this.price = price == null ? "" : price;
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

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getCreateBy() {
        return createBy == null ? "" : createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy == null ? "" : createBy;
    }

    public String getUpdateTime() {
        return updateTime == null ? "" : updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime == null ? "" : updateTime;
    }

    public String getUpdateBy() {
        return updateBy == null ? "" : updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy == null ? "" : updateBy;
    }

    public String getDelFlag() {
        return delFlag == null ? "" : delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag == null ? "" : delFlag;
    }
}
