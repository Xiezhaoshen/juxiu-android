package com.phyl.app.frame.ui.home.fragment.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.ChatRoomListBean;
import com.phyl.app.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class HomeHotAdapter extends BaseQuickAdapter<ChatRoomListBean, BaseViewHolder> {
    public HomeHotAdapter(boolean isSmail) {
        super(isSmail ? R.layout.item_hot_room_smail : R.layout.item_hot_room);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, ChatRoomListBean s) {
        RoundedImageView view = viewHolder.getView(R.id.iv_cover);
        ImageLoader.loadNetImage(view.getContext(), s.getImage(), R.mipmap.banner_default, view);
        viewHolder.setText(R.id.tv_name, s.getTitle());
    }
}
