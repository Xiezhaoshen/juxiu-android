package com.benben.frame.dynamic.bean;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class DynamicCommentBean {
    private String current;
    private List<String> orders;
    private String pages;
    private List<Records> rows;
    private boolean searchCount;
    private String size;
    private String total;
    public void setCurrent(String current) {
        this.current = current;
    }
    public String getCurrent() {
        return current;
    }

    public void setOrders(List<String> orders) {
        this.orders = orders;
    }
    public List<String> getOrders() {
        return orders;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }
    public String getPages() {
        return pages;
    }

    public List<Records> getRows() {
        return rows;
    }

    public void setRows(List<Records> rows) {
        this.rows = rows;
    }

    public boolean isSearchCount() {
        return searchCount;
    }

    public void setSearchCount(boolean searchCount) {
        this.searchCount = searchCount;
    }
    public boolean getSearchCount() {
        return searchCount;
    }

    public void setSize(String size) {
        this.size = size;
    }
    public String getSize() {
        return size;
    }

    public void setTotal(String total) {
        this.total = total;
    }
    public String getTotal() {
        return total;
    }


    public class Records {

        public List<DynamicCommentBean.Records> dataList = new ArrayList<>();
        private int page = 0;
        private boolean isOpen = false;
        private int age;
        private String avatar;
        private String commentId;
        private String content;
        private String createTime;


        @SerializedName("showTime")
        private String createTimeStr;
        private String id;
        @SerializedName("nickname")
        private String nickName;
        @SerializedName("commentNum")
        private int num;
        private String replyId;
        @SerializedName("replyCommentUserName")
        private String replyName;
        @SerializedName("list")
        private List<DynamicCommentBean.Records> replys;
        private String sex;
        private String userId;


        public String getReplyName() {
            return replyName;
        }

        public void setReplyName(String replyName) {
            this.replyName = replyName;
        }

        public int getPage() {
            return page;
        }

        public void setPage(int page) {
            this.page = page;
        }

        public boolean isOpen() {
            return isOpen;
        }

        public void setOpen(boolean open) {
            isOpen = open;
        }

        public List<Records> getDataList() {
            return dataList;
        }

        public void setDataList(List<Records> dataList) {
            this.dataList = dataList;
        }

        public void setAge(int age) {
            this.age = age;
        }
        public int getAge() {
            return age;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }
        public String getAvatar() {
            return avatar;
        }

        public void setCommentId(String commentId) {
            this.commentId = commentId;
        }
        public String getCommentId() {
            return commentId;
        }

        public void setContent(String content) {
            this.content = content;
        }
        public String getContent() {
            return content;
        }

        public void setCreateTime(String  createTime) {
            this.createTime = createTime;
        }
        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTimeStr(String createTimeStr) {
            this.createTimeStr = createTimeStr;
        }
        public String getCreateTimeStr() {
            return createTimeStr;
        }

        public void setId(String id) {
            this.id = id;
        }
        public String getId() {
            return id;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }
        public String getNickName() {
            return nickName;
        }

        public void setNum(int num) {
            this.num = num;
        }
        public int getNum() {
            return num;
        }

        public void setReplyId(String replyId) {
            this.replyId = replyId;
        }
        public String getReplyId() {
            return replyId;
        }

        public List<Records> getReplys() {
            return replys;
        }

        public void setReplys(List<Records> replys) {
            this.replys = replys;
        }

        public void setSex(String sex) {
            this.sex = sex;
        }
        public String getSex() {
            return sex;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
        public String getUserId() {
            return userId;
        }

    }

    public class Replys {

        private int age;
        private String avatar;
        private String commentId;
        private String content;
        private String  createTime;
        private String createTimeStr;
        private String id;
        private String nickName;
        private int num;
        private String replyId;
        private List<String> replys;
        private String sex;
        private String userId;
        public void setAge(int age) {
            this.age = age;
        }
        public int getAge() {
            return age;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }
        public String getAvatar() {
            return avatar;
        }

        public void setCommentId(String commentId) {
            this.commentId = commentId;
        }
        public String getCommentId() {
            return commentId;
        }

        public void setContent(String content) {
            this.content = content;
        }
        public String getContent() {
            return content;
        }

        public void setCreateTime(String  createTime) {
            this.createTime = createTime;
        }
        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTimeStr(String createTimeStr) {
            this.createTimeStr = createTimeStr;
        }
        public String getCreateTimeStr() {
            return createTimeStr;
        }

        public void setId(String id) {
            this.id = id;
        }
        public String getId() {
            return id;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }
        public String getNickName() {
            return nickName;
        }

        public void setNum(int num) {
            this.num = num;
        }
        public int getNum() {
            return num;
        }

        public void setReplyId(String replyId) {
            this.replyId = replyId;
        }
        public String getReplyId() {
            return replyId;
        }

        public void setReplys(List<String> replys) {
            this.replys = replys;
        }
        public List<String> getReplys() {
            return replys;
        }

        public void setSex(String sex) {
            this.sex = sex;
        }
        public String getSex() {
            return sex;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
        public String getUserId() {
            return userId;
        }

    }

}
