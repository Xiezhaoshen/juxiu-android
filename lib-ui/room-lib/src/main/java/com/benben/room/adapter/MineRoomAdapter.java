package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.ChatRoomListBean;
import com.benben.room.R;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

/**
 * 创建日期   2025/3/18 14:53
 *
 * @author bcai
 * @类说明
 */
public class MineRoomAdapter extends BaseQuickAdapter<ChatRoomListBean, BaseViewHolder> {
    public MineRoomAdapter() {
        super(R.layout.item_mine_room_big);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, ChatRoomListBean chatRoomListBean) {
        viewHolder.setText(R.id.tv_hot_num, chatRoomListBean.getPopularityNumStr());
        viewHolder.setText(R.id.tv_sub_title, chatRoomListBean.getTitle());
        viewHolder.setText(R.id.tv_nick_name, chatRoomListBean.getUserName());
        RoundedImageView ivCover = viewHolder.getView(R.id.iv_cover);
        LinearLayout llChatStatus = viewHolder.getView(R.id.ll_chat_status);
        RoundedImageView ivAvatar = viewHolder.getView(R.id.iv_avatar);
        ImageLoader.loadNetImage(ivCover.getContext(), chatRoomListBean.getImage(), ivCover);
        ImageLoader.loadNetImage(ivAvatar.getContext(), chatRoomListBean.getUserAvatar(), ivAvatar);
        int sex = chatRoomListBean.getUserSex();
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        ivSex.setVisibility(sex == 0 ? View.GONE : View.VISIBLE);
        ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
        int directStatus = chatRoomListBean.getDirectStatus();
        llChatStatus.setVisibility(directStatus == 0 ? View.VISIBLE : View.GONE);
        String directTypeIcon = chatRoomListBean.getTagIcon();
        ImageView ivRoomType = viewHolder.getView(R.id.iv_room_type);
        if (ObjectUtils.isNotEmpty(directTypeIcon)) {
            ImageLoader.loadNetImage(ivRoomType.getContext(), directTypeIcon, ivRoomType);
        }
    }
}
