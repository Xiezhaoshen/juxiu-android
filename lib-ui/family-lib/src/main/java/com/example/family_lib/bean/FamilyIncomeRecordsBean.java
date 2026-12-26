package com.example.family_lib.bean;

import java.util.List;

public class FamilyIncomeRecordsBean {
    private int code;
    private String msg;
    private List<Rows> rows;
    private int total;
    public void setCode(int code) {
        this.code = code;
    }
    public int getCode() {
        return code;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
    public String getMsg() {
        return msg;
    }

    public void setRows(List<Rows> rows) {
        this.rows = rows;
    }
    public List<Rows> getRows() {
        return rows;
    }

    public void setTotal(int total) {
        this.total = total;
    }
    public int getTotal() {
        return total;
    }



    public static class Rows {

        private String dayDate;

        private List<DetailList> detailList;

        private String incomeNum;

        public String getIncomeNum() {
            return incomeNum;
        }

        public void setIncomeNum(String incomeNum) {
            this.incomeNum = incomeNum;
        }

        public String getDayDate() {
            return dayDate;
        }

        public void setDayDate(String dayDate) {
            this.dayDate = dayDate;
        }

        public List<DetailList> getDetailList() {
            return detailList;
        }

        public void setDetailList(List<DetailList> detailList) {
            this.detailList = detailList;
        }
    }


    public class DetailList {

        private String dayDate;
        private int incomeNum;
        private String message;
        public void setDayDate(String dayDate) {
            this.dayDate = dayDate;
        }
        public String getDayDate() {
            return dayDate;
        }

        public void setIncomeNum(int incomeNum) {
            this.incomeNum = incomeNum;
        }
        public int getIncomeNum() {
            return incomeNum;
        }

        public void setMessage(String message) {
            this.message = message;
        }
        public String getMessage() {
            return message;
        }

    }
}
