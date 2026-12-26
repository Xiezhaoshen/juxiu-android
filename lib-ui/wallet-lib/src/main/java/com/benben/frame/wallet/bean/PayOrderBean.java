package com.benben.frame.wallet.bean;

/**
 * @Author : mi
 * @Time : On 2021/6/11 15:49
 * @Description : PayOrderBean
 */
public class PayOrderBean {


    /**
     * order_sn : MS20210615144639459406
     */

    private String order_sn;
    /**
     * payable_money : 0.01
     * pay_status : 0
     * order_timeout : 3600
     */

    private String payable_money;
    private int pay_status;
    private int order_timeout;

    public String getOrder_sn() {
        return order_sn;
    }

    public void setOrder_sn(String order_sn) {
        this.order_sn = order_sn;
    }

    public String getPayable_money() {
        return payable_money;
    }

    public void setPayable_money(String payable_money) {
        this.payable_money = payable_money;
    }

    public int getPay_status() {
        return pay_status;
    }

    public void setPay_status(int pay_status) {
        this.pay_status = pay_status;
    }

    public int getOrder_timeout() {
        return order_timeout;
    }

    public void setOrder_timeout(int order_timeout) {
        this.order_timeout = order_timeout;
    }
}
