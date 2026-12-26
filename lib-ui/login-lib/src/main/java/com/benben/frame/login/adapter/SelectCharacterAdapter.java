package com.benben.frame.login.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.login.R;
import com.benben.frame.login.bean.CharacterBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SelectCharacterAdapter extends CommonQuickAdapter<CharacterBean> {

    public SelectCharacterAdapter() {
        super(R.layout.item_select_character);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, CharacterBean bean) {
        baseViewHolder.setText(R.id.tv_content,bean.getText());
    }
}
