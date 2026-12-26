package com.benben.room.adapter;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.GameListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.List;

public class AdminGameAdapter extends BaseQuickAdapter<GameListBean, BaseViewHolder> {
    public AdminGameAdapter() {
        super(R.layout.item_game_list);
        addChildClickViewIds(R.id.iv_switch, R.id.iv_game);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, GameListBean gameListBean) {
        RoundedImageView ivGame = baseViewHolder.getView(R.id.iv_game);
        TextView tvGame = baseViewHolder.getView(R.id.tv_game);
        ImageView ivSwitch = baseViewHolder.getView(R.id.iv_switch);
//        ivGame.setImageResource(gameListBean.getImage());
        tvGame.setText(gameListBean.getName());
//        ivSwitch.setSelected(gameListBean.isOpen());
    }
}
