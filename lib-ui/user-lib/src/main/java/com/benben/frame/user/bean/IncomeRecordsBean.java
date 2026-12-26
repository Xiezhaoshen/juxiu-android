package com.benben.frame.user.bean;

import java.util.List;

public class IncomeRecordsBean {


    private String current;
    private List<String> orders;
    private String pages;
    private List<Records> records;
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

    public List<Records> getRecords() {
        return records;
    }

    public void setRecords(List<Records> records) {
        this.records = records;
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
        String date;
        List<GoldRecordList> goldRecordList;


        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public List<GoldRecordList> getGoldRecordList() {
            return goldRecordList;
        }

        public void setGoldRecordList(List<GoldRecordList> goldRecordList) {
            this.goldRecordList = goldRecordList;
        }
    }


    public class GoldRecordList {

        private String createTime;
        private int gold;
        private int goldBalance;
        private String  parentTime;
        private String title;
        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }
        public String getCreateTime() {
            return createTime;
        }

        public void setGold(int gold) {
            this.gold = gold;
        }
        public int getGold() {
            return gold;
        }

        public void setGoldBalance(int goldBalance) {
            this.goldBalance = goldBalance;
        }
        public int getGoldBalance() {
            return goldBalance;
        }

        public void setParentTime(String parentTime) {
            this.parentTime = parentTime;
        }
        public String getParentTime() {
            return parentTime;
        }

        public void setTitle(String title) {
            this.title = title;
        }
        public String getTitle() {
            return title;
        }

    }
}
