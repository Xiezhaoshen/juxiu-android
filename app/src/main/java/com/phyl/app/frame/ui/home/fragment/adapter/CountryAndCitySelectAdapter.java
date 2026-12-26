package com.phyl.app.frame.ui.home.fragment.adapter;

import com.phyl.app.frame.bean.HeadCityEntity;
import com.phyl.app.frame.bean.PickCountryAndCityEnum;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.phyl.app.R;
import org.jetbrains.annotations.NotNull;

/**
 * Author : Symbol
 * Date: 2021/6/18
 * Description:  选择城市和国家的适配器
 */
public class CountryAndCitySelectAdapter extends BaseMultiItemQuickAdapter<MultiItemEntity, BaseViewHolder> {

    public CountryAndCitySelectAdapter() {
        addItemType(PickCountryAndCityEnum.NotShow.ordinal(), R.layout.item_country_and_city_select_list_no_show);
        addItemType(PickCountryAndCityEnum.CityHead.ordinal(), R.layout.item_country_and_city_select_list_head);
        addItemType(PickCountryAndCityEnum.CityNormal.ordinal(), R.layout.item_country_and_city_select_list);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder holder, MultiItemEntity multiItemEntity) {
        switch (getItemViewType(getItemPosition(multiItemEntity))) {
            case 4:
                HeadCityEntity headCityEntity = (HeadCityEntity) multiItemEntity;
                holder.setText(R.id.tv_head_name, headCityEntity.getHeadName());
                break;
//            case 5:
//                NormalCityEntity normalCityEntity = (NormalCityEntity) multiItemEntity;
//                holder.setText(R.id.tv_city_name, normalCityEntity.getAddressBean().getName());
//                break;
            default:
                break;
        }
    }
}
