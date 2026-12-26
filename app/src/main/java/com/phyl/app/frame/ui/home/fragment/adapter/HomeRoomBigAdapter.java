package com.phyl.app.frame.ui.home.fragment.adapter;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.ChatRoomListBean;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.phyl.app.R;

public class HomeRoomBigAdapter extends BaseQuickAdapter<ChatRoomListBean, BaseViewHolder> {
    public HomeRoomBigAdapter() {
        super(R.layout.item_room_big);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, ChatRoomListBean data) {
        RoundedImageView ivCover = viewHolder.getView(R.id.iv_cover);
        ImageView ivRoomType = viewHolder.getView(R.id.iv_room_type);
        TextView tvTitle = viewHolder.getView(R.id.tv_title);
        TextView tvRoomId = viewHolder.getView(R.id.tv_room_id);
        ImageLoader.loadNetImage(ivCover.getContext(), data.getImage(), ivCover);
        String directTypeIcon = data.getDirectTypeIcon();
        if (ObjectUtils.isNotEmpty(directTypeIcon)) {
            ImageLoader.loadNetImage(ivRoomType.getContext(), directTypeIcon, ivRoomType);
        }
        tvTitle.setText(data.getTitle());
        tvRoomId.setText(String.format("ID：%s", data.getShowId()));
    }
}
