package com.tencent.qcloud.tuikit.tuichat.classicui.page;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tencent.qcloud.tuikit.tuichat.R;

public class MyAttentionCharacterAdapter extends CommonQuickAdapter<String> {

    public MyAttentionCharacterAdapter() {
        super(R.layout.item_my_attention_character);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String s) {
        baseViewHolder.setText(R.id.tv_content,s);
    }
}
