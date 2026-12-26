package com.example.family_lib.adapter;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyIncomeRecordsBean;

public class FamilyIncomeRecordsAdapter extends CommonQuickAdapter<FamilyIncomeRecordsBean.Rows> {

    public FamilyIncomeRecordsAdapter() {
        super(R.layout.item_family_income_records);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, FamilyIncomeRecordsBean.Rows rows) {
        baseViewHolder.setText(R.id.tv_date,rows.getDayDate()+"");
        baseViewHolder.setText(R.id.tv_money,rows.getIncomeNum()+"");

        RecyclerView rvContent = baseViewHolder.getView(R.id.rv_content1);
        SecondFamilyIncomeRecordsAdapter adapter = new SecondFamilyIncomeRecordsAdapter();
        rvContent.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(getContext()));
        rvContent.setAdapter(adapter);
        if (rows.getDetailList() != null) {
            adapter.setList(rows.getDetailList());
        }
    }
}
