package com.benben.frame.base.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.base.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SoundLabelsAdapter extends CommonQuickAdapter<String> {

    public SoundLabelsAdapter() {
        super(R.layout.item_sound_labels);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String s) {

    }
}
