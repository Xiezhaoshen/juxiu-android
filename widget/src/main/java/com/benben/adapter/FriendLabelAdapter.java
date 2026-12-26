package com.benben.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.bean.RelationListBean;
import com.benben.widget.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class FriendLabelAdapter extends BaseQuickAdapter<RelationListBean, BaseViewHolder> {
    public FriendLabelAdapter() {
        super(R.layout.item_friend_label);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RelationListBean relationListBean) {
        TextView tvContent = viewHolder.getView(R.id.tv_content);
        String name = relationListBean.getName();
        tvContent.setText(name);
        tvContent.setSelected(relationListBean.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RelationListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            holder.getView(R.id.tv_content).setSelected(item.isSelect());
        }
    }

    public void setSelect(int position) {
        List<RelationListBean> data = getData();
        for (int i = 0; i < data.size(); i++) {
            boolean select = data.get(i).isSelect();
            if (select) {
                data.get(i).setSelect(false);
                notifyItemChanged(i, "select");
                break;
            }
        }
        RelationListBean relationListBean = getItem(position);
        relationListBean.setSelect(true);
        notifyItemChanged(position, "select");
    }
    public RelationListBean getSelectItem(){
        for (RelationListBean relationListBean : getData()) {
            if (relationListBean.isSelect()) {
                return relationListBean;
            }
        }
        return null;
    }
}
