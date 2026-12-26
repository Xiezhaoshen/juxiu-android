package com.benben.room.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.HotCardBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class RoomHotCardAdapter extends BaseQuickAdapter<HotCardBean, BaseViewHolder> {
    public RoomHotCardAdapter() {
        super(R.layout.item_hot_card);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, HotCardBean hotCardBean) {
        TextView tvCardNum = baseViewHolder.getView(R.id.tv_card_num);
        TextView tvCardTips = baseViewHolder.getView(R.id.tv_card_tips);
        tvCardNum.setText(String.format("房间热度卡（%s张）", hotCardBean.getCardNum()));
        tvCardTips.setText(String.format("每使用一张热度卡可增加房内热度%s值，\n半小时内无真实流水，热度将降低", hotCardBean.getHeat()));
    }
}
