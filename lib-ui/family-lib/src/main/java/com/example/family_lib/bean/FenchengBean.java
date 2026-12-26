package com.example.family_lib.bean;

import com.google.gson.annotations.SerializedName;


public class FenchengBean {


    /**
     * anchorIncomeNum
     */
    @SerializedName("anchorIncomeNum")
    private String anchorIncomeNum;
    /**
     * createDate
     */
    @SerializedName("createDate")
    private String createDate;
    /**
     * incomeNum
     */
    @SerializedName("incomeNum")
    private String incomeNum;
    /**
     * liveDuration
     */
    @SerializedName("liveDuration")
    private String liveDuration;
    /**
     * platformIncomeNum
     */
    @SerializedName("platformIncomeNum")
    private String platformIncomeNum;
    /**
     * unionIncomeNum
     */
    @SerializedName("unionIncomeNum")
    private String unionIncomeNum;

    public String getAnchorIncomeNum() {
        return anchorIncomeNum == null ? "" : anchorIncomeNum;
    }

    public void setAnchorIncomeNum(String anchorIncomeNum) {
        this.anchorIncomeNum = anchorIncomeNum == null ? "" : anchorIncomeNum;
    }

    public String getCreateDate() {
        return createDate == null ? "" : createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate == null ? "" : createDate;
    }

    public String getIncomeNum() {
        return incomeNum == null ? "" : incomeNum;
    }

    public void setIncomeNum(String incomeNum) {
        this.incomeNum = incomeNum == null ? "" : incomeNum;
    }

    public String getLiveDuration() {
        return liveDuration == null ? "" : liveDuration;
    }

    public void setLiveDuration(String liveDuration) {
        this.liveDuration = liveDuration == null ? "" : liveDuration;
    }

    public String getPlatformIncomeNum() {
        return platformIncomeNum == null ? "" : platformIncomeNum;
    }

    public void setPlatformIncomeNum(String platformIncomeNum) {
        this.platformIncomeNum = platformIncomeNum == null ? "" : platformIncomeNum;
    }

    public String getUnionIncomeNum() {
        return unionIncomeNum == null ? "" : unionIncomeNum;
    }

    public void setUnionIncomeNum(String unionIncomeNum) {
        this.unionIncomeNum = unionIncomeNum == null ? "" : unionIncomeNum;
    }
}
