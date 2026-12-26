package com.phyl.app.frame.ui.message.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 09:55
 * 项目名称：木火通明
 * 类名称：MessageCollectionBaseBean
 */
public abstract class MessageCollectionBaseBean {
    public abstract String messageUserName();
    public abstract String messageHeader();
    public abstract String messageCover();
    public abstract String messageTime();
    public abstract String messageUserID();
    public abstract String messageDynamicID();
    public abstract String messageStatusName();
    public abstract boolean messageIsAttention();
}
