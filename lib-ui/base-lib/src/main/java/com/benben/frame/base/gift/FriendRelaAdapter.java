package com.benben.frame.base.gift;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.bean.RelationListBean;
import com.benben.frame.base.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class FriendRelaAdapter extends BaseQuickAdapter<RelationListBean, BaseViewHolder> {
    public FriendRelaAdapter() {
        super(R.layout.item_friend_rela);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RelationListBean relationListBean) {
        TextView tvContent = baseViewHolder.getView(R.id.tv_content);
        tvContent.setText(relationListBean.getName());
        tvContent.setSelected(relationListBean.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RelationListBean item, @NonNull List<?> payloads) {
        TextView tvContent = holder.getView(R.id.tv_content);
        tvContent.setSelected(item.isSelect());
    }

    public RelationListBean setSelectItem(int position) {
        for (RelationListBean datum : getData()) {
            boolean select = datum.isSelect();
            if (select) {
                datum.setSelect(false);
                notifyItemChanged(position, "selectItem");
                break;
            }
        }
        RelationListBean item = getItem(position);
        item.setSelect(true);
        notifyItemChanged(position, "selectItem");
        return item;
    }

    public RelationListBean getSelectItem() {
        for (RelationListBean datum : getData()) {
            if (datum.isSelect()) {
                return datum;
            }
        }
        return null;
    }
}
