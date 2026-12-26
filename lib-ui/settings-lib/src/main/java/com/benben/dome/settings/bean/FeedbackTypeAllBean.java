package com.benben.dome.settings.bean;

import java.util.List;

public class FeedbackTypeAllBean {

    private List<FeedbackTypeBean> rows;

    private int total;


    public List<FeedbackTypeBean> getRows() {
        return rows;
    }

    public void setRows(List<FeedbackTypeBean> rows) {
        this.rows = rows;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}
