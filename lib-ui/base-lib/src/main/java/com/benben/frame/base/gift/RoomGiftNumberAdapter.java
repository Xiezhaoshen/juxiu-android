package com.benben.frame.base.gift;

import androidx.annotation.NonNull;

import com.benben.frame.base.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class RoomGiftNumberAdapter extends BaseQuickAdapter<GiftSendNumBean, BaseViewHolder> {
    public RoomGiftNumberAdapter() {
        super(R.layout.item_gift_num_select);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, GiftSendNumBean roomGiftNumberBean) {
        baseViewHolder.setText(R.id.tv_num, roomGiftNumberBean.getNum());
    }
}
