package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.EventGiftBean;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class EventAvatarAdapter extends BaseMultiItemQuickAdapter<EventGiftBean, BaseViewHolder> {

    public EventAvatarAdapter() {
        addItemType(1, R.layout.item_event_gift_avatar);
        addItemType(2, R.layout.item_event_gift);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, EventGiftBean eventGiftBean) {
        int itemViewType = getItemViewType(baseViewHolder.getLayoutPosition());
//        baseViewHolder.setText(R.id.tv_name, eventGiftBean.getGainGoodsName());
        String goodsImage = eventGiftBean.getGoodsImage();
        String goodsName = eventGiftBean.getGoodsName();
        baseViewHolder.setText(R.id.tv_name, String.format("赠送%s\n可获得%s%s天", goodsName, eventGiftBean.getGainGoodsName(), eventGiftBean.getGainDayNum()));
        ImageLoader.loadNetImage(getContext(), goodsImage, baseViewHolder.getView(R.id.iv_avatar));
        switch (itemViewType) {
            case 1:
                ImageLoader.loadNetImage(getContext(), eventGiftBean.getUserAvatar(), baseViewHolder.getView(R.id.iv_avatar_2));
                ImageLoader.loadNetImage(getContext(), eventGiftBean.getGainGoodsImage(), baseViewHolder.getView(R.id.iv_avatar_effces));
                break;
            case 2:
                ImageLoader.loadNetImage(getContext(), eventGiftBean.getGainGoodsImage(), baseViewHolder.getView(R.id.iv_tips));
                break;
        }
    }
}
