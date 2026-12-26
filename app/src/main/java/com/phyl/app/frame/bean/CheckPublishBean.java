package com.phyl.app.frame.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/16
 * Time: 17:49
 * 项目名称：基础框架
 * 类名称：CheckPublishBean
 */
public class CheckPublishBean {

    /**
     * bagNum : 0
     * freeNum : 4
     * isVip : 1
     */

    private int bagNum;
    private int freeNum;
    private int isVip;
    private int state;

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public boolean isVIP(){
        return getIsVip()==1;
    }
    public int freeCount(){
        return getFreeNum();
    }

    public int cheerCount(){
        return getBagNum();
    }

    public int getBagNum() {
        return bagNum;
    }

    public void setBagNum(int bagNum) {
        this.bagNum = bagNum;
    }

    public int getFreeNum() {
        return freeNum;
    }

    public void setFreeNum(int freeNum) {
        this.freeNum = freeNum;
    }

    public int getIsVip() {
        return isVip;
    }

    public void setIsVip(int isVip) {
        this.isVip = isVip;
    }
}
