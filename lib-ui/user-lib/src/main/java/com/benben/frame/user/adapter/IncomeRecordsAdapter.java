package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.IncomeRecordsBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class IncomeRecordsAdapter extends CommonQuickAdapter<IncomeRecordsBean.Records> {

    private SecondIncomeRecordsAdapter adapter;

    public IncomeRecordsAdapter() {
        super(R.layout.item_income_records);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, IncomeRecordsBean.Records records) {
        baseViewHolder.setText(R.id.tv_times,records.getDate());
        RecyclerView rvContent = baseViewHolder.getView(R.id.rv_content);
        rvContent.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new SecondIncomeRecordsAdapter();
        rvContent.setAdapter(adapter);
        adapter.setList(records.getGoldRecordList());

    }
}
