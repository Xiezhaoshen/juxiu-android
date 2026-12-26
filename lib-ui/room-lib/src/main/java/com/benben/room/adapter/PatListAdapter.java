package com.benben.room.adapter;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.room.R;
import com.benben.room.pop.RoomPatList;
import com.benben.room.widget.room.RoomDataManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class PatListAdapter extends BaseQuickAdapter<RoomPatList, BaseViewHolder> {
    private final int userIdentity;

    public PatListAdapter() {
        super(R.layout.item_pat_relation);
        userIdentity = RoomDataManager.getInstance().getRoomDetails().getUserIdentity();
        addChildClickViewIds(R.id.tv_delete, R.id.tv_start);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RoomPatList roomPatList) {
        String userName = roomPatList.getUserName();
        String relationName = roomPatList.getRelationName();
        baseViewHolder.setText(R.id.tv_title, String.format("%s的拍拍申请", userName));
        baseViewHolder.setText(R.id.tv_sub_title, String.format("拍卖关系“%s”", relationName));
        TextView tvDelete = baseViewHolder.getView(R.id.tv_delete);
        TextView tvPatStatus = baseViewHolder.getView(R.id.tv_pat_status);
        TextView tvStart = baseViewHolder.getView(R.id.tv_start);
        tvPatStatus.setVisibility(userIdentity == 2 ? VISIBLE : GONE);
        tvDelete.setVisibility(userIdentity == 2 ? GONE : VISIBLE);
        tvStart.setVisibility(userIdentity == 2 ? GONE : VISIBLE);
    }
}
