package com.benben.room.adapter;

import android.graphics.Typeface;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RoomTypeBean;
import com.benben.room.bean.SelectRoomTypeBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class SelectRoomTypeContentAdapter extends BaseQuickAdapter<RoomTypeBean.DirectTypeListDTO, BaseViewHolder> {

    public SelectRoomTypeContentAdapter() {
        super(R.layout.item_room_type_content);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomTypeBean.DirectTypeListDTO roomTypeBean) {
        String content = roomTypeBean.getTitle();
        boolean selected = roomTypeBean.isSelected();
        TextView tvContent = viewHolder.getView(R.id.tv_content);
        tvContent.setText(content);
        tvContent.setSelected(selected);
    }

    @Override
    public void onBindViewHolder(@NonNull BaseViewHolder holder, int position, @NonNull List<Object> payloads) {
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
        } else {
            boolean selected = getData().get(position).isSelected();
            TextView tvContent = holder.getView(R.id.tv_content);
            tvContent.setTypeface(selected ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            tvContent.setSelected(selected);
        }
    }
}
