package com.benben.network.noHttp;

/*
 * 操作人 :  Administrator
 * 时  间 :  2019/9/4 0004
 * 描  述 :
 */public class ResultException extends RuntimeException {

    private String errorCode;

    public ResultException(String errorCode, String msg) {
        super(msg);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }
}
