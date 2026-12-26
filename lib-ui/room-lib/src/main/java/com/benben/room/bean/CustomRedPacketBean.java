package com.benben.room.bean;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CustomRedPacketBean {

    @SerializedName("size")
    private int size;
    @SerializedName("elementData")
    private List<RedPacketListBean> elementData;
    @SerializedName("message_type")
    private String messageType;

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<RedPacketListBean> getElementData() {
        return elementData;
    }

    public void setElementData(List<RedPacketListBean> elementData) {
        this.elementData = elementData;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }
}
