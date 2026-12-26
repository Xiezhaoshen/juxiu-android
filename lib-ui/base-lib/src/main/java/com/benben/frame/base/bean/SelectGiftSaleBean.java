package com.benben.frame.base.bean;

public class SelectGiftSaleBean {
    /**
     * {
     *                                          			"createTime":null,
     *                                          			"gifsUrl":"https://xgxq.oss-cn-beijing.aliyuncs.com//2024/08/1278597820529643520.svga",
     *                                          			"giftName":"测试麦克风",
     *                                          			"giftNum":0,
     *                                          			"giftPrice":1,
     *                                          			"giftUrl":"https://xgxq.oss-cn-beijing.aliyuncs.com//2024/08/1278568946055909376.png",
     *                                          			"id":"1828889553836273666"
     *                                          		                                                }
     */

    private String createTime;
    private String gifsUrl;
    private String giftName;
    private String giftNum;
    private String giftPrice;
    private String giftUrl;
    private String id;

    private boolean isSelect;


    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getGifsUrl() {
        return gifsUrl;
    }

    public void setGifsUrl(String gifsUrl) {
        this.gifsUrl = gifsUrl;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }

    public String getGiftNum() {
        return giftNum;
    }

    public void setGiftNum(String giftNum) {
        this.giftNum = giftNum;
    }

    public String getGiftPrice() {
        return giftPrice;
    }

    public void setGiftPrice(String giftPrice) {
        this.giftPrice = giftPrice;
    }

    public String getGiftUrl() {
        return giftUrl;
    }

    public void setGiftUrl(String giftUrl) {
        this.giftUrl = giftUrl;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
