package com.phyl.app.frame.ui.mine.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;

import com.benben.frame.user.bean.MyGiftListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class MyGiftAdapter extends BaseQuickAdapter<MyGiftListBean, BaseViewHolder> {
    public MyGiftAdapter() {
        super(R.layout.item_my_gift);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, MyGiftListBean data) {
        viewHolder.setText(R.id.tv_gift_num, "x" + data.getGoodsNum());
        viewHolder.setText(R.id.tv_gift_name,  data.getGoodsName());
        ImageLoader.loadNetImage(getContext(),data.getGoodsImage(),viewHolder.getView(R.id.iv_gift));
    }
}
