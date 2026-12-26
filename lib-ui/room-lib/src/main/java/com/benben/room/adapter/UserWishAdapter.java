package com.benben.room.adapter;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.WishListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

/**
 * 用户查看心愿单
 */
public class UserWishAdapter extends BaseQuickAdapter<WishListBean, BaseViewHolder> {
    public UserWishAdapter() {
        super(R.layout.item_wish_user);
        addChildClickViewIds(R.id.tv_send);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, WishListBean wishListDTO) {
        RoundedImageView ivImage = viewHolder.getView(R.id.iv_image);
        ImageLoader.loadNetImage(ivImage.getContext(), wishListDTO.getImage(), ivImage);
        TextView tvName = viewHolder.getView(R.id.tv_name);
        TextView tvCount = viewHolder.getView(R.id.tv_count);
        tvName.setText(wishListDTO.getName());
        String goodsNum = wishListDTO.getNowNum();
        String finishGoodsNum = wishListDTO.getWishNum();
        tvCount.setText(String.format("%s/%s", goodsNum, finishGoodsNum));
    }
}
