package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.GiftListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.List;

/**
 * 添加心愿单
 */
public class WishGiftListAdapter extends BaseQuickAdapter<GiftListBean, BaseViewHolder> {
    public WishGiftListAdapter() {
        super(R.layout.item_wish_gift);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, GiftListBean giftListBean) {
        RoundedImageView ivImage = viewHolder.getView(R.id.iv_image);
        ImageLoader.loadNetImage(ivImage.getContext(), giftListBean.getImage(), ivImage);
        viewHolder.setText(R.id.tv_name, giftListBean.getName());
        viewHolder.setText(R.id.tv_rose_num, giftListBean.getPrice() + "星币");
        viewHolder.getView(R.id.cl_content).setSelected(giftListBean.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, GiftListBean item, @NonNull List<?> payloads) {
        if (payloads.isEmpty()) {
            super.convert(holder, item, payloads);
        } else {
            holder.getView(R.id.cl_content).setSelected(item.isSelect());
        }
    }

    public void setSelect(int position) {
        for (int a = 0; a < getData().size(); a++) {
            boolean select = getData().get(a).isSelect();
            if (select) {
                getData().get(a).setSelect(false);
                notifyItemChanged(a, "select");
                break;
            }
        }
        GiftListBean giftListBean = getData().get(position);
        giftListBean.setSelect(true);
        notifyItemChanged(position, "select");
    }

    public GiftListBean getSelectItem() {
        for (GiftListBean datum : getData()) {
            if (datum.isSelect()) {
                return datum;
            }
        }
        return null;
    }
}
