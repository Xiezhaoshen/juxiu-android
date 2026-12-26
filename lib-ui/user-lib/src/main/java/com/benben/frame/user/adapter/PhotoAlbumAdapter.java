package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.user.R;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class PhotoAlbumAdapter extends CommonQuickAdapter<String> {

    public PhotoAlbumAdapter() {
        super(R.layout.item_photo_album);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String s) {

        if (s.contains("mp4")){
            baseViewHolder.setVisible(R.id.iv_play,true);
        }else{
            baseViewHolder.setGone(R.id.iv_play,true);
        }

        ImageLoaderUtils.display(getContext(),baseViewHolder.getView(R.id.riv_image),s);
    }
}
