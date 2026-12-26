package com.example.family_lib.bean;

import java.util.List;

public class FamilyManagerBean {
    private String total;
    private List<ZhuboListBean> rows;

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public List<ZhuboListBean> getRows() {
        return rows;
    }

    public void setRows(List<ZhuboListBean> rows) {
        this.rows = rows;
    }
}
