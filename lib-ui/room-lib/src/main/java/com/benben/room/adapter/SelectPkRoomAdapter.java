package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.RoomDetailsBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class SelectPkRoomAdapter extends BaseQuickAdapter<RoomDetailsBean, BaseViewHolder> {
    public SelectPkRoomAdapter() {
        super(R.layout.item_select_user_pk);
        addChildClickViewIds(R.id.tv_invite);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomDetailsBean roomDetailsBean) {
        String image = roomDetailsBean.getUserAvatar();
        RoundedImageView ivAvatar = viewHolder.getView(R.id.riv_header);
        ImageLoader.loadNetImage(ivAvatar.getContext(), image, ivAvatar);
        viewHolder.setText(R.id.tv_name, roomDetailsBean.getUserName());
    }
}
