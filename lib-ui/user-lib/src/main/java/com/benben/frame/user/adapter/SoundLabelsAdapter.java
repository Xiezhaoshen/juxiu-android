package com.benben.frame.user.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.login.bean.CharacterBean;
import com.benben.frame.user.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class SoundLabelsAdapter extends CommonQuickAdapter<CharacterBean> {

    public SoundLabelsAdapter() {
        super(R.layout.item_sound_labels);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, CharacterBean bean) {

        baseViewHolder.setText(R.id.tv_content,bean.getText());
        if (bean.isChecked()){
            baseViewHolder.setVisible(R.id.iv_delete,true);
            baseViewHolder.setBackgroundResource(R.id.tv_content,R.drawable.shape_main_16radius);
            baseViewHolder.setTextColor(R.id.tv_content,getContext().getResources().getColor(R.color.white));
        }else{
            baseViewHolder.setVisible(R.id.iv_delete,false);
            baseViewHolder.setBackgroundResource(R.id.tv_content,R.drawable.shape_f3_16radius);
            baseViewHolder.setTextColor(R.id.tv_content,getContext().getResources().getColor(R.color.future_text_primary));
        }
    }
}
