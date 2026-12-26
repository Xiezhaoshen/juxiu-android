package com.benben.frame.user.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.UserPatListBean;
import com.benben.frame.user.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

/**
 * 创建日期   2025/3/15 11:44
 *
 * @author bcai
 * @类说明
 */
public class UserFriendPatAdapter extends BaseQuickAdapter<UserPatListBean, BaseViewHolder> {
    public UserFriendPatAdapter() {
        super(R.layout.item_user_pat_child);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, UserPatListBean data) {
        TextView tvFriendLevel = viewHolder.getView(R.id.tv_friend_level);
        String relationName = data.getRelationName();
        tvFriendLevel.setText(relationName);
        RoundedImageView ivHeader = viewHolder.getView(R.id.iv_header);
        ImageLoader.loadNetImage(ivHeader.getContext(), data.getUserAvatar(), R.mipmap.ava_default, ivHeader);
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        int userSex = data.getUserSex();
        if (userSex > 0) {
            ivSex.setVisibility(View.VISIBLE);
            ivSex.setImageResource(userSex == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
        } else {
            ivSex.setVisibility(View.GONE);
        }
        TextView tvFriendName = viewHolder.getView(R.id.tv_friend_name);
        tvFriendName.setText(data.getUserName());
        TextView tvPatPrice = viewHolder.getView(R.id.tv_pat_price);
        TextView tvFriendTime = viewHolder.getView(R.id.tv_friend_time);
        tvPatPrice.setText(String.format("%s星币", data.getIntegralNum()));
        String expireTime = data.getExpireTime();
        tvFriendTime.setText(String.format("%s到期", expireTime));
    }
}
