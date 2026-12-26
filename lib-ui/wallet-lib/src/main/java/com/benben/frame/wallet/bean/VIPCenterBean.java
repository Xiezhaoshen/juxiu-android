package com.benben.frame.wallet.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/13
 * Time: 14:17
 * 项目名称：基础框架
 * 类名称：VIPCenterBean
 */
public class VIPCenterBean {

    /**
     * avatar : ylogo.png
     * days : 360
     * isVip : 1
     * level : 1
     * nextLevel : 1
     * nextUrl : 2023/11/1172205983557095424.png
     * nickname : 用户1065
     * payMoney : 0
     * price : 399
     * residueMoney : 0
     * thisMonthNum : 1
     * totalMoney : 0
     * totalNum : 5
     * url : 2023/11/1172205983557095424.png
     * vipConfig : 会员权益说明
     * vipOveryTime : 2025-12-06
     */

    private String avatar;
    private int days;
    private int isVip;
    private int level;
    private int nextLevel;
    private String nextUrl;
    private String nickname;
    private String payMoney;
    private String price;
    private String residueMoney;
    private int thisMonthNum;
    private int totalMoney;
    private int totalNum;
    private String url;
    private String vipConfig;
    private String vipOveryTime;
    private String num;
    private String useBagNum;
    private String bagNum;
    private String overyTime;

    public String getOveryTime() {
        return overyTime == null ? "" : overyTime;
    }

    public void setOveryTime(String overyTime) {
        this.overyTime = overyTime == null ? "" : overyTime;
    }

    public String getUseBagNum() {
        return useBagNum == null ? "" : useBagNum;
    }

    public void setUseBagNum(String useBagNum) {
        this.useBagNum = useBagNum == null ? "" : useBagNum;
    }

    public String getBagNum() {
        return bagNum == null ? "" : bagNum;
    }

    public void setBagNum(String bagNum) {
        this.bagNum = bagNum == null ? "" : bagNum;
    }

    public String getNum() {
        return num == null ? "" : num;
    }

    public void setNum(String num) {
        this.num = num == null ? "" : num;
    }

    public String getPayMoney() {
        return payMoney == null ? "" : payMoney;
    }

    public void setPayMoney(String payMoney) {
        this.payMoney = payMoney == null ? "" : payMoney;
    }

    public String getPrice() {
        return price == null ? "" : price;
    }

    public void setPrice(String price) {
        this.price = price == null ? "" : price;
    }

    public String getAvatar() {
        return avatar == null ? "" : avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar == null ? "" : avatar;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public int getIsVip() {
        return isVip;
    }

    public void setIsVip(int isVip) {
        this.isVip = isVip;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getNextLevel() {
        return nextLevel;
    }

    public void setNextLevel(int nextLevel) {
        this.nextLevel = nextLevel;
    }

    public String getNextUrl() {
        return nextUrl == null ? "" : nextUrl;
    }

    public void setNextUrl(String nextUrl) {
        this.nextUrl = nextUrl == null ? "" : nextUrl;
    }

    public String getNickname() {
        return nickname == null ? "" : nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname == null ? "" : nickname;
    }

    public String getResidueMoney() {
        return residueMoney == null ? "" : residueMoney;
    }

    public void setResidueMoney(String residueMoney) {
        this.residueMoney = residueMoney == null ? "" : residueMoney;
    }

    public int getThisMonthNum() {
        return thisMonthNum;
    }

    public void setThisMonthNum(int thisMonthNum) {
        this.thisMonthNum = thisMonthNum;
    }

    public int getTotalMoney() {
        return totalMoney;
    }

    public void setTotalMoney(int totalMoney) {
        this.totalMoney = totalMoney;
    }

    public int getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(int totalNum) {
        this.totalNum = totalNum;
    }

    public String getUrl() {
        return url == null ? "" : url;
    }

    public void setUrl(String url) {
        this.url = url == null ? "" : url;
    }

    public String getVipConfig() {
        return vipConfig == null ? "" : vipConfig;
    }

    public void setVipConfig(String vipConfig) {
        this.vipConfig = vipConfig == null ? "" : vipConfig;
    }

    public String getVipOveryTime() {
        return vipOveryTime == null ? "" : vipOveryTime;
    }

    public void setVipOveryTime(String vipOveryTime) {
        this.vipOveryTime = vipOveryTime == null ? "" : vipOveryTime;
    }
}
