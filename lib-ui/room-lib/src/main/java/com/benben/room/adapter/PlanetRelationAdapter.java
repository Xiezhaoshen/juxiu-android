package com.benben.room.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.bean.RelationListBean;
import com.benben.room.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class PlanetRelationAdapter extends BaseQuickAdapter<RelationListBean, BaseViewHolder> {
    public PlanetRelationAdapter() {
        super(R.layout.item_planet_relation);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RelationListBean relationListBean) {
        TextView tvTitle = baseViewHolder.getView(R.id.tv_title);
        tvTitle.setText(relationListBean.getName());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RelationListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (payloads.contains("select")) {
            holder.getView(R.id.tv_title).setSelected(item.isSelect());
        }
    }

    public void setSelect(int position) {
        for (int i = 0; i < getData().size(); i++) {
            if (getData().get(i).isSelect()) {
                getData().get(i).setSelect(false);
                notifyItemChanged(i, "select");
                break;
            }
        }
        getData().get(position).setSelect(true);
        notifyItemChanged(position, "select");
    }

    public RelationListBean getSelect() {
        for (int i = 0; i < getData().size(); i++) {
            if (getData().get(i).isSelect()) {
                return getData().get(i);
            }
        }
        return null;
    }
}
