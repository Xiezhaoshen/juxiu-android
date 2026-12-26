package com.phyl.app.frame.ui.message.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/13
 * Time: 10:40
 * 项目名称：基础框架
 * 类名称：MessageCollectionBean
 */
public class MessageCollectionBean extends MessageCollectionBaseBean {

    /**
     * avatar : ylogo.png
     * content : 傻
     * cover :
     * createTime : 2023-11-20 17:09:04
     * id : 1726528071749820417
     * isFans : 0
     * isFollow : 0
     * isRead : 0
     * messageId :
     * nickname : 用户1065
     * resourceId : 1726502411593539586
     * title : 用户1065 评论了你的帖子
     * type : 5
     * userId : 1725409388264607745
     */

    private String avatar;
    private String content;
    private String cover;
    private String createTime;
    private String id;
    private int isFans;
    private int isFollow;
    private int isRead;
    private String messageId;
    private String nickname;
    private String resourceId;
    private String title;
    private int type;
    private String userId;

    @Override
    public String messageUserName() {
        return getNickname();
    }

    @Override
    public String messageHeader() {
        return getAvatar();
    }

    @Override
    public String messageCover() {
        return getCover();
    }

    @Override
    public String messageTime() {
        return getCreateTime();
    }

    @Override
    public String messageUserID() {
        return getUserId();
    }

    @Override
    public String messageDynamicID() {
        return getResourceId();
    }

    @Override
    public String messageStatusName() {
        boolean b= getTitle().equals("评论");
        return b?"评论":"赞";
    }

    @Override
    public boolean messageIsAttention() {
        return getIsFollow()==1;
    }

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }

    public String getContent() {
        return content == null ? "" : content;
    }

    public void setContent(String content) {
        this.content = content == null ? "" : content;
    }

    public String getCover() {
        return cover == null ? "" : cover;
    }

    public void setCover(String cover) {
        this.cover = cover == null ? "" : cover;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public int getIsFans() {
        return isFans;
    }

    public void setIsFans(int isFans) {
        this.isFans = isFans;
    }

    public int getIsFollow() {
        return isFollow;
    }

    public void setIsFollow(int isFollow) {
        this.isFollow = isFollow;
    }

    public int getIsRead() {
        return isRead;
    }

    public void setIsRead(int isRead) {
        this.isRead = isRead;
    }

    public String getMessageId() {
        return messageId == null ? "" : messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId == null ? "" : messageId;
    }

    public String getNickname() {
        return nickname == null ? "" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname == null ? "" : nickname;
    }

    public String getResourceId() {
        return resourceId == null ? "" : resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId == null ? "" : resourceId;
    }

    public String getTitle() {
        return title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getUserId() {
        return userId == null ? "" : userId;
    }

    public void setUserId(String userId) {
        this.userId = userId == null ? "" : userId;
    }
}
