package com.benben.frame.dynamic.bean;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class DynamicBean {
    private String current;
    private List<String> orders;
    private String pages;


    private List<Records> rows;
    private boolean searchCount;
    private String size;
    private String total;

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
        return rows;
    }

    public void setRecords(List<Records> records) {
        this.rows = records;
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

        private int age;
        @SerializedName("userAvatar")
        private String avatar;
        private String characterTag;
        private String characterTagName;
        @SerializedName("discussNum")

        private int commentNum; //discussNum
        private String discussNumStr;
        private String liveTypeName;
        private String liveTypeId;


        private String content;
        private String createTime;
        private String createDate;
        private String createTimeStr;
        @SerializedName("isPraise")
        private int existLike;

        private int followers;
        @SerializedName("detailedAddress")
        private String homeCity;
        private String id;
        @SerializedName("images")
        private String imgs;
        private String juli;

        @SerializedName("praiseNum")
        private int likeNum;
        @SerializedName("nickname")
        private String nickName;
        private int readNum;
        private int realNameStatus;
        private int sex;
        private int shareNum;
        private int type;
        private String userId;
        @SerializedName("video")
        private String videoUrl;
        @SerializedName("isAtt")
        private int whetherFollow;

        private int isPosition;
        private String directId;

        private String cityName;

        public String getCreateDate() {
            return createDate;
        }

        public void setCreateDate(String createDate) {
            this.createDate = createDate;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getDirectId() {
            return directId;
        }

        public void setDirectId(String directId) {
            this.directId = directId;
        }

        public int getIsPosition() {
            return isPosition;
        }

        public void setIsPosition(int isPosition) {
            this.isPosition = isPosition;
        }

        public String getLiveTypeName() {
            return liveTypeName == null ? "" : liveTypeName;
        }

        public void setLiveTypeName(String liveTypeName) {
            this.liveTypeName = liveTypeName == null ? "" : liveTypeName;
        }

        public String getLiveTypeId() {
            return liveTypeId == null ? "" : liveTypeId;
        }

        public void setLiveTypeId(String liveTypeId) {
            this.liveTypeId = liveTypeId == null ? "" : liveTypeId;
        }

        public String getDiscussNumStr() {
            return discussNumStr == null ? "" : discussNumStr;
        }

        public void setDiscussNumStr(String discussNumStr) {
            this.discussNumStr = discussNumStr == null ? "" : discussNumStr;
        }

        public int getWhetherFollow() {
            return whetherFollow;
        }

        public void setWhetherFollow(int whetherFollow) {
            this.whetherFollow = whetherFollow;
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

        public void setCharacterTag(String characterTag) {
            this.characterTag = characterTag;
        }
        public String getCharacterTag() {
            return characterTag;
        }

        public void setCharacterTagName(String characterTagName) {
            this.characterTagName = characterTagName;
        }
        public String getCharacterTagName() {
            return characterTagName;
        }

        public void setCommentNum(int commentNum) {
            this.commentNum = commentNum;
        }

        public int getCommentNum() {
            return commentNum;
        }

        public void setContent(String content) {
            this.content = content;
        }
        public String getContent() {
            return content;
        }

        public void setCreateTime(String createTime) {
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

        public void setExistLike(int existLike) {
            this.existLike = existLike;
        }
        public int getExistLike() {
            return existLike;
        }

        public void setFollowers(int followers) {
            this.followers = followers;
        }
        public int getFollowers() {
            return followers;
        }

        public void setHomeCity(String homeCity) {
            this.homeCity = homeCity;
        }
        public String getHomeCity() {
            return homeCity;
        }

        public void setId(String id) {
            this.id = id;
        }
        public String getId() {
            return id;
        }

        public void setImgs(String imgs) {
            this.imgs = imgs;
        }
        public String getImgs() {
            return imgs;
        }

        public void setJuli(String juli) {
            this.juli = juli;
        }
        public String getJuli() {
            return juli;
        }

        public void setLikeNum(int likeNum) {
            this.likeNum = likeNum;
        }
        public int getLikeNum() {
            return likeNum;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }
        public String getNickName() {
            return nickName;
        }

        public void setReadNum(int readNum) {
            this.readNum = readNum;
        }
        public int getReadNum() {
            return readNum;
        }

        public void setRealNameStatus(int realNameStatus) {
            this.realNameStatus = realNameStatus;
        }
        public int getRealNameStatus() {
            return realNameStatus;
        }

        public void setSex(int sex) {
            this.sex = sex;
        }
        public int getSex() {
            return sex;
        }

        public void setShareNum(int shareNum) {
            this.shareNum = shareNum;
        }
        public int getShareNum() {
            return shareNum;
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

        public void setVideoUrl(String videoUrl) {
            this.videoUrl = videoUrl;
        }
        public String getVideoUrl() {
            return videoUrl;
        }

    }

}
