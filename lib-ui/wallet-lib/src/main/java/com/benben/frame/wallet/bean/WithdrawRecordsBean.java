package com.benben.frame.wallet.bean;

import java.util.List;

public class WithdrawRecordsBean {


    private String current;
    private List<String> orders;
    private String pages;
    private List<Records> rows;
    private boolean searchCount;
    private String size;
    private String total;

    public String getCurrent() {
        return current;
    }

    public void setCurrent(String current) {
        this.current = current;
    }

    public List<String> getOrders() {
        return orders;
    }

    public void setOrders(List<String> orders) {
        this.orders = orders;
    }

    public String getPages() {
        return pages;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }

    public List<Records> getRows() {
        return rows;
    }

    public void setRows(List<Records> rows) {
        this.rows = rows;
    }

    public boolean isSearchCount() {
        return searchCount;
    }

    public void setSearchCount(boolean searchCount) {
        this.searchCount = searchCount;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public class Records{

        private String auditOpinion;
        private String createBy;
        private String createTime;
        private int delFlag;
        private String failureReason;
        private String id;
        private String integralNum;
        private int money;
        private int realMoney;
        private int serviceChargeNum;
        private int status;
        private String updateBy;
        private String updateTime;
        private String userId;
        private int withdrawType;


        public String getAuditOpinion() {
            return auditOpinion;
        }

        public void setAuditOpinion(String auditOpinion) {
            this.auditOpinion = auditOpinion;
        }

        public String getCreateBy() {
            return createBy;
        }

        public void setCreateBy(String createBy) {
            this.createBy = createBy;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public int getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }

        public String getFailureReason() {
            return failureReason;
        }

        public void setFailureReason(String failureReason) {
            this.failureReason = failureReason;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getIntegralNum() {
            return integralNum;
        }

        public void setIntegralNum(String integralNum) {
            this.integralNum = integralNum;
        }

        public int getMoney() {
            return money;
        }

        public void setMoney(int money) {
            this.money = money;
        }

        public int getRealMoney() {
            return realMoney;
        }

        public void setRealMoney(int realMoney) {
            this.realMoney = realMoney;
        }

        public int getServiceChargeNum() {
            return serviceChargeNum;
        }

        public void setServiceChargeNum(int serviceChargeNum) {
            this.serviceChargeNum = serviceChargeNum;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getUpdateBy() {
            return updateBy;
        }

        public void setUpdateBy(String updateBy) {
            this.updateBy = updateBy;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public int getWithdrawType() {
            return withdrawType;
        }

        public void setWithdrawType(int withdrawType) {
            this.withdrawType = withdrawType;
        }
    }


}
