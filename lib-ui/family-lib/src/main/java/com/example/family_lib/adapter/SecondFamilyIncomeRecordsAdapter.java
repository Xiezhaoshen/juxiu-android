package com.example.family_lib.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyIncomeRecordsBean;

public class SecondFamilyIncomeRecordsAdapter extends CommonQuickAdapter<FamilyIncomeRecordsBean.DetailList> {

    public SecondFamilyIncomeRecordsAdapter() {
        super(R.layout.item_money_income);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, FamilyIncomeRecordsBean.DetailList detailList) {
        baseViewHolder.setText(R.id.tv_title,detailList.getMessage()+"");
        baseViewHolder.setText(R.id.tv_tips,detailList.getDayDate()+"");
        baseViewHolder.setText(R.id.tv_gold_num,"+"+detailList.getIncomeNum()+" \u661f\u5e01");
    }
}
