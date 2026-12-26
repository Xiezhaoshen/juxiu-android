package com.phyl.app.frame.ui.home.fragment.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.phyl.app.R;

public class RoomUserAvatarAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public RoomUserAvatarAdapter() {
        super(R.layout.item_room_avatar_list);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String s) {
        RoundedImageView ivAvatar = baseViewHolder.getView(R.id.iv_avatar);
        ImageLoader.loadNetImage(ivAvatar.getContext(), s, R.mipmap.ava_default, ivAvatar);
    }
}
