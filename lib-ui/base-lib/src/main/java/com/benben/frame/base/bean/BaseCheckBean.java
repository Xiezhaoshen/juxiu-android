package com.benben.frame.base.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/2/22
 * Time: 17:23
 * 项目名称：基础框架
 * 类名称：BaseReportBean
 */
public abstract class BaseCheckBean {
    private boolean isCheck;
    public abstract String checkContent();
    public abstract String checkID();

    public boolean isCheck() {
        return isCheck;
    }

    public void setCheck(boolean check) {
        isCheck = check;
    }
}
