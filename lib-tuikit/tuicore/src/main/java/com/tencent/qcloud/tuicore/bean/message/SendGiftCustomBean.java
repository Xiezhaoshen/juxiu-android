package com.tencent.qcloud.tuicore.bean.message;


import static com.tencent.qcloud.tuicore.TUIConstants.TUIChatConstants.SEND_GIFT_ID_CUSTOM_TYPE;

import java.io.Serializable;

public class SendGiftCustomBean implements Serializable {

    /**
     * "giftName": "环游世界",
     * "giftNum": "1",
     * "svga": "https:\/\/oss.zhuix.cn\/images\/993910464968925184.svga",
     * "businessID": "2",
     * "giftImg": "https:\/\/oss.zhuix.cn\/images\/16570083137561558.png",
     * "recieverId":
     */
    private String giftName;
    private String giftNum;
    private String svga;
    private String giftImg;
    private String giftId;
    private String recieverId;
    private String msgType = "0";
    private String giftType;//是否是背包礼物

    public String getGiftId() {
        return giftId;
    }

    public void setGiftId(String giftId) {
        this.giftId = giftId;
    }

    public String getGiftType() {
        return giftType;
    }

    public void setGiftType(String giftType) {
        this.giftType = giftType;
    }

    public String getMsgType() {
        return msgType == null ? "" : msgType;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType == null ? "" : msgType;
    }

    public String businessID = SEND_GIFT_ID_CUSTOM_TYPE;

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

    public String getSvga() {
        return svga;
    }

    public void setSvga(String svga) {
        this.svga = svga;
    }

    public String getGiftImg() {
        return giftImg;
    }

    public void setGiftImg(String giftImg) {
        this.giftImg = giftImg;
    }

    public String getRecieverId() {
        return recieverId;
    }

    public void setRecieverId(String recieverId) {
        this.recieverId = recieverId;
    }
}
