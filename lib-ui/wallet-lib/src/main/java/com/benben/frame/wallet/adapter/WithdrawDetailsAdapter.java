package com.benben.frame.wallet.adapter;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.ShouyiBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class WithdrawDetailsAdapter extends BaseQuickAdapter<ShouyiBean,BaseViewHolder> {

    public WithdrawDetailsAdapter() {
        super(R.layout.item_withdraw_details);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, ShouyiBean bean) {
        baseViewHolder.setText(R.id.tv_title, bean.getMessage());
        baseViewHolder.setText(R.id.tv_time, bean.getCreateTime());
        if (bean.getInOut() == -1) {
            baseViewHolder.setText(R.id.tv_money, "-" + bean.getIntegralNumStr());
            baseViewHolder.setTextColor(R.id.tv_money, ContextCompat.getColor(getContext(), R.color.color_FFFFFF_70));
        } else {
            baseViewHolder.setText(R.id.tv_money, "+" + bean.getIntegralNumStr());
            baseViewHolder.setTextColor(R.id.tv_money, ContextCompat.getColor(getContext(), R.color.color_FFF689));
        }
    }
}
