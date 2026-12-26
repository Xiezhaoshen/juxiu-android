package com.benben.frame.user.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.FriendListBean;
import com.benben.frame.user.R;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.List;

public class SelectFriendAdapter extends BaseQuickAdapter<FriendListBean, BaseViewHolder> {
    public SelectFriendAdapter() {
        super(R.layout.item_friend_select);
        addChildClickViewIds(R.id.tv_invite, R.id.iv_avatar);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, FriendListBean friendListBean) {
        RoundedImageView ivAvatar = viewHolder.getView(R.id.iv_avatar);
        ImageLoader.loadNetImage(ivAvatar.getContext(), friendListBean.getAvatar(), R.mipmap.ava_default, ivAvatar);
        TextView tvNickName = viewHolder.getView(R.id.tv_nick_name);
        tvNickName.setText(friendListBean.getNickname());

        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        int sex = friendListBean.getSex();
        ivSex.setVisibility(sex > 0 ? View.VISIBLE : View.GONE);
        ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
        TextView tvInvite = viewHolder.getView(R.id.tv_invite);
        tvInvite.setSelected(friendListBean.isShare());
        String colorTone = friendListBean.getColorTone();
        if (ObjectUtils.isNotEmpty(colorTone)) {
            tvNickName.setTextColor(ColorUtils.string2Int(colorTone));
        } else {
            tvNickName.setTextColor(ColorUtils.getColor(R.color.white));
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, FriendListBean item, @NonNull List<?> payloads) {
        super.convert(holder, item, payloads);
        if (!payloads.isEmpty()) {
            holder.getView(R.id.tv_invite).setSelected(item.isShare());
        }
    }
}
