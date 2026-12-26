package com.benben.basecommon.pickercity;

import com.contrarywind.interfaces.IPickerViewData;

/**
 * Created by wanjingyu on 2016/6/6.
 */

@Deprecated
public class LocalDistrictBean implements IPickerViewData {
    public String district_id;
    public String district_name;
    public boolean isSelected;

    @Override
    public String getPickerViewText() {
        return district_name;
    }
}