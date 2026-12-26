package com.benben.frame.user.adapter;

import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.FriendListBean;
import com.benben.frame.user.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class SearchFriendAdapter extends BaseQuickAdapter<FriendListBean, BaseViewHolder> {
    public SearchFriendAdapter() {
        super(R.layout.item_friend_search);
        addChildClickViewIds(R.id.iv_avatar);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, FriendListBean friendListBean) {
        RoundedImageView imageView = viewHolder.getView(R.id.iv_avatar);
        ImageLoader.loadNetImage(imageView.getContext(), friendListBean.getAvatar(), R.mipmap.ava_default, imageView);
        viewHolder.setText(R.id.tv_nick_name, friendListBean.getNickname());
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        ivSex.setVisibility(friendListBean.getSex() > 0 ? View.VISIBLE : View.GONE);
        ivSex.setImageResource(friendListBean.getSex() == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
        viewHolder.setText(R.id.tv_single, friendListBean.getSignature());
    }
}
