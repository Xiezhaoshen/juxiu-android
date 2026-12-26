package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.room.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SelectPkUserAdapter extends BaseQuickAdapter<RoomSeatBean, BaseViewHolder> {
    public SelectPkUserAdapter() {
        super(R.layout.item_select_user_pk);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomSeatBean member) {
        viewHolder.setText(R.id.tv_name, member.getNickname());
        ImageLoader.loadNetImage(getContext(), member.getAvatar(), R.mipmap.ava_default,
                viewHolder.getView(R.id.riv_header));
        viewHolder.setGone(R.id.iv_sex, member.getSex() == 0);
        viewHolder.setImageResource(R.id.iv_sex,
                member.getSex() == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
    }
}
