package com.example.family_lib.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.wallet.bean.ShouyiBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.FenchengBean;

public class FamilyFenchengDetailsAdapter extends CommonQuickAdapter<FenchengBean> {

    public FamilyFenchengDetailsAdapter() {
        super(R.layout.item_family_fencheng_details);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, FenchengBean s) {
        baseViewHolder.setText(R.id.tvDate,s.getCreateDate());
        baseViewHolder.setText(R.id.tvTotalIncome,s.getIncomeNum()+"星钻");
        baseViewHolder.setText(R.id.tvLiveTime,s.getLiveDuration()+"");
        baseViewHolder.setText(R.id.tvPlatformFee,s.getPlatformIncomeNum()+"星钻");
        baseViewHolder.setText(R.id.tvGuildFee,s.getUnionIncomeNum()+"星钻");
        baseViewHolder.setText(R.id.tvAnchorIncome,s.getAnchorIncomeNum()+"星钻");

    }
}
