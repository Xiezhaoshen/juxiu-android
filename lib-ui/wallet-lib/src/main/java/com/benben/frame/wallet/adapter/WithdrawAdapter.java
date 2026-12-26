package com.benben.frame.wallet.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.WithdrawBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class WithdrawAdapter extends CommonQuickAdapter<WithdrawBean> {


    private int type;
    public WithdrawAdapter(int type) {
        super(R.layout.item_withdraw);
        this.type = type;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, WithdrawBean withdrawBean) {
        if (type == 1){
            baseViewHolder.setText(R.id.tv_balance,withdrawBean.getExchangeValue()+"元");
        }else{
            baseViewHolder.setText(R.id.tv_balance,withdrawBean.getExchangeValue()+"追心币");
        }

        baseViewHolder.setText(R.id.tv_diamond,"需"+withdrawBean.getGoldBean()+"星钻");

        if (withdrawBean.isChecked()){
            baseViewHolder.setBackgroundResource(R.id.cl_info,R.mipmap.img_withdraw_bg_checked);
            baseViewHolder.setVisible(R.id.iv_checked,true);
        }else {
            baseViewHolder.setBackgroundResource(R.id.cl_info,R.mipmap.img_withdraw_bg_uncheck);
            baseViewHolder.setGone(R.id.iv_checked,true);
        }
    }
}
