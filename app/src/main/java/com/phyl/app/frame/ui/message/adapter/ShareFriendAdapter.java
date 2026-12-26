package com.phyl.app.frame.ui.message.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.benben.room.bean.FriendListBean;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class ShareFriendAdapter extends BaseQuickAdapter<FriendListBean, BaseViewHolder> {
    public ShareFriendAdapter() {
        super(R.layout.item_share_friend);
        addChildClickViewIds(R.id.tv_share);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, FriendListBean friendListBean) {
        viewHolder.setText(R.id.tv_user_id, "ID:" + friendListBean.getShowId());
        RoundedImageView view = viewHolder.getView(R.id.riv_header);
        ImageLoader.loadNetImage(getContext(), friendListBean.getAvatar(), R.mipmap.ava_default, view);
        int sex = friendListBean.getSex();
        String nickname = friendListBean.getNickname();
        viewHolder.setText(R.id.tv_name, nickname);
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        ivSex.setVisibility(sex > 0 ? View.VISIBLE : View.GONE);
        ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
    }
}
