package com.benben.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.GameCategoriesBean;
import com.benben.widget.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.List;

public class HomeGameMoreAdapter extends BaseQuickAdapter<GameCategoriesBean, BaseViewHolder> {

    public HomeGameMoreAdapter() {
        super(R.layout.item_home_game);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, GameCategoriesBean item) {
        View view = baseViewHolder.getView(R.id.cl_content);
        TextView tvGameName = baseViewHolder.getView(R.id.tv_game_name);
        RoundedImageView ivCover = baseViewHolder.getView(R.id.iv_cover);
        ImageLoader.loadNetImage(ivCover.getContext(), item.getIcon(), R.mipmap.banner_default, ivCover);
        tvGameName.setText(item.getName());
        view.setSelected(item.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, GameCategoriesBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        View view = holder.getView(R.id.cl_content);
        view.setSelected(item.isSelect());
    }

    public GameCategoriesBean setSelectItem(int position) {
        List<GameCategoriesBean> data = getData();
        for (int i = 0; i < data.size(); i++) {
            GameCategoriesBean gameCategoriesBean = data.get(i);
            if(gameCategoriesBean.isSelect()){
                gameCategoriesBean.setSelect(false);
                notifyItemChanged(i,"update");
                break;
            }
        }
        GameCategoriesBean item = getItem(position);
        item.setSelect(true);
        notifyItemChanged(position,"update");
        return item;
    }
}
