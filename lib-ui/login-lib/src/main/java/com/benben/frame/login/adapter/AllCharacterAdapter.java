package com.benben.frame.login.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.login.R;
import com.benben.frame.login.bean.CharacterBean;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class AllCharacterAdapter extends CommonQuickAdapter<CharacterBean> {

    public AllCharacterAdapter() {
        super(R.layout.item_all_character);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, CharacterBean bean) {
        if (bean.isChecked()){
            baseViewHolder.setTextColor(R.id.tv_content,getContext().getResources().getColor(R.color.color_dddddd));
        }else{
            baseViewHolder.setTextColor(R.id.tv_content,getContext().getResources().getColor(R.color.future_text_primary));
        }

        baseViewHolder.setText(R.id.tv_content,bean.getText());
    }
}
