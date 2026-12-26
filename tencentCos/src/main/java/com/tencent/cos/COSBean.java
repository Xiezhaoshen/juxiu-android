package com.tencent.cos;

import com.google.gson.annotations.SerializedName;

/**
 * author : yzhg
 * 包名: com.luzi.baseframework.activity.main.cos
 * 时间: 2023-03-04 17:20
 * 描述：
 */
public class COSBean {


    /*临时密钥 SecretId*/
    @SerializedName("tmpSecretId")
    private String tmpSecretId;

    /*临时密钥 SecretKey*/
    @SerializedName("tmpSecretKey")
    private String tmpSecretKey;

    /*临时密钥 Token*/
    @SerializedName("sessionToken")
    private String sessionToken;

    /*地区*/
    @SerializedName("region")
    private String region;

    /*桶名*/
    @SerializedName("bucket")
    private String bucket;

    /*临时秘钥截止时间戳*/
    @SerializedName("expiredTime")
    private long expiredTime;

    /*临时秘钥开始时间戳*/
    @SerializedName("beginTime")
    private long startTime;

    @SerializedName("backUrl")
    private String backUrl;


    public String getBackUrl() {
        return backUrl;
    }

    public void setBackUrl(String backUrl) {
        this.backUrl = backUrl;
    }

    public long getExpiredTime() {
        return expiredTime;
    }

    public void setExpiredTime(long expiredTime) {
        this.expiredTime = expiredTime;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public String getTmpSecretId() {
        return tmpSecretId;
    }

    public void setTmpSecretId(String tmpSecretId) {
        this.tmpSecretId = tmpSecretId == null ? "" : tmpSecretId;
    }

    public String getTmpSecretKey() {
        return tmpSecretKey;
    }

    public void setTmpSecretKey(String tmpSecretKey) {
        this.tmpSecretKey = tmpSecretKey == null ? "" : tmpSecretKey;
    }

    public String getSessionToken() {
        return sessionToken;
    }

    public void setSessionToken(String sessionToken) {
        this.sessionToken = sessionToken == null ? "" : sessionToken;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region == null ? "" : region;
    }

    public String getBucket() {
        return bucket;
    }

    public void setBucket(String bucket) {
        this.bucket = bucket == null ? "" : bucket;
    }

}
