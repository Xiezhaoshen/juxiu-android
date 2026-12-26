package com.benben.dome.settings.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class FeedbackRecordModel implements Serializable {


    /**
     * code : 1
     * msg : 操作成功！
     * rows : []
     * total : 0
     */

    private int code;
    private String msg;
    private int total;
    private List<FeedbackRecordBean> rows;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg == null ? "" : msg;
    }

    public void setMsg(String msg) {
        this.msg = msg == null ? "" : msg;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List<FeedbackRecordBean> getRows() {
        if (rows == null) {
            return new ArrayList<>();
        }
        return rows;
    }

    public void setRows(List<FeedbackRecordBean> rows) {
        this.rows = rows;
    }
}
