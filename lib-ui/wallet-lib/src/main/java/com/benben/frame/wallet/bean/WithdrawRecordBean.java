package com.benben.frame.wallet.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/4/11
 * Time: 15:03
 * 项目名称：基础框架
 * 类名称：WithdrawRecordBean
 */
public class WithdrawRecordBean {

    /**
     * id : 377880339282038785
     * money : 123
     * status : 0
     * createTime : 2024-04-08 18:01:34
     * auditOpinion :
     */

    private String id;
    private String money;
    private String status;
    private String createTime;
    private String auditOpinion;

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getMoney() {
        return money == null ? "" : money;
    }

    public void setMoney(String money) {
        this.money = money == null ? "" : money;
    }

    public String getStatus() {
        return status == null ? "" : status;
    }

    public void setStatus(String status) {
        this.status = status == null ? "" : status;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getAuditOpinion() {
        return auditOpinion == null ? "" : auditOpinion;
    }

    public void setAuditOpinion(String auditOpinion) {
        this.auditOpinion = auditOpinion == null ? "" : auditOpinion;
    }
}
