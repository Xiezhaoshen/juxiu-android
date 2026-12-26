package com.benben.frame.base.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomFriendStatusBean;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.List;

public class RoomFriendSelectAdapter extends BaseQuickAdapter<RoomSeatBean, BaseViewHolder> {
    private OnSelectFriendListener listener;

    public RoomFriendSelectAdapter() {
        super(R.layout.item_room_friend_select);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RoomSeatBean item) {
        String avatar = item.getAvatar();
        RoundedImageView ivAvatar = baseViewHolder.getView(R.id.iv_avatar);
        TextView tvName = baseViewHolder.getView(R.id.tv_name);
        ImageView ivSelect = baseViewHolder.getView(R.id.iv_select);
        LinearLayout llSelectFriend = baseViewHolder.getView(R.id.ll_select_friend);
        TextView tvRelaName = baseViewHolder.getView(R.id.tv_rela_name);
        TextView tvSelectName = baseViewHolder.getView(R.id.tv_select_name);
        ImageLoader.loadNetImage(getContext(), avatar, R.mipmap.ava_default, ivAvatar);
        tvName.setText(item.getNickname());
        RoomFriendStatusBean roomFriendStatusBean = item.getRoomFriendStatusBean();
        if (roomFriendStatusBean == null) {
            llSelectFriend.setVisibility(View.VISIBLE);
            tvSelectName.setText("请选择挚友关系");
            ivSelect.setVisibility(View.VISIBLE);
            tvRelaName.setVisibility(View.GONE);
        } else {
            int applyStatus = roomFriendStatusBean.getApplyStatus();
            String relationName = roomFriendStatusBean.getRelationName();
            if (applyStatus == 1) {
                llSelectFriend.setVisibility(View.GONE);
                tvRelaName.setVisibility(View.VISIBLE);
                tvRelaName.setText(relationName);
            } else if (applyStatus == 0) {
                llSelectFriend.setVisibility(View.VISIBLE);
                tvRelaName.setVisibility(View.GONE);
                ivSelect.setVisibility(View.GONE);
                tvSelectName.setText("申请中");
            } else {
                llSelectFriend.setVisibility(View.VISIBLE);
                ivSelect.setVisibility(View.VISIBLE);
                tvSelectName.setText(applyStatus == -1 ? relationName : "请选择挚友关系");
                tvRelaName.setVisibility(View.GONE);
            }
        }
        if (llSelectFriend.getVisibility() == View.VISIBLE && ivSelect.getVisibility() == View.VISIBLE) {
            llSelectFriend.setOnClickListener(v -> {
                if (listener != null) {
                    listener.selectFriend(baseViewHolder.getLayoutPosition(), item);
                }
            });
        } else {
            llSelectFriend.setOnClickListener(null);
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, RoomSeatBean item, @NonNull List<?> payloads) {
        if (!payloads.isEmpty()) {
            ImageView ivSelect = holder.getView(R.id.iv_select);
            LinearLayout llSelectFriend = holder.getView(R.id.ll_select_friend);
            TextView tvRelaName = holder.getView(R.id.tv_rela_name);
            TextView tvSelectName = holder.getView(R.id.tv_select_name);
            RoomFriendStatusBean roomFriendStatusBean = item.getRoomFriendStatusBean();
            if (roomFriendStatusBean == null) {
                llSelectFriend.setVisibility(View.VISIBLE);
                tvSelectName.setText("请选择挚友关系");
                ivSelect.setVisibility(View.VISIBLE);
                tvRelaName.setVisibility(View.GONE);
            } else {
                int applyStatus = roomFriendStatusBean.getApplyStatus();
                String relationName = roomFriendStatusBean.getRelationName();
                if (applyStatus == 1) {
                    llSelectFriend.setVisibility(View.GONE);
                    tvRelaName.setVisibility(View.VISIBLE);
                    tvRelaName.setText(relationName);
                } else if (applyStatus == 0) {
                    llSelectFriend.setVisibility(View.VISIBLE);
                    tvRelaName.setVisibility(View.GONE);
                    ivSelect.setVisibility(View.GONE);
                    tvSelectName.setText("申请中");
                } else {
                    llSelectFriend.setVisibility(View.VISIBLE);
                    ivSelect.setVisibility(View.VISIBLE);
                    tvSelectName.setText(applyStatus == -1 ? relationName : "请选择挚友关系");
                    tvRelaName.setVisibility(View.GONE);
                }
            }
            if (llSelectFriend.getVisibility() == View.VISIBLE && ivSelect.getVisibility() == View.VISIBLE) {
                llSelectFriend.setOnClickListener(v -> {
                    if (listener != null) {
                        listener.selectFriend(holder.getLayoutPosition(), item);
                    }
                });
            } else {
                llSelectFriend.setOnClickListener(null);
            }
        }
    }

    public void setOnSelectFriendListener(OnSelectFriendListener listener) {
        this.listener = listener;
    }

    public interface OnSelectFriendListener {
        void selectFriend(int position, RoomSeatBean item);
    }
}
