package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.IncomeRecordsBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SecondIncomeRecordsAdapter extends CommonQuickAdapter<IncomeRecordsBean.GoldRecordList> {

    public SecondIncomeRecordsAdapter() {
        super(R.layout.item_second_income_records);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, IncomeRecordsBean.GoldRecordList goldRecordList) {
        baseViewHolder.setText(R.id.tv_title,goldRecordList.getTitle());
        baseViewHolder.setText(R.id.tv_num,goldRecordList.getGold()+"追心币");
        baseViewHolder.setText(R.id.tv_balance,"余额:"
                +goldRecordList.getGoldBalance()+
                "追心币");
        baseViewHolder.setText(R.id.tv_time,goldRecordList.getCreateTime());
    }
}
