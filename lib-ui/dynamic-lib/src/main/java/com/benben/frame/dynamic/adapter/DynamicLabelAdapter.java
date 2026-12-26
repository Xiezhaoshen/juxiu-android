package com.benben.frame.dynamic.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.dynamic.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class DynamicLabelAdapter extends CommonQuickAdapter<String> {

    public DynamicLabelAdapter() {
        super(R.layout.item_dynami_label);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String s) {

    }
}
