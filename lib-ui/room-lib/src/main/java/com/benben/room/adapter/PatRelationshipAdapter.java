package com.benben.room.adapter;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.bean.RelationListBean;
import com.benben.room.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class PatRelationshipAdapter extends BaseQuickAdapter<RelationListBean, BaseViewHolder> {
    public PatRelationshipAdapter() {
        super(R.layout.item_pat_relationship);
        addChildClickViewIds(R.id.iv_delete);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RelationListBean relationListBean) {
        TextView tvContent = baseViewHolder.getView(R.id.tv_content);
        ImageView ivDelete = baseViewHolder.getView(R.id.iv_delete);
        tvContent.setText(relationListBean.getName());
        ivDelete.setVisibility(relationListBean.isCustom() ? VISIBLE : GONE);
        baseViewHolder.itemView.setSelected(relationListBean.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RelationListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            holder.getView(R.id.tv_content).setSelected(item.isSelect());
        }
    }

    public void setSelected(int position) {
        for (int i = 0; i < getData().size(); i++) {
            RelationListBean relationListBean = getData().get(i);
            relationListBean.setSelect(i == position);
        }
        notifyDataSetChanged();
    }
    public RelationListBean getSelected(){
        for (int i = 0; i < getData().size(); i++) {
            RelationListBean relationListBean = getData().get(i);
            if (relationListBean.isSelect()){
                return relationListBean;
            }
        }
        return null;
    }
}
