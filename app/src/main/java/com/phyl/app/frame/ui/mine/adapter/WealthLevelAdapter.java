package com.phyl.app.frame.ui.mine.adapter;

import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.ui.mine.bean.WealthDetailsBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class WealthLevelAdapter extends BaseQuickAdapter<WealthDetailsBean.EquitiesListDTO, BaseViewHolder> {
    public WealthLevelAdapter() {
        super(R.layout.item_wealth_level);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, WealthDetailsBean.EquitiesListDTO data) {
        String image = data.getImage();
        ImageView ivWealthLevel = viewHolder.getView(R.id.iv_wealth_level);
        ImageLoader.loadNetImage(ivWealthLevel.getContext(), image, ivWealthLevel);
        viewHolder.setText(R.id.tv_wealth_title, data.getTitle());
        viewHolder.setText(R.id.tv_wealth_level, data.getMessage());

        int isUnlock = data.getIsUnlock();
        viewHolder.setText(R.id.tv_wealth_lock, isUnlock == 1 ? "已解锁" : "未解锁");

        viewHolder.setGone(R.id.view_lock, isUnlock == 1 ? true : false);
        viewHolder.setGone(R.id.iv_lock, isUnlock == 1 ? true : false);
    }
}
