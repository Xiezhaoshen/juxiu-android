package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.GameListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class GameAdapter extends BaseQuickAdapter<GameListBean, BaseViewHolder> {
    public GameAdapter() {
        super(R.layout.item_game);
        addChildClickViewIds(R.id.iv_game);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, GameListBean gameListBean) {
        RoundedImageView view = baseViewHolder.getView(R.id.iv_game);
        ImageLoader.loadNetImage(getContext(), gameListBean.getIcon(), view);
        baseViewHolder.setText(R.id.tv_game, gameListBean.getName());
    }
}
