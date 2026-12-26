package com.benben.dome.settings.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/4/3
 * Time: 17:27
 * 项目名称：base-demo
 * 类名称：ClearnStatusBean
 */
public class CleanStatusBean {
    private int status;//状态:0-申请中 1-审核未通过 2-审核通过
    private int type;//类型 1-多账号，释放手机号 2-不想用了 3-其他
    private String reason;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getReason() {
        return reason == null ? "" : reason;
    }

    public void setReason(String reason) {
        this.reason = reason == null ? "" : reason;
    }
}
