package com.benben.room.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.bean.RoomTagBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class RoomLabelAdapter extends BaseQuickAdapter<RoomTagBean, BaseViewHolder> {
    public RoomLabelAdapter() {
        super(R.layout.item_select_label);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomTagBean data) {
        TextView tvContent = viewHolder.getView(R.id.tv_content);
        tvContent.setText(data.getTagsTitle());
        tvContent.setSelected(data.isSelected());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomTagBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        TextView tvContent = holder.getView(R.id.tv_content);
        tvContent.setSelected(item.isSelected());
    }

    public void setSelected(int position) {
        for (int i = 0; i < getData().size(); i++) {
            getData().get(i).setSelected(i == position);
        }
        notifyDataSetChanged();
    }
}
