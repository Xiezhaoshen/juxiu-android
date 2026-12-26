package com.benben.frame.user.bean;

/**
 * author: mrd
 * date: 2023/4/20
 * constraints:
 */
public class AuthResultBean {
    private String msg;
    private int codeType;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public int getCodeType() {
        return codeType;
    }

    public void setCodeType(int codeType) {
        this.codeType = codeType;
    }
}
