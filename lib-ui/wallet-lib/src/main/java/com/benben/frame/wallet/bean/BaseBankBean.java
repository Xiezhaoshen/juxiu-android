package com.benben.frame.wallet.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/26
 * Time: 14:21
 * 项目名称：基础框架
 * 类名称：BaseBankBean
 */
public abstract class BaseBankBean {
    public abstract String bankName();
    public abstract String bankImage();
    public abstract String bankTime();
    public abstract boolean isBankDefault();
    public abstract String bankID();
}
