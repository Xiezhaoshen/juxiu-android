package com.phyl.app.frame.bean;

import com.tencent.qcloud.tuikit.tuicontact.bean.ContactItemBean;

import java.util.List;

public class HotCityBean {
    private String current;
    private List<String> orders;
    private String pages;
    private List<ContactItemBean> records;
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

    public List<ContactItemBean> getRecords() {
        return records;
    }

    public void setRecords(List<ContactItemBean> records) {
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
}
