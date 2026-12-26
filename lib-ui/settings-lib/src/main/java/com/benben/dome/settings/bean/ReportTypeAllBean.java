package com.benben.dome.settings.bean;

import java.util.List;

public class ReportTypeAllBean {

    private List<FeedbackTypeBean> data;

    private int total;

    public List<FeedbackTypeBean> getData() {
        return data;
    }

    public void setData(List<FeedbackTypeBean> data) {
        this.data = data;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}
