package com.benben.frame.wallet.bean;

import com.google.gson.annotations.SerializedName;


public class WechatPayNewBean {


    /**
     * orderId
     */
    @SerializedName("orderId")
    private String orderId;
    /**
     * orderNo
     */
    @SerializedName("orderNo")
    private String orderNo;
    /**
     * payMoney
     */
    @SerializedName("payMoney")
    private String payMoney;
    /**
     * result
     */
    @SerializedName("result")
    private Result  result;

    /**
     * ResultDTO
     */

    public static class Result {
        /**
         * packageValue
         */
        @SerializedName("packageValue")
        private String packageValue;
        /**
         * appid
         */
        @SerializedName("appid")
        private String appid;
        /**
         * sign
         */
        @SerializedName("sign")
        private String sign;
        /**
         * partnerid
         */
        @SerializedName("partnerid")
        private String partnerid;
        /**
         * prepayid
         */
        @SerializedName("prepayid")
        private String prepayid;
        /**
         * noncestr
         */
        @SerializedName("noncestr")
        private String noncestr;
        /**
         * timestamp
         */
        @SerializedName("timestamp")
        private String timestamp;

        public String getPackageValue() {
            return packageValue == null ? "" : packageValue;
        }

        public void setPackageValue(String packageValue) {
            this.packageValue = packageValue == null ? "" : packageValue;
        }

        public String getAppid() {
            return appid == null ? "" : appid;
        }

        public void setAppid(String appid) {
            this.appid = appid == null ? "" : appid;
        }

        public String getSign() {
            return sign == null ? "" : sign;
        }

        public void setSign(String sign) {
            this.sign = sign == null ? "" : sign;
        }

        public String getPartnerid() {
            return partnerid == null ? "" : partnerid;
        }

        public void setPartnerid(String partnerid) {
            this.partnerid = partnerid == null ? "" : partnerid;
        }

        public String getPrepayid() {
            return prepayid == null ? "" : prepayid;
        }

        public void setPrepayid(String prepayid) {
            this.prepayid = prepayid == null ? "" : prepayid;
        }

        public String getNoncestr() {
            return noncestr == null ? "" : noncestr;
        }

        public void setNoncestr(String noncestr) {
            this.noncestr = noncestr == null ? "" : noncestr;
        }

        public String getTimestamp() {
            return timestamp == null ? "" : timestamp;
        }

        public void setTimestamp(String timestamp) {
            this.timestamp = timestamp == null ? "" : timestamp;
        }
    }

    public String getOrderId() {
        return orderId == null ? "" : orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId == null ? "" : orderId;
    }

    public String getOrderNo() {
        return orderNo == null ? "" : orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo == null ? "" : orderNo;
    }

    public String getPayMoney() {
        return payMoney;
    }

    public void setPayMoney(String payMoney) {
        this.payMoney = payMoney;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }
}
