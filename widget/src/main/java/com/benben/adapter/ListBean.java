package com.benben.adapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/5/27
 * Time: 15:39
 * 项目名称：base-demo
 * 类名称：ListBean
 */
public class ListBean<T> {
   int total;
   int per_page;
   int current_page;
   int last_page;
   List<T> data;
   List<T> records;
   List<T> orders;
   List<T> rows;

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

    public int getCurrent_page() {
        return current_page;
    }

    public void setCurrent_page(int current_page) {
        this.current_page = current_page;
    }

    public int getLast_page() {
        return last_page;
    }

    public void setLast_page(int last_page) {
        this.last_page = last_page;
    }

    public List<T> getData() {
        if (data == null) {
            return new ArrayList<>();
        }
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public List<T> getRecords() {
        if (records == null) {
            return new ArrayList<>();
        }
        return records;
    }

    public void setRecords(List<T> records) {
        this.records = records;
    }

    public List<T> getOrders() {
        if (orders == null) {
            return new ArrayList<>();
        }
        return orders;
    }

    public void setOrders(List<T> orders) {
        this.orders = orders;
    }

    public List<T> getRows() {
        if (rows == null) {
            return new ArrayList<>();
        }
        return rows;
    }

    public void setRows(List<T> rows) {
        this.rows = rows;
    }
}
