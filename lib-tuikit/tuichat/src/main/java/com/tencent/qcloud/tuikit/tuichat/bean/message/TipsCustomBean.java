package com.tencent.qcloud.tuikit.tuichat.bean.message;

import static com.tencent.qcloud.tuicore.TUIConstants.TUIChatConstants.TIPS_CHAT_MESSAGE_CUSTOM_TYPE_1;

public class TipsCustomBean {

    /**
     * {
     * "msgType": "1",
     * "businessID": "1",
     * "userId": "1840231017177210881",
     * "content": "对方一直未回复无法发送,送个小礼物试试~"o
     * }
     */
    private String content;
    private String userId;


    public String businessID = TIPS_CHAT_MESSAGE_CUSTOM_TYPE_1;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }


    public String getBusinessID() {
        return businessID;
    }

    public void setBusinessID(String businessID) {
        this.businessID = businessID;
    }
}
