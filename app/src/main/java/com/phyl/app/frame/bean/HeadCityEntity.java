package com.phyl.app.frame.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;

/**
 * Author : Symbol
 * Date: 2021/6/18
 * Description: say some thing
 */
public class HeadCityEntity implements MultiItemEntity {

    public HeadCityEntity(String headName) {
        this.headName = headName;
    }

    private  String headName;

    public String getHeadName() {
        return headName;
    }

    public void setHeadName(String headName) {
        this.headName = headName;
    }

    @Override
    public int getItemType() {
        return PickCountryAndCityEnum.CityHead.ordinal();
    }
}
