package com.benben.frame.wallet.bean;

import java.util.List;

public class MoneyListBean {


    /**
     * total : 5
     * per_page : 15
     * current_page : 1
     * last_page : 1
     * data : [{"id":55,"create_time":"2021-08-18 11:24:18","cash_fee":"100.00","check_status":0,"cash_status":0,"reason":""},{"id":54,"create_time":"2021-08-18 11:23:24","cash_fee":"100.00","check_status":0,"cash_status":0,"reason":""},{"id":53,"create_time":"2021-08-18 11:21:47","cash_fee":"100.00","check_status":0,"cash_status":0,"reason":""},{"id":52,"create_time":"2021-08-18 11:20:28","cash_fee":"100.00","check_status":0,"cash_status":0,"reason":""},{"id":51,"create_time":"2021-08-18 11:15:59","cash_fee":"100.00","check_status":0,"cash_status":0,"reason":""}]
     */

    private int total;
    private int per_page;
    private String current_page;
    private int last_page;
    private List<DataBean> data;

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getPer_page() {
        return per_page;
    }

    public void setPer_page(int per_page) {
        this.per_page = per_page;
    }

    public String getCurrent_page() {
        return current_page;
    }

    public void setCurrent_page(String current_page) {
        this.current_page = current_page;
    }

    public int getLast_page() {
        return last_page;
    }

    public void setLast_page(int last_page) {
        this.last_page = last_page;
    }

    public List<DataBean> getData() {
        return data;
    }

    public void setData(List<DataBean> data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * id : 55
         * create_time : 2021-08-18 11:24:18
         * cash_fee : 100.00
         * check_status : 0
         * cash_status : 0
         * reason :
         */

        private int id;
        private String create_time;
        private String cash_fee;
        private int check_status;
        private int cash_status;
        private String reason;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCreate_time() {
            return create_time;
        }

        public void setCreate_time(String create_time) {
            this.create_time = create_time;
        }

        public String getCash_fee() {
            return cash_fee;
        }

        public void setCash_fee(String cash_fee) {
            this.cash_fee = cash_fee;
        }

        public int getCheck_status() {
            return check_status;
        }

        public void setCheck_status(int check_status) {
            this.check_status = check_status;
        }

        public int getCash_status() {
            return cash_status;
        }

        public void setCash_status(int cash_status) {
            this.cash_status = cash_status;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }
}
