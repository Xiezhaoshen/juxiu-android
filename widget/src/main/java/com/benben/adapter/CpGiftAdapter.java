package com.benben.adapter;

import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.GiftListBean;
import com.benben.widget.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class CpGiftAdapter extends BaseQuickAdapter<GiftListBean, BaseViewHolder> {
    public CpGiftAdapter() {
        super(R.layout.item_gift);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, GiftListBean giftListBean) {
        ImageView view = viewHolder.getView(R.id.iv_image);
        ImageLoader.loadNetImage(view.getContext(), giftListBean.getImage(), view);
        viewHolder.setText(R.id.tv_name, giftListBean.getName());
        viewHolder.setText(R.id.tv_price, giftListBean.getPrice() + "星币");
        viewHolder.itemView.setSelected(giftListBean.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, GiftListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            holder.itemView.setSelected(item.isSelect());
        }
    }

    public void setSelected(int position) {
        for (int i = 0; i < getData().size(); i++) {
            boolean select = getData().get(i).isSelect();
            if (select) {
                getData().get(i).setSelect(false);
                notifyItemChanged(i, "select");
                break;
            }
        }
        GiftListBean giftListBean = getData().get(position);
        giftListBean.setSelect(true);
        notifyItemChanged(position, "select");
    }
    public GiftListBean getSelectGift(){
        for (int i = 0; i < getData().size(); i++) {
            boolean select = getData().get(i).isSelect();
            if (select) {
                return getData().get(i);
            }
        }
        return null;
    }
}
