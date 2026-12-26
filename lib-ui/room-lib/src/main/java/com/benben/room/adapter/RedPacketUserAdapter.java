package com.benben.room.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.RedPacketResultBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class RedPacketUserAdapter extends BaseQuickAdapter<RedPacketResultBean.DirectRedEnvelopeListDTO, BaseViewHolder> {
    public RedPacketUserAdapter() {
        super(R.layout.item_winnng_audience);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, RedPacketResultBean.DirectRedEnvelopeListDTO redPacketResultBean) {
        ImageLoader.loadNetImage(getContext(), redPacketResultBean.getAvatar(), R.mipmap.ava_default, viewHolder.getView(R.id.riv_header));
        viewHolder.setText(R.id.tv_name, redPacketResultBean.getNickname());
        String amount = redPacketResultBean.getIntegralNum();
        viewHolder.setText(R.id.tv_amount, String.valueOf(amount));
    }
}
