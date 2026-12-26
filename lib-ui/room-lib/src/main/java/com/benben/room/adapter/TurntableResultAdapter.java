package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.LotteryResultBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class TurntableResultAdapter extends BaseQuickAdapter<LotteryResultBean, BaseViewHolder> {


    public TurntableResultAdapter(@Nullable List<LotteryResultBean> data) {
        super(R.layout.item_lottery_result, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, LotteryResultBean lotteryResultBean) {
        ImageView view = viewHolder.getView(R.id.iv);
        ImageLoader.loadNetImage(view.getContext(), lotteryResultBean.getImage(), R.mipmap.ic_default_wide, view);
        viewHolder.setText(R.id.tv_title, "抽中" + lotteryResultBean.getName());
        TextView tvGold = viewHolder.getView(R.id.tv_gold);
        tvGold.setText(lotteryResultBean.getGoodsPrice());
    }
}
