package com.example.family_lib.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyRoomListBean;
import com.makeramen.roundedimageview.RoundedImageView;

public class FamilyRoomFlowAdapter extends BaseQuickAdapter<FamilyRoomListBean, BaseViewHolder> {
    public FamilyRoomFlowAdapter() {
        super(R.layout.item_family_room_flow);
        addChildClickViewIds(R.id.tv_total_flow);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, FamilyRoomListBean item) {
        RoundedImageView ivCover = baseViewHolder.getView(R.id.iv_cover);
        RoundedImageView ivAvatar = baseViewHolder.getView(R.id.iv_avatar);
        TextView tvRoomTitle = baseViewHolder.getView(R.id.tv_room_title);
        TextView tvUserName = baseViewHolder.getView(R.id.tv_user_name);
        TextView tvDayFlow = baseViewHolder.getView(R.id.tv_day_flow);
        TextView tvWeekFlow = baseViewHolder.getView(R.id.tv_week_flow);
        TextView tvLastWeekFlow = baseViewHolder.getView(R.id.tv_last_week_flow);
        TextView tvMonthFlow = baseViewHolder.getView(R.id.tv_month_flow);
        TextView tvLastMonthFlow = baseViewHolder.getView(R.id.tv_last_month_flow);
        TextView tvTotalFlow = baseViewHolder.getView(R.id.tv_total_flow);
        String image = item.getImage();
        ImageLoader.loadNetImage(getContext(), image, ivCover);
        String userAvatar = item.getUserAvatar();
        ImageLoader.loadNetImage(getContext(), userAvatar, ivAvatar);
        tvRoomTitle.setText(item.getTitle());
        tvUserName.setText(item.getUserName());
        tvDayFlow.setText(item.getDayIntegralNum());
        tvWeekFlow.setText(item.getWeekIntegralNum());
        tvLastWeekFlow.setText(item.getLastWeekIntegralNum());
        tvMonthFlow.setText(item.getMonthIntegralNum());
        tvLastMonthFlow.setText(item.getLastMonthIntegralNum());
        tvTotalFlow.setText(item.getIntegralNum());
    }
}
