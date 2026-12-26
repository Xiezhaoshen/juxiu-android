package com.phyl.app.frame.ui.home.activity.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.GameCategoriesBean;
import com.phyl.app.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class SearchGameAdapter extends BaseQuickAdapter<GameCategoriesBean, BaseViewHolder> {
    public SearchGameAdapter() {
        super(R.layout.item_search_game);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, GameCategoriesBean item) {
        TextView tvGameName = viewHolder.getView(com.benben.widget.R.id.tv_game_name);
        RoundedImageView ivCover = viewHolder.getView(com.benben.widget.R.id.iv_cover);
        ImageLoader.loadNetImage(ivCover.getContext(), item.getIcon(), com.benben.widget.R.mipmap.banner_default, ivCover);
        tvGameName.setText(item.getName());
    }
}
