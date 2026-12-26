package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.MyGiftListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * 创建日期   2025/3/13 19:30
 *
 * @author bcai
 * @类说明
 */
public class UserFriendChildAdapter extends BaseQuickAdapter<MyGiftListBean, BaseViewHolder> {
    public UserFriendChildAdapter() {
        super(R.layout.item_user_friend_child);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, MyGiftListBean data) {
//        viewHolder.setText(R.id.tv_gift_num, "x" + data.getGoodsNum());
//        viewHolder.setText(R.id.tv_gift_name, data.getGoodsName());
        ImageLoader.loadNetImage(getContext(), data.getGoodsImage(), viewHolder.getView(R.id.iv_header));
    }
}
