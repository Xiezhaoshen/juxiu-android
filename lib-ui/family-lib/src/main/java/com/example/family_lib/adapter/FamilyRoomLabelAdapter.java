package com.example.family_lib.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;

/**
 * 创建日期   2024/12/27 14:15
 *
 * @author bcai
 * @类说明
 */
public class FamilyRoomLabelAdapter extends CommonQuickAdapter<String> {

    private String mCount;

    public FamilyRoomLabelAdapter(String count) {
        super(R.layout.item_family_room_label);
        this.mCount = count;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, String records) {
        ImageLoader.loadNetImage(getContext(), records, baseViewHolder.getView(R.id.iv_header));

        if (getItemPosition(records) == getData().size() - 1) {
            baseViewHolder.setVisible(R.id.view1, true);
            baseViewHolder.setVisible(R.id.tv_text, true);

            baseViewHolder.setText(R.id.tv_text, mCount);
        } else {
            baseViewHolder.setGone(R.id.view1, true);
            baseViewHolder.setGone(R.id.tv_text, true);

        }
    }
}
