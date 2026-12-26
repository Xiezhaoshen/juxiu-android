package com.benben.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.bean.RoomTagBean;
import com.benben.widget.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class MineUserTagAdapter extends BaseQuickAdapter<RoomTagBean, BaseViewHolder> {
    public MineUserTagAdapter() {
        super(R.layout.item_user_tag);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, RoomTagBean roomTagBean) {
        int sex = roomTagBean.getSex();
        ImageView ivSex = baseViewHolder.getView(R.id.iv_sex);
        TextView tvContent = baseViewHolder.getView(R.id.tv_content);
        ivSex.setVisibility(sex > 0 ? View.VISIBLE : View.GONE);
        ivSex.setImageResource(sex == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
        tvContent.setText(roomTagBean.getTagsTitle());
    }
}
