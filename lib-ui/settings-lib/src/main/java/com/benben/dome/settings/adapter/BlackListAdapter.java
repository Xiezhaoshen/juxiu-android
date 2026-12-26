package com.benben.dome.settings.adapter;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.dome.settings.R;
import com.benben.dome.settings.bean.BlackListBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

public class BlackListAdapter extends CommonQuickAdapter<BlackListBean.Records> {

    public BlackListAdapter() {
        super(R.layout.item_black_list);
        addChildClickViewIds(R.id.tv_delete);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, BlackListBean.Records records) {
        ImageLoaderUtils.display(getContext(), baseViewHolder.getView(R.id.riv_header), records.getAvatar());
        baseViewHolder.setText(R.id.tv_name, records.getNickname());
        String userId = records.getShowId();
        int age = records.getAge();
        baseViewHolder.setText(R.id.tv_user_id, "ID:"+userId);
        int sex = records.getSex();
        ImageView ivSex = baseViewHolder.getView(R.id.iv_sex);
        ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
//        llSex.setBackgroundResource(sex == 2 ? R.drawable.shape_sex_women : R.drawable.shape_sex_man_9);
//        TextView tvAge = baseViewHolder.getView(R.id.tv_age);
//        tvAge.setText(String.format("%s", age));
    }
}
