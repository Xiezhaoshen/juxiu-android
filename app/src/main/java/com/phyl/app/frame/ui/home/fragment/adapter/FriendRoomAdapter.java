package com.phyl.app.frame.ui.home.fragment.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.bean.FriendRoomBean;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class FriendRoomAdapter extends CommonQuickAdapter<FriendRoomBean> {

    public FriendRoomAdapter() {
        super(R.layout.item_friend_room);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, FriendRoomBean data) {
        int age = data.getAge();
        String avatar = data.getAvatar();
        int sex = data.getSex();
        String directTypeName = data.getDirectTypeName();
        String nickname = data.getNickname();
        LinearLayout llSex = viewHolder.getView(R.id.ll_sex);
        viewHolder.setText(R.id.tv_name, nickname);
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        ivSex.setImageResource(sex == 2 ? R.mipmap.icon_sex_women : R.mipmap.icon_sex_man);
        llSex.setBackgroundResource(sex == 2 ? R.drawable.shape_sex_women : R.drawable.shape_sex_man);
        TextView tvAge = viewHolder.getView(R.id.tv_age);
        tvAge.setText(String.format("%s", age));
        RoundedImageView ivAvatar = viewHolder.getView(R.id.riv_header);
        ImageLoader.loadNetImage(ivAvatar.getContext(), avatar, R.mipmap.ava_default, ivAvatar);
        int isFansGroupMember = data.getIsFansGroupMember();
        viewHolder.getView(R.id.tv_term).setVisibility(isFansGroupMember == 1 ? View.VISIBLE : View.GONE);
        viewHolder.setText(R.id.tv_doing, directTypeName);
        viewHolder.setText(R.id.tv_city, data.getHomeProvince());
        TextView tvCity = viewHolder.getView(R.id.tv_city);
        tvCity.setText(ObjectUtils.isEmpty(data.getHomeProvince()) ? "" : data.getHomeProvince());
        tvCity.setVisibility(ObjectUtils.isEmpty(data.getHomeProvince()) ? View.GONE : View.VISIBLE);
    }
}
