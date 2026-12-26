package com.benben.frame.base.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.base.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class EmojiAdapter extends CommonQuickAdapter<String> {

    public EmojiAdapter() {
        super(R.layout.item_emoji);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String s) {
        baseViewHolder.setText(R.id.tv_content,s);
    }
}