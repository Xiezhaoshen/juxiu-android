package com.benben.frame.wallet.adapter;

import android.content.Context;

import androidx.core.content.ContextCompat;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.base.bean.MoneyDetailBean;
import com.benben.frame.wallet.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/**
 * @author ： Mi
 * time    ： 2021/06/05
 * usefuless    : 余额记录适配器adapter
 */
public class UserWalletAdapter extends CommonQuickAdapter<MoneyDetailBean> {

    private int type = 0;//0余额明细，1推广收益明细

    public UserWalletAdapter(Context ctx, int type) {
        super(R.layout.item_wallet_detail);
        this.type = type;
    }

    @Override
    protected void convert(BaseViewHolder baseViewHolder, MoneyDetailBean mBean) {
        if (baseViewHolder != null) {

            baseViewHolder.setText(R.id.tv_name, mBean.getTitle());
            baseViewHolder.setText(R.id.tv_time, mBean.getCreateTime());
            if (mBean.getInOut() == -1) {
                baseViewHolder.setText(R.id.tv_money, "-" + mBean.getChangeMoney());
                baseViewHolder.setTextColor(R.id.tv_money, ContextCompat.getColor(getContext(), R.color.future_text_primary));
            } else {
                baseViewHolder.setText(R.id.tv_money, "+" + mBean.getChangeMoney());
                baseViewHolder.setTextColor(R.id.tv_money, ContextCompat.getColor(getContext(), R.color.main_color));
            }
        }
    }
}
