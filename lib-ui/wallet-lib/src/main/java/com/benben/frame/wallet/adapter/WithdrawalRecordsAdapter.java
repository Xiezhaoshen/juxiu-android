package com.benben.frame.wallet.adapter;

import android.content.Context;
import android.graphics.Color;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.bean.WithdrawRecordsBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class WithdrawalRecordsAdapter extends CommonQuickAdapter<WithdrawRecordsBean.Records> {

    public WithdrawalRecordsAdapter(Context ctx) {
        super(R.layout.item_waithdraw_records);
    }

    @Override
    protected void convert(BaseViewHolder baseViewHolder, WithdrawRecordsBean.Records mBean) {
        baseViewHolder.setText(R.id.tv_name, "余额提现");

        baseViewHolder.setText(R.id.tv_money, "-" + mBean.getIntegralNum() + "星钻");
        baseViewHolder.setText(R.id.tv_time, mBean.getCreateTime());

        //	0-未审核 1-审核未通过 2-审核已通过
        switch (mBean.getStatus()) {
            case 0:
                baseViewHolder.setText(R.id.tv_status, "审核中");
                baseViewHolder.setTextColor(R.id.tv_status, Color.parseColor("#FF9E23"));
                break;
            case 1:
                baseViewHolder.setText(R.id.tv_status, "审核驳回");
                baseViewHolder.setTextColor(R.id.tv_status, Color.parseColor("#F45047"));
                break;
            case 2:
                baseViewHolder.setText(R.id.tv_status, "已到账");
                baseViewHolder.setTextColor(R.id.tv_status, Color.parseColor("#999999"));
                break;
        }
    }

}
