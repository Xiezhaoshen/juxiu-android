package com.benben.dome.settings.bean;

import java.util.List;

public class BlackListBean {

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

    public static class Records {

        private int age;
        private String avatar;
        private String charmImage;
        private int charmLevel;
        private String consumeImage;
        private int consumeLevel;
        private String nickname;
        private int sex;
        private String showId;
        private String signature;
        private String userId;

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public String getCharmImage() {
            return charmImage;
        }

        public void setCharmImage(String charmImage) {
            this.charmImage = charmImage;
        }

        public int getCharmLevel() {
            return charmLevel;
        }

        public void setCharmLevel(int charmLevel) {
            this.charmLevel = charmLevel;
        }

        public String getConsumeImage() {
            return consumeImage;
        }

        public void setConsumeImage(String consumeImage) {
            this.consumeImage = consumeImage;
        }

        public int getConsumeLevel() {
            return consumeLevel;
        }

        public void setConsumeLevel(int consumeLevel) {
            this.consumeLevel = consumeLevel;
        }

        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public int getSex() {
            return sex;
        }

        public void setSex(int sex) {
            this.sex = sex;
        }

        public String getShowId() {
            return showId;
        }

        public void setShowId(String showId) {
            this.showId = showId;
        }

        public String getSignature() {
            return signature;
        }

        public void setSignature(String signature) {
            this.signature = signature;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
    }
}
