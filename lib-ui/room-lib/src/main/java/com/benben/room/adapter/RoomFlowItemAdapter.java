package com.benben.room.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.bean.RoomFlowItemBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;
import java.util.List;

/**
 * 房间流水
 */
public class RoomFlowItemAdapter extends BaseQuickAdapter<RoomFlowItemBean, BaseViewHolder> {
    public RoomFlowItemAdapter() {
        super(R.layout.item_room_flow);

    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RoomFlowItemBean roomFlowItemBean) {
        View view = viewHolder.getView(R.id.view);
        View iv = viewHolder.getView(R.id.iv);
        TextView tvContent = viewHolder.getView(R.id.tv_content);
        TextView tvSubTitle = viewHolder.getView(R.id.tv_sub_title);
        tvContent.setText(roomFlowItemBean.getContent());
        tvSubTitle.setText(roomFlowItemBean.getTitle());
        iv.setVisibility(roomFlowItemBean.isShowIcon() ? View.VISIBLE : View.GONE);
        int position = viewHolder.getLayoutPosition();
        if (position % 2 == 1) {
            view.setVisibility(View.GONE);
        } else {
            view.setVisibility(View.VISIBLE);
        }
    }

    public void setList(RoomFlowItemBean.RoomFlowData data) {
        List<RoomFlowItemBean> list = new ArrayList<>();
        list.add(new RoomFlowItemBean("今日房间流水", data.getDayDiamondNum(), true, "1"));
        list.add(new RoomFlowItemBean("昨日房间流水", data.getYesterDiamondNum(), true, "2"));
        list.add(new RoomFlowItemBean("上周房间流水", data.getLastWeekDiamondNum(), true, "4"));
        list.add(new RoomFlowItemBean("本周房间流水", data.getWeekDiamondNum(), true, "3"));
        list.add(new RoomFlowItemBean("上月房间流水", data.getLastMonthDiamondNum(), true, "6"));
        list.add(new RoomFlowItemBean("本月房间流水", data.getMonthDiamondNum(), true, "5"));
        setList(list);
    }
}
