package com.phyl.app.frame.ui.message.bean;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class InteractionMessageBean {
    private String        current;
    private List<String>  orders;
    private String        pages;

    @SerializedName(value = "records", alternate = {"rows" })
    private List<Records> records;
    private boolean       searchCount;
    private String        size;
    private String        total;


    public String getCurrent() {
        return current;
    }

    public void setCurrent(String current) {
        this.current = current;
    }

    public List<String> getOrders() {
        return orders;
    }

    public void setOrders(List<String> orders) {
        this.orders = orders;
    }

    public String getPages() {
        return pages;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }

    public List<Records> getRecords() {
        return records;
    }

    public void setRecords(List<Records> records) {
        this.records = records;
    }

    public boolean isSearchCount() {
        return searchCount;
    }

    public void setSearchCount(boolean searchCount) {
        this.searchCount = searchCount;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public class Records {

        private String avatar;
        private String content;
        private String createStr;
        private String createTime;
        private String imgs;
        private String nickName;
        private String postContent;
        private String postType;
        private String resourceId;
        private int    type;
        private String userId;
        private String videoCoverUrl;
        private String videoUrl;
        private String title;
        private int    postCommentDelFlag;//评论是否删除 0-否 1-是
        private int    postDelFlag;//动态是否删除 0-否 1-是
        private int    userDelFlag;//用户是否删除 0-否 1-是;
        private String createBy;
        private String createData;
        private int delFlag;
        private String dynamicType;
        private String id;
        private String imgUrl;
        private int newbiePush;
        private String nickname;
        private String receiveUserId;
        private String skipResourceId;
        private String subtitle;
        private String updateBy;
        private String updateTime;

        public int getPostCommentDelFlag() {
            return postCommentDelFlag;
        }

        public void setPostCommentDelFlag(int postCommentDelFlag) {
            this.postCommentDelFlag = postCommentDelFlag;
        }

        public int getPostDelFlag() {
            return postDelFlag;
        }

        public void setPostDelFlag(int postDelFlag) {
            this.postDelFlag = postDelFlag;
        }

        public int getUserDelFlag() {
            return userDelFlag;
        }

        public void setUserDelFlag(int userDelFlag) {
            this.userDelFlag = userDelFlag;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public String getAvatar() {
            return avatar;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getContent() {
            return content;
        }

        public void setCreateStr(String createStr) {
            this.createStr = createStr;
        }

        public String getCreateStr() {
            return createStr;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setImgs(String imgs) {
            this.imgs = imgs;
        }

        public String getImgs() {
            return imgs;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }

        public String getNickName() {
            return nickName;
        }

        public void setPostContent(String postContent) {
            this.postContent = postContent;
        }

        public String getPostContent() {
            return postContent;
        }

        public void setPostType(String postType) {
            this.postType = postType;
        }

        public String getPostType() {
            return postType;
        }

        public void setResourceId(String resourceId) {
            this.resourceId = resourceId;
        }

        public String getResourceId() {
            return resourceId;
        }

        public void setType(int type) {
            this.type = type;
        }

        public int getType() {
            return type;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getUserId() {
            return userId;
        }

        public void setVideoCoverUrl(String videoCoverUrl) {
            this.videoCoverUrl = videoCoverUrl;
        }

        public String getVideoCoverUrl() {
            return videoCoverUrl;
        }

        public void setVideoUrl(String videoUrl) {
            this.videoUrl = videoUrl;
        }

        public String getVideoUrl() {
            return videoUrl;
        }

        public String getCreateBy() {
            return createBy;
        }

        public void setCreateBy(String createBy) {
            this.createBy = createBy;
        }

        public String getCreateData() {
            return createData;
        }

        public void setCreateData(String createData) {
            this.createData = createData;
        }

        public int getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }

        public String getDynamicType() {
            return dynamicType;
        }

        public void setDynamicType(String dynamicType) {
            this.dynamicType = dynamicType;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public int getNewbiePush() {
            return newbiePush;
        }

        public void setNewbiePush(int newbiePush) {
            this.newbiePush = newbiePush;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getReceiveUserId() {
            return receiveUserId;
        }

        public void setReceiveUserId(String receiveUserId) {
            this.receiveUserId = receiveUserId;
        }

        public String getSkipResourceId() {
            return skipResourceId;
        }

        public void setSkipResourceId(String skipResourceId) {
            this.skipResourceId = skipResourceId;
        }

        public String getSubtitle() {
            return subtitle;
        }

        public void setSubtitle(String subtitle) {
            this.subtitle = subtitle;
        }

        public String getUpdateBy() {
            return updateBy;
        }

        public void setUpdateBy(String updateBy) {
            this.updateBy = updateBy;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }
    }
}
