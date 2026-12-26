package com.phyl.app.frame.ui.home.fragment.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.phyl.app.R;
import com.benben.bean.RoomTagBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class HomeAllTabAdapter extends BaseQuickAdapter<RoomTagBean, BaseViewHolder> {
    public HomeAllTabAdapter() {
        super(R.layout.item_home_amuse_tab);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomTagBean roomTagBean) {
        TextView tvTitle = viewHolder.getView(R.id.tv_title);
        tvTitle.setSelected(roomTagBean.isSelected());
        tvTitle.setText(roomTagBean.getName());
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomTagBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        TextView tvTitle = holder.getView(R.id.tv_title);
        tvTitle.setSelected(item.isSelected());
    }
    public void setSelected(int position) {
        for (int i = 0; i < getData().size(); i++) {
            RoomTagBean roomTagBean = getData().get(i);
            if (i == position) {
                roomTagBean.setSelected(true);
            } else {
                roomTagBean.setSelected(false);
            }
            notifyItemChanged(i, "select");
        }
    }
}
