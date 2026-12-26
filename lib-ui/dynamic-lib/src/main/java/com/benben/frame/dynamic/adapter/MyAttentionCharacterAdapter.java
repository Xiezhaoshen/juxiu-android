package com.benben.frame.dynamic.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.dynamic.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class MyAttentionCharacterAdapter extends CommonQuickAdapter<String> {

    public MyAttentionCharacterAdapter() {
        super(R.layout.item_my_attention_character);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String s) {
        baseViewHolder.setText(R.id.tv_content,s);
    }
}
