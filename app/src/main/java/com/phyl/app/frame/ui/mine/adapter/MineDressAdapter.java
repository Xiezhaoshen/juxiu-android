package com.phyl.app.frame.ui.mine.adapter;

import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class MineDressAdapter extends BaseQuickAdapter<DressListBean, BaseViewHolder> {

    public MineDressAdapter() {
        super(R.layout.item_mine_dress);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, DressListBean data) {
        ImageView iv = viewHolder.getView(R.id.iv);
        ImageLoader.loadNetImage(iv.getContext(), data.getImage(), R.mipmap.ic_default_wide, iv);
    }
}
