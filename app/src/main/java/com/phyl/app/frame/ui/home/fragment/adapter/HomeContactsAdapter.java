package com.phyl.app.frame.ui.home.fragment.adapter;

import androidx.annotation.NonNull;

import com.phyl.app.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class HomeContactsAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public HomeContactsAdapter() {
        super(R.layout.item_contacts);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, String s) {

    }
}
