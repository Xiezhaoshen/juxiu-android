package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.RoomDetailsBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

/**
 * 在线用户头像列表
 */
public class OnlineUserAdapter extends BaseQuickAdapter<RoomDetailsBean.UserDirectVOListDTO, BaseViewHolder> {
    public OnlineUserAdapter() {
        super(R.layout.item_room_avatar);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomDetailsBean.UserDirectVOListDTO data) {
        RoundedImageView ivAvatar = viewHolder.getView(R.id.iv_avatar);
        ImageLoader.loadNetImage(ivAvatar.getContext(), data.getAvatar(), R.mipmap.ava_default, ivAvatar);
        ivAvatar.setTranslationZ(viewHolder.getLayoutPosition());
    }
}
