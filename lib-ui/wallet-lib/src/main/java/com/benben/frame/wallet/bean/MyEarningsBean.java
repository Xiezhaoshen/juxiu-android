package com.benben.frame.wallet.bean;

public class MyEarningsBean {
    private String goldBean;   //星钻数量
    private String goldBeanRmb;   //	星钻数量（可兑换）
    private String goldExchange;   //	累计兑换星钻数量
    private String  goldWithdrawal;  //累计提现星钻数量
    private String withdrawalRules;  //	提现规则


    public String getGoldBean() {
        return goldBean;
    }

    public void setGoldBean(String goldBean) {
        this.goldBean = goldBean;
    }

    public String getGoldBeanRmb() {
        return goldBeanRmb;
    }

    public void setGoldBeanRmb(String goldBeanRmb) {
        this.goldBeanRmb = goldBeanRmb;
    }

    public String getGoldExchange() {
        return goldExchange;
    }

    public void setGoldExchange(String goldExchange) {
        this.goldExchange = goldExchange;
    }

    public String getGoldWithdrawal() {
        return goldWithdrawal;
    }

    public void setGoldWithdrawal(String goldWithdrawal) {
        this.goldWithdrawal = goldWithdrawal;
    }

    public String getWithdrawalRules() {
        return withdrawalRules;
    }

    public void setWithdrawalRules(String withdrawalRules) {
        this.withdrawalRules = withdrawalRules;
    }
}
