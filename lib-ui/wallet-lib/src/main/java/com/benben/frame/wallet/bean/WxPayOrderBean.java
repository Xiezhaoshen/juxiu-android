package com.benben.frame.wallet.bean;

public class WxPayOrderBean {

    private String  orderId;
    private String orderNo;
    private String payMoney;
    private WxPayBean result;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getPayMoney() {
        return payMoney;
    }

    public void setPayMoney(String payMoney) {
        this.payMoney = payMoney;
    }

    public WxPayBean getResult() {
        return result;
    }

    public void setResult(WxPayBean result) {
        this.result = result;
    }
}
