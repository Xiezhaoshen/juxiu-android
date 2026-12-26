package com.benben.room.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.bean.PatUserBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class RoomUserPatAdapter extends BaseQuickAdapter<PatUserBean, BaseViewHolder> {
    public RoomUserPatAdapter() {
        super(R.layout.item_pat_user_room);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, PatUserBean patUserBean) {
        RoundedImageView ivAvatar = baseViewHolder.getView(R.id.iv_avatar);
        ImageLoader.loadNetImage(ivAvatar.getContext(), patUserBean.getUserAvatar(), R.mipmap.ava_default, ivAvatar);
        TextView tvGiftValue = baseViewHolder.getView(R.id.tv_gift_value);
        tvGiftValue.setText(patUserBean.getIntegralNum());
    }
}
