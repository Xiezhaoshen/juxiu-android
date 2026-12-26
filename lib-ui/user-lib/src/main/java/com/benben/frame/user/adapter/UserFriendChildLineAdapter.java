package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.MyGiftListBean;
import com.benben.frame.user.bean.UserHandListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * 创建日期   2025/3/15 11:44
 *
 * @author bcai
 * @类说明
 */
public class UserFriendChildLineAdapter extends BaseQuickAdapter<UserHandListBean, BaseViewHolder> {
    public UserFriendChildLineAdapter() {
        super(R.layout.item_user_friend_child_line);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, UserHandListBean data) {
        ImageLoader.loadNetImage(getContext(), data.getUserAvatar(), viewHolder.getView(R.id.iv_header));
    }
}
