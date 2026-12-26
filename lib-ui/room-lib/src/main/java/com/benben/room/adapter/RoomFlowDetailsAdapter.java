package com.benben.room.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RoomWaterListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * 流水详情列表
 */
public class RoomFlowDetailsAdapter extends BaseQuickAdapter<RoomWaterListBean, BaseViewHolder> {
    public RoomFlowDetailsAdapter() {
        super(R.layout.item_flow_details);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomWaterListBean item) {
        TextView tvUserId = viewHolder.getView(R.id.tv_user_id);
        TextView tvUserName = viewHolder.getView(R.id.tv_user_name);
        TextView tvFlow = viewHolder.getView(R.id.tv_flow);
        String nickname = item.getNickname();
        tvUserName.setText(nickname);
        tvUserId.setText(item.getShowId());
        tvFlow.setText(item.getDiamondNum());
    }
}
