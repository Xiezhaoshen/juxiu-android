package com.benben.room.bean;

public class RankingGiftBean {
    /**
     * {
     *     "age": 18,
     *     "avatar": "https://yunan-server.oss-cn-guangzhou.aliyuncs.com/android/202412/20241210/1733818772575.jpg",
     *     "nickname": "用户1369",
     *     "rank": 1,
     *     "sex": 2,
     *     "totalNum": 129,
     *     "userId": "1866381610898628610"
     * }
     */

    private String age;
    private String avatar;
    private String nickname;
    private String rank;
    private String sex;
    private String totalNum;
    private String userId;

    private String province;
    private String isBoundMysterious="0";

    public String getIsBoundMysterious() {
        return isBoundMysterious;
    }

    public void setIsBoundMysterious(String isBoundMysterious) {
        this.isBoundMysterious = isBoundMysterious;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(String totalNum) {
        this.totalNum = totalNum;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
