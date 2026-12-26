package com.phyl.app.frame.ui.home.fragment.adapter;

import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.ChatRoomListBean;
import com.phyl.app.R;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class SearchRoomAdapter extends BaseQuickAdapter<ChatRoomListBean, BaseViewHolder> {
    public SearchRoomAdapter() {
        super(R.layout.item_search_room_big);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, ChatRoomListBean data) {
        RoundedImageView ivCover = viewHolder.getView(R.id.iv_cover);
        RoundedImageView ivAvatar = viewHolder.getView(R.id.iv_avatar);
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        ImageLoader.loadNetImage(ivCover.getContext(), data.getImage(), ivCover);
        ImageLoader.loadNetImage(ivAvatar.getContext(), data.getAvatar(), ivAvatar);
        viewHolder.setText(R.id.tv_sub_title, data.getTitle());
        viewHolder.setText(R.id.tv_nick_name, data.getNickName());
        int sex = data.getSex();
        ivSex.setVisibility(sex == 0 ? View.GONE : View.VISIBLE);
        ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
        viewHolder.setText(R.id.tv_hot_num, data.getPopularityNumStr());
        viewHolder.setText(R.id.tv_room_id, "ID：" + data.getShowId());
        String directTypeIcon = data.getDirectTypeIcon();
        ImageView ivRoomType = viewHolder.getView(com.benben.room.R.id.iv_room_type);
        if (ObjectUtils.isNotEmpty(directTypeIcon)) {
            ImageLoader.loadNetImage(ivRoomType.getContext(), directTypeIcon, ivRoomType);
        }
    }
}
