package com.benben.room.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.WishListBean;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

/**
 * 主播端心愿单列表
 */
public class WishListAdapter extends BaseMultiItemQuickAdapter<WishListBean, BaseViewHolder> {

    public WishListAdapter() {
        addItemType(WishListBean.TYPE_EMPTY, R.layout.item_wish_empty);
        addItemType(WishListBean.TYPE_NORMAL, R.layout.item_wish);
        addChildClickViewIds(R.id.fl_delete_wish, R.id.cl_content);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, WishListBean wishListBean) {
        int itemViewType = getItemViewType(viewHolder.getLayoutPosition());
        if (itemViewType == WishListBean.TYPE_EMPTY) {
        } else if (itemViewType == WishListBean.TYPE_NORMAL) {
            RoundedImageView view = viewHolder.getView(R.id.iv_image);
            TextView tvName = viewHolder.getView(R.id.tv_name);
            TextView tvCount = viewHolder.getView(R.id.tv_count);
            ImageLoader.loadNetImage(view.getContext(), wishListBean.getImage(), view);
            tvName.setText(wishListBean.getName());
            String goodsNum = wishListBean.getNowNum();
            String finishGoodsNum = wishListBean.getWishNum();
            tvCount.setText(String.format("%s/%s", goodsNum, finishGoodsNum));
        }
    }
}
