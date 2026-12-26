package com.phyl.app.frame.bean;

import java.util.List;

public class HomeUserBean {
    private String current;
    private List<String> orders;
    private String pages;
    private List<Records> records;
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

    public void setRecords(List<Records> records) {
        this.records = records;
    }
    public List<Records> getRecords() {
        return records;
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

        private int age;
        private String avatar;
        private String characterTag;
        private String characterTagName;
        private String homeCity;
        private String juli;
        private String nickName;
        private int sex;
        private String userId;
        private String video;
        private String videoImg;

        private String id;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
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

        public void setHomeCity(String homeCity) {
            this.homeCity = homeCity;
        }
        public String getHomeCity() {
            return homeCity;
        }

        public void setJuli(String juli) {
            this.juli = juli;
        }
        public String getJuli() {
            return juli;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }
        public String getNickName() {
            return nickName;
        }

        public void setSex(int sex) {
            this.sex = sex;
        }
        public int getSex() {
            return sex;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
        public String getUserId() {
            return userId;
        }

        public void setVideo(String video) {
            this.video = video;
        }
        public String getVideo() {
            return video;
        }

        public void setVideoImg(String videoImg) {
            this.videoImg = videoImg;
        }
        public String getVideoImg() {
            return videoImg;
        }

    }
}
