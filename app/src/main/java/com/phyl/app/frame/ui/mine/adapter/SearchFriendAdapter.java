package com.phyl.app.frame.ui.mine.adapter;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;

import com.benben.room.bean.FriendListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class SearchFriendAdapter extends BaseQuickAdapter<FriendListBean, BaseViewHolder> {
    public SearchFriendAdapter() {
        super(R.layout.item_dress_give);
        addChildClickViewIds(R.id.tv_give_dress);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, FriendListBean data) {
        String nickname = data.getNickname();
        int age = data.getAge();
        int sex = data.getSex();
        String avatar = data.getAvatar();
        viewHolder.setText(R.id.tv_name, nickname);
        viewHolder.setText(R.id.tv_user_id, String.format("ID:%s", data.getShowId()));
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        LinearLayout llSex = viewHolder.getView(R.id.ll_sex);
        ivSex.setImageResource(sex == 2 ? R.mipmap.icon_sex_women : R.mipmap.icon_sex_man);
        llSex.setBackgroundResource(sex == 2 ? R.drawable.shape_sex_women : R.drawable.shape_sex_man);
        TextView tvAge = viewHolder.getView(R.id.tv_age);
        tvAge.setText(String.format("%s", age));
        RoundedImageView ivAvatar = viewHolder.getView(R.id.riv_header);
        ImageLoader.loadNetImage(ivAvatar.getContext(), avatar, R.mipmap.ava_default, ivAvatar);
    }
}
