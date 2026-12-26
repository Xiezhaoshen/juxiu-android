package com.benben.frame.dynamic.adapter;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.dynamic.R;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import org.jetbrains.annotations.NotNull;

public class DynamicImageAdapter extends CommonQuickAdapter<String> {

    public DynamicImageAdapter() {
        super(R.layout.item_dynamic_image1);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder baseViewHolder, String s) {
        RoundedImageView rivImage = baseViewHolder.getView(R.id.riv_image);
        ImageLoader.loadNetImage(rivImage.getContext(), s, R.mipmap.banner_default, rivImage);
    }
}
