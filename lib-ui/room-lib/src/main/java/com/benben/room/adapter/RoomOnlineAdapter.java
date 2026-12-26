package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.manager.AccountManger;
import com.benben.room.R;
import com.benben.room.bean.OnlineListBean;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.ArrayList;

public class RoomOnlineAdapter extends BaseQuickAdapter<OnlineListBean, BaseViewHolder> {
    private final int userIdentity;
    private boolean isShowInvite;

    public RoomOnlineAdapter(int userIdentity, RoomSeatBean roomSeat) {
        super(R.layout.item_room_user);
        this.userIdentity = userIdentity;
        isShowInvite = roomSeat == null && RoomDataManager.getInstance().getRoomDetails().getRoomType() == 1;
        addChildClickViewIds(R.id.iv_avatar, R.id.tv_apply_wheat);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, OnlineListBean onlineListBean) {
        ImageView ivAvatar = viewHolder.getView(R.id.iv_avatar);
        TextView tvNickName = viewHolder.getView(R.id.tv_nick_name);
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        LinearLayout llUserManager = viewHolder.getView(R.id.ll_user_manager);
        ImageView tvAdminTips = viewHolder.getView(R.id.tv_admin_tips);
        TextView tvApplyWheat = viewHolder.getView(R.id.tv_apply_wheat);
        TextView tvWheatName = viewHolder.getView(R.id.tv_wheat_name);
        TextView tvKing = viewHolder.getView(R.id.tv_king);
        tvKing.setVisibility(ObjectUtils.isNotEmpty(onlineListBean.getKingName()) ? View.VISIBLE : View.GONE);
        tvKing.setText(onlineListBean.getKingName());
        UserDetailsLabelView userDetailsLabelView = viewHolder.getView(R.id.user_details_label_view);
        ImageLoader.loadNetImage(getContext(), onlineListBean.getAvatar(), R.mipmap.ava_default, ivAvatar);
        tvNickName.setText(onlineListBean.getNickname());
        ivSex.setVisibility(onlineListBean.getSex() > 0 ? View.VISIBLE : View.GONE);
        ivSex.setImageResource(onlineListBean.getSex() == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
        int barleyNum = onlineListBean.getBarleyNum();
        int userIdentity = onlineListBean.getUserIdentity();
        if (barleyNum > -1) {
            tvWheatName.setText(String.format("%s号麦", barleyNum));
            tvWheatName.setVisibility(View.VISIBLE);
            tvApplyWheat.setVisibility(View.GONE);
        } else {
            tvWheatName.setVisibility(View.GONE);
            if (!AccountManger.getInstance().getUserInfo().getUserId().equals(onlineListBean.getUserId())) {
                tvApplyWheat.setVisibility(this.userIdentity == 2 || isShowInvite ? View.GONE : View.VISIBLE);
            } else {
                tvApplyWheat.setVisibility(View.GONE);
            }
        }
        if (userIdentity == 1) {
            tvAdminTips.setVisibility(View.VISIBLE);
        } else {
            tvAdminTips.setVisibility(View.GONE);
        }
        ArrayList<UserDetailsLabelView.LabelItem> objects = new ArrayList<>();
        String peerageImage = onlineListBean.getPeerageImage();
        if (ObjectUtils.isNotEmpty(peerageImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, peerageImage));
        }
        String wealthImage = onlineListBean.getWealthImage();
        if (ObjectUtils.isNotEmpty(wealthImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, wealthImage));
        }
        String charmImage = onlineListBean.getCharmImage();
        if (ObjectUtils.isNotEmpty(charmImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, charmImage));
        }

        userDetailsLabelView.refreshItems(objects);
    }
}
