package com.phyl.app.frame.ui.home.fragment.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.phyl.app.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class HomeCharacterAdapter extends CommonQuickAdapter<String> {


    public HomeCharacterAdapter() {
        super(R.layout.item_character1);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String s) {
        baseViewHolder.setText(R.id.tv_content,s);
    }
}
