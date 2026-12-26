package com.benben.frame.dynamic.adapter;

import com.amap.api.services.core.PoiItem;
import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.dynamic.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import org.jetbrains.annotations.NotNull;

/**
 * 创建日期   2022/11/5 18:44
 *
 * @author jiangxiangyang
 * @类说明
 */
public class AddressPOINearbyAdapter extends CommonQuickAdapter<PoiItem> {

    public AddressPOINearbyAdapter() {
        super(R.layout.item_address_nearby);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder holder, PoiItem poiAddrInfo) {
        holder.setText(R.id.tv_location, poiAddrInfo.getTitle());
        holder.setText(R.id.tv_detail, "" + poiAddrInfo.getSnippet());

        if (poiAddrInfo.isIndoorMap()) {
            holder.setTextColorRes(R.id.tv_location, R.color.loc_addr_primary);
            holder.setTextColorRes(R.id.tv_detail, R.color.loc_addr_secondary);

            holder.setImageResource(R.id.img_loc, R.mipmap.icon_address_green);
//            holder.setVisible(R.id.iv_choose, true);
        } else {
            holder.setTextColorRes(R.id.tv_location, R.color.loc_addr_primary);
            holder.setTextColorRes(R.id.tv_detail, R.color.loc_addr_secondary);

            holder.setImageResource(R.id.img_loc, 0);
//            holder.setGone(R.id.iv_choose, true);
        }
    }
}
