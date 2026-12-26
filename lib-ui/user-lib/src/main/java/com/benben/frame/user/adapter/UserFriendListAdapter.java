package com.benben.frame.user.adapter;

import static com.benben.bean.UserFriendInfoBean.TYPE_FRIEND;
import static com.benben.bean.UserFriendInfoBean.TYPE_FRIEND_LOCK;
import static com.benben.bean.UserFriendInfoBean.TYPE_NORMAL;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.user.R;
import com.benben.bean.UserFriendInfoBean;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class UserFriendListAdapter extends BaseMultiItemQuickAdapter<UserFriendInfoBean.FriendListDTO, BaseViewHolder> {


    public UserFriendListAdapter() {
        addItemType(TYPE_NORMAL, R.layout.item_user_friend_child_normal);
        addItemType(TYPE_FRIEND, R.layout.item_user_friend_child);
        addItemType(TYPE_FRIEND_LOCK, R.layout.item_user_friend_child_lock);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, UserFriendInfoBean.FriendListDTO friendListDTO) {
        int itemViewType = getItemViewType(viewHolder.getLayoutPosition());
        switch (itemViewType) {
            case TYPE_FRIEND:
                TextView tvFriendLevel = viewHolder.getView(R.id.tv_friend_level);
                TextView tvFriendName = viewHolder.getView(R.id.tv_friend_name);
                TextView tvFriendTime = viewHolder.getView(R.id.tv_friend_time);
                ImageView ivSex = viewHolder.getView(R.id.iv_sex);
                tvFriendLevel.setText(String.format("Lv.%s%s", friendListDTO.getGrade(), friendListDTO.getRelationName()));
                RoundedImageView ivHeader = viewHolder.getView(R.id.iv_header);
                ImageLoader.loadNetImage(ivHeader.getContext(), friendListDTO.getUserAvatar(), ivHeader);
                tvFriendName.setText(friendListDTO.getUserName());
                tvFriendTime.setText(String.format("一起%s天", friendListDTO.getDayNum()));
                int userSex = friendListDTO.getUserSex();
                if (userSex > 0) {
                    ivSex.setVisibility(View.VISIBLE);
                    ivSex.setImageResource(userSex == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
                } else {
                    ivSex.setVisibility(View.GONE);
                }
                break;
        }
    }
}
