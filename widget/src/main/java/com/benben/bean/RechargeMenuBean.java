package com.benben.bean;

import com.google.gson.annotations.SerializedName;

 
public class RechargeMenuBean {


    /**
     * id
     */
    @SerializedName("id")
    private String id;
    private String img;
    /**
     * iosPrice
     */
    @SerializedName("iosPrice")
    private String iosPrice;
    /**
     * money
     */
    @SerializedName("money")
    private String money;
    /**
     * price
     */
    @SerializedName("price")
    private String price;
    /**
     * productId
     */
    @SerializedName("productId")
    private String productId;
    private boolean ischose;

    public boolean ischose() {
        return ischose;
    }

    public void setIschose(boolean ischose) {
        this.ischose = ischose;
    }

    public String getImg() {
        return img == null ? "" : img;
    }

    public void setImg(String img) {
        this.img = img == null ? "" : img;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getIosPrice() {
        return iosPrice == null ? "" : iosPrice;
    }

    public void setIosPrice(String iosPrice) {
        this.iosPrice = iosPrice == null ? "" : iosPrice;
    }

    public String getMoney() {
        return money == null ? "" : money;
    }

    public void setMoney(String money) {
        this.money = money == null ? "" : money;
    }

    public String getPrice() {
        return price == null ? "" : price;
    }

    public void setPrice(String price) {
        this.price = price == null ? "" : price;
    }

    public String getProductId() {
        return productId == null ? "" : productId;
    }

    public void setProductId(String productId) {
        this.productId = productId == null ? "" : productId;
    }
}
