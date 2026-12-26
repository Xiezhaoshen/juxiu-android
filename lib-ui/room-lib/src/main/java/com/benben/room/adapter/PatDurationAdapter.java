package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.bean.PatDurationListBean;
import com.benben.room.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class PatDurationAdapter extends BaseQuickAdapter<PatDurationListBean, BaseViewHolder> {
    public PatDurationAdapter() {
        super(R.layout.item_pat_relationship);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, PatDurationListBean patDurationListBean) {
        String minuteNum = patDurationListBean.getMinuteNum();
        baseViewHolder.setText(R.id.tv_content, "-1".equals(minuteNum) ? "永久" : String.format("%s天", minuteNum));
        baseViewHolder.itemView.setSelected(patDurationListBean.isSelect());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, PatDurationListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            holder.getView(R.id.tv_content).setSelected(item.isSelect());
        }
    }

    public void setSelected(int position) {
        for (int i = 0; i < getData().size(); i++) {
            PatDurationListBean relationListBean = getData().get(i);
            relationListBean.setSelect(i == position);
        }
        notifyDataSetChanged();
    }

    public PatDurationListBean getSelected() {
        for (int i = 0; i < getData().size(); i++) {
            PatDurationListBean relationListBean = getData().get(i);
            if (relationListBean.isSelect()) {
                return relationListBean;
            }
        }
        return null;
    }
}
