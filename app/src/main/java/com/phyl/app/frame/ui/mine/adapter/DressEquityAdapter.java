package com.phyl.app.frame.ui.mine.adapter;

import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class DressEquityAdapter extends BaseQuickAdapter<DressListBean, BaseViewHolder> {
    public DressEquityAdapter() {
        super(R.layout.item_dress_equity);
        addChildClickViewIds(R.id.iv_dress_tips);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, DressListBean data) {
        viewHolder.getView(R.id.iv_dress_tips).setVisibility(View.VISIBLE);
        String image = data.getImage();
        ImageView svgaImageView = viewHolder.getView(R.id.iv_dress_img);
        ImageLoader.loadNetImage(svgaImageView.getContext(), image, R.mipmap.ic_default_wide, svgaImageView);
        viewHolder.setText(R.id.tv_gift_name, data.getName());
        viewHolder.setText(R.id.tv_rose_num, data.getPrice() + "星币");
        int isAttired = data.getIsAttired();
    }
}
