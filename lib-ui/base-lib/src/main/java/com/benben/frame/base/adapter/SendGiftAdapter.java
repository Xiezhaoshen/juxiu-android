package com.benben.frame.base.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.RoomGiftListBean;
import com.benben.frame.base.R;
import com.benben.frame.base.bean.SelectGiftSaleBean;
import com.benben.frame.base.bean.SendGiftBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SendGiftAdapter extends CommonQuickAdapter<SelectGiftSaleBean> {

    public SendGiftAdapter() {
        super(R.layout.item_send_gift);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder,SelectGiftSaleBean records) {
        ImageView ivImage =  baseViewHolder.getView(R.id.iv_image);



        ImageLoaderUtils.display(getContext(),ivImage,records.getGiftUrl());
        baseViewHolder.setText(R.id.tv_name,records.getGiftName());
        baseViewHolder.setText(R.id.tv_money,records.getGiftPrice()+"");

        LinearLayout clInfo = baseViewHolder.getView(R.id.cl_info);

        if (records.isSelect()) {
            clInfo.setBackground(getContext().getResources().getDrawable(R.drawable.bg_room_gift));
        }else{
            clInfo.setBackground(null);
        }
    }
}
