package com.benben.dome.settings.bean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/3
 * Time: 15:28
 * 项目名称：基础框架
 * 类名称：ContactBean
 */
public class ContactBean extends ContactBaseBean{
    private boolean isPhone;
    private String title;
    private String way;
    private int logo;

    public ContactBean(boolean isPhone, String title, String way, int logo) {
        this.isPhone = isPhone;
        this.title = title;
        this.way = way;
        this.logo = logo;
    }

    public boolean isPhone() {
        return isPhone;
    }

    public void setPhone(boolean phone) {
        isPhone = phone;
    }

    public String getTitle() {
        return title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public String getWay() {
        return way == null ? "" : way;
    }

    public void setWay(String way) {
        this.way = way == null ? "" : way;
    }

    public int getLogo() {
        return logo;
    }

    public void setLogo(int logo) {
        this.logo = logo;
    }

    @Override
    public boolean isShowCall() {
        return isPhone();
    }

    @Override
    public String contactTitle() {
        return getTitle();
    }

    @Override
    public String contactWay() {
        return getWay();
    }

    @Override
    public int logoID() {
        return getLogo();
    }
}
