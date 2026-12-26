package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.MyGiftListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * 创建日期   2025/3/13 15:51
 *
 * @author bcai
 * @类说明
 */
public class UserTitleChildAdapter extends BaseQuickAdapter<MyGiftListBean, BaseViewHolder> {
    public UserTitleChildAdapter() {
        super(R.layout.item_user_gift_title);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, MyGiftListBean data) {
        viewHolder.setText(R.id.tv_gift_num, data.getGoodsNum());
        viewHolder.setText(R.id.tv_gift_name, data.getGoodsName());
        ImageLoader.loadNetImage(getContext(), data.getGoodsImage(), viewHolder.getView(R.id.iv_gift));
        String startDate = data.getStartDate();
        String endDate = data.getEndDate();
        if (startDate != null && endDate != null) {
            viewHolder.setText(R.id.tv_gift_time, startDate + "-" + endDate);
        }
    }
}
