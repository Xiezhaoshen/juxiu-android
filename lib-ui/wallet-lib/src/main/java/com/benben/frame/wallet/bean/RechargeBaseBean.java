package com.benben.frame.wallet.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/4
 * Time: 14:11
 * 项目名称：基础框架
 * 类名称：RechargeBaseBean
 */
public abstract class RechargeBaseBean {
    boolean isSelector;

    public boolean isSelector() {
        return isSelector;
    }

    public void setSelector(boolean selector) {
        isSelector = selector;
    }

    public abstract String  rechargeName();
    public abstract String  rechargeMoney();
}
