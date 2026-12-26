package com.benben.frame.base.gift;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class FirstGiftAdapter extends BaseQuickAdapter<FirstGiftBean, BaseViewHolder> {
    public FirstGiftAdapter() {
        super(R.layout.item_gift_reward);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, FirstGiftBean firstGiftBean) {
        ImageView view = baseViewHolder.getView(R.id.iv_gift);
        TextView tvGiftName = baseViewHolder.getView(R.id.tv_gift_name);
        TextView tvGiftType = baseViewHolder.getView(R.id.tv_gift_type);
        TextView tvGiftDay = baseViewHolder.getView(R.id.tv_gift_day);
        ImageLoader.loadNetImage(getContext(), firstGiftBean.getGoodsImage(), R.mipmap.banner_default, view);
        tvGiftName.setText(firstGiftBean.getGoodsName());
        tvGiftDay.setText(String.format("%s天", firstGiftBean.getGoodsNum()));
        //1:礼物2:座驾，3个性装扮，4靓号，5铭牌，6个人主页
        switch (firstGiftBean.getGoodsType()) {
            case 1:
                tvGiftType.setText("礼物");
                break;
            case 2:
                tvGiftType.setText("进场特效");
                break;
            case 3:
                //1.头像框，2聊天气泡3发言光圈
                String goodsDressType = firstGiftBean.getGoodsDressType();
                if ("1".equals(goodsDressType)) {
                    tvGiftType.setText("头像框");
                } else if ("2".equals(goodsDressType)) {
                    tvGiftType.setText("聊天气泡");
                } else if ("3".equals(goodsDressType)) {
                    tvGiftType.setText("发言光圈");
                } else {
                    tvGiftType.setText("个性装扮");
                }
                break;
            case 4:
                tvGiftType.setText("靓号");
                break;
            case 5:
                tvGiftType.setText("铭牌");
                break;
            case 6:
                tvGiftType.setText("个人主页");
                break;
        }
    }
}
