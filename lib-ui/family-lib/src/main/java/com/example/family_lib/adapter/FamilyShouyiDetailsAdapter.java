package com.example.family_lib.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.wallet.bean.ShouyiBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.GonghuiShoujiBean;

public class FamilyShouyiDetailsAdapter extends CommonQuickAdapter<GonghuiShoujiBean> {

    public FamilyShouyiDetailsAdapter() {
        super(R.layout.item_family_shouyi_details);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, GonghuiShoujiBean s) {
        baseViewHolder.setText(R.id.tv_name,s.getUserName()+"");
        baseViewHolder.setText(R.id.tv_gift_name,s.getGiftName());
        baseViewHolder.setText(R.id.tv_gift_count,"x"+s.getGiftNum());
        baseViewHolder.setText(R.id.tvaddMoney,s.getCoinNum()+"星币");
        baseViewHolder.setText(R.id.tvtime,s.getCreateTime()+"");
        baseViewHolder.setText(R.id.tvZuanshi,s.getDiamondNum()+"");

        ImageLoader.loadNetImage(getContext(), s.getAvatar(), baseViewHolder.getView(R.id.iv_header));
    }
}
