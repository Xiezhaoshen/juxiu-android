package com.benben.frame.user.adapter;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.user.R;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import org.jetbrains.annotations.NotNull;

public class DynamicImageAdapter extends CommonQuickAdapter<String> {

    public DynamicImageAdapter() {
        super(R.layout.item_dynamic_image);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder baseViewHolder, String s) {
        RoundedImageView rivImage = baseViewHolder.getView(R.id.riv_image);
        ImageLoaderUtils.display(getContext(),rivImage,s);
    }
}
