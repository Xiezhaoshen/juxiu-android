package com.phyl.app.frame.ui.home.fragment.adapter;

import com.phyl.app.frame.bean.AddressBean;
import com.phyl.app.frame.bean.PickCountryAndCityEnum;
import com.chad.library.adapter.base.entity.MultiItemEntity;

/**
 * Author : Symbol
 * Date: 2021/6/18
 * Description: say some thing
 */
public class NormalCityEntity implements MultiItemEntity {
    AddressBean addressBean;
    public NormalCityEntity(AddressBean city) {
        this.addressBean = city;
    }

    public AddressBean getAddressBean() {
        return addressBean;
    }

    public void setAddressBean(AddressBean addressBean) {
        this.addressBean = addressBean;
    }

    @Override
    public int getItemType() {
        return PickCountryAndCityEnum.CityNormal.ordinal();
    }

}
