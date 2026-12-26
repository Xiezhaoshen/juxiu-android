package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.UserDetailsBean;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.user.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class UserPhotoAdapter extends BaseQuickAdapter<UserDetailsBean.ImageListDTO, BaseViewHolder> {
    public UserPhotoAdapter() {
        super(R.layout.item_photo_album);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, UserDetailsBean.ImageListDTO imageList) {
        RoundedImageView image = viewHolder.getView(R.id.riv_image);
        ImageLoader.loadNetImage(image.getContext(), imageList.getImage(), R.mipmap.banner_default, image);
    }
}
