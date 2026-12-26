package com.tencent.qcloud.tuikit.tuichat.bean.message;

import static com.tencent.qcloud.tuicore.TUIConstants.TUIChatConstants.TIPS_CHAT_MESSAGE_CUSTOM_TYPE;

public class TipsChatCustomBean {

    /**
     * {
     * "msgType": "1",
     * "businessID": "1",
     * "userId": "1840231017177210881",
     * "content": "对方一直未回复无法发送,送个小礼物试试~"
     * }
     */
    private String content;
    private String userId;
    private String msgType = "1";


    public String businessID = TIPS_CHAT_MESSAGE_CUSTOM_TYPE;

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

    public String getMsgType() {
        return msgType;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType;
    }

    public String getBusinessID() {
        return businessID;
    }

    public void setBusinessID(String businessID) {
        this.businessID = businessID;
    }
}
