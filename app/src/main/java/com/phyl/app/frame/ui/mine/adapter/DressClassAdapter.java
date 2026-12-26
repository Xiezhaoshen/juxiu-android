package com.phyl.app.frame.ui.mine.adapter;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.frame.bean.DressHomeListBean;
import com.phyl.app.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class DressClassAdapter extends BaseQuickAdapter<DressHomeListBean, BaseViewHolder> {
    public DressClassAdapter() {
        super(R.layout.item_dress_class_content);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, DressHomeListBean dressHomeListBean) {
        ImageView ivClassTips = baseViewHolder.getView(R.id.iv_class_tips);
        TextView tvDressName = baseViewHolder.getView(R.id.tv_class_name);
        tvDressName.setText(dressHomeListBean.getTypeName());
        ImageLoader.loadNetImage(ivClassTips.getContext(), dressHomeListBean.getTypeImage(), R.mipmap.ic_default_wide, ivClassTips);
    }
}
