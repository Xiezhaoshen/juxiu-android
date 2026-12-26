package com.phyl.app.frame.ui.message.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 10:36
 * 项目名称：木火通明
 * 类名称：MessageAttentionBaseBean
 */
public abstract class MessageAttentionBaseBean {
    public abstract String messageName();
    public abstract String messageTime();
    public abstract String messageHeader();
    public abstract String messageUserID();
    public abstract boolean isAttention();
}
