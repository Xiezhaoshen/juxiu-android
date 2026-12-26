package com.benben.widget.selectimageview;

import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.widget.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/8
 * Time: 14:27
 * 项目名称：基础框架
 * 类名称：ImageAdapter
 */
public class SelectorImageAdapter extends CommonQuickAdapter<UpdatePhotoInfo> {
    SelectorItemBean config;

    public void setConfig(SelectorItemBean config) {
        this.config = config;
    }

    public SelectorImageAdapter() {
        super(R.layout.item_select_img);
        addChildClickViewIds(R.id.del_pic);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, UpdatePhotoInfo bean) {
        holder.setGone(R.id.del_pic, !config.isSelectorMode || bean.isAdd);
        holder.setGone(R.id.player, TextUtils.isEmpty(bean.getVideoUrl()));
        holder.setImageResource(R.id.del_pic, config.srcDelete);
        if (!config.isShowDelete) {
            holder.getView(R.id.del_pic).setVisibility(View.GONE);
        }
        RoundedImageView imageView = holder.getView(R.id.pic);
        if (config.cornerRadius != -1) imageView.setCornerRadius(config.cornerRadius);
        if (bean.isAdd)
            imageView.setImageResource(config.srcAdd);
        else {
            if (TextUtils.isEmpty(bean.localPath)) {
                ImageLoader.loadNetImage(getContext(), bean.netPath, R.mipmap.ic_default_wide, imageView);
            } else {
                ImageLoader.location(getContext(), imageView, bean.localPath, R.mipmap.ic_default_wide);
            }
        }
    }
}
