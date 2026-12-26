package com.phyl.app.frame.ui.message.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/28
 * Time: 17:13
 * 项目名称：base-demo
 * 类名称：MessageBean
 */
public class MessageBean extends MessageBaseBean{

    /**
     * commentMessage : 2
     * createTime : null
     * follow : 0
     * likeAnCollect : 0
     * sysMessage : 0
     * title :
     */

    private int commentMessage;
    private String createTime;
    private int follow;
    private int likeAnCollect;
    private int sysMessage;
    private String title;
    /**
     * avatar : ylogo.png
     * content : 傻
     * cover :
     * id : 1726528071749820417
     * isFans : 0
     * isFollow : 0
     * isRead : 0
     * messageId :
     * nickname : 用户1065
     * resourceId : 1726502411593539586
     * type : 5
     * userId : 1725409388264607745
     */

    private String avatar;
    private String content;
    private String cover;
    private String id;
    private int isFans;
    private int isFollow;
    private int isRead;
    private String messageId;
    private String nickname;
    private String resourceId;
    private int type;
    private String userId;

    public String getTitle() {
        return title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    @Override
    public String messageName() {
        return getNickname();
    }

    @Override
    public String messageTime() {
        return getCreateTime();
    }

    @Override
    public String messageContent() {
        return getContent();
    }

    @Override
    public String messageCover() {
        return getCover();
    }

    @Override
    public String messageID() {
        return getId();
    }

    public int getCommentMessage() {
        return commentMessage;
    }

    public void setCommentMessage(int commentMessage) {
        this.commentMessage = commentMessage;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public int getFollow() {
        return follow;
    }

    public void setFollow(int follow) {
        this.follow = follow;
    }

    public int getLikeAnCollect() {
        return likeAnCollect;
    }

    public void setLikeAnCollect(int likeAnCollect) {
        this.likeAnCollect = likeAnCollect;
    }

    public int getSysMessage() {
        return sysMessage;
    }

    public void setSysMessage(int sysMessage) {
        this.sysMessage = sysMessage;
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
