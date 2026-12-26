package com.benben.basecommon.pickercity.bean;

import com.contrarywind.interfaces.IPickerViewData;

import java.io.Serializable;
import java.util.List;

/**
 * @Author : Ben
 * @Time : On 2021/8/18 11:18
 * @Description : ProvinceBean
 */
@Deprecated
public class ProvinceBean implements Serializable, IPickerViewData {
    public String id;
    public String pid;
    public String shortname;
    public String name;
    public String merger_name;
    public int level;
    public String pinyin;
    public String code;
    public String zip_code;
    public String first;
    public String lng;
    public String lat;
    public List<CityBean> city;

    @Override
    public String getPickerViewText() {
        return name;
    }
}
