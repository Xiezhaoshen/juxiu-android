package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.user.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class RecordingAdapter extends CommonQuickAdapter<String> {

    public RecordingAdapter() {
        super(R.layout.item_records_type);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String s) {
        baseViewHolder.setText(R.id.tv_content,s);
    }
}
