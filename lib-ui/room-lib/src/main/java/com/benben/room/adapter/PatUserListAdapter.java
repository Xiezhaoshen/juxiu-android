package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.bean.PatUserBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class PatUserListAdapter extends BaseQuickAdapter<PatUserBean, BaseViewHolder> {
    public PatUserListAdapter() {
        super(R.layout.item_pat_user);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, PatUserBean patUserBean) {
        TextView tvRanking = baseViewHolder.getView(R.id.tv_ranking);
        RoundedImageView ivAvatar = baseViewHolder.getView(R.id.iv_avatar);
        ImageView ivSex = baseViewHolder.getView(R.id.iv_sex);
        TextView tvName = baseViewHolder.getView(R.id.tv_name);
        TextView tvGoldNum = baseViewHolder.getView(R.id.tv_gold_num);
        String userName = patUserBean.getUserName();
        tvName.setText(userName);
        tvGoldNum.setText(patUserBean.getIntegralNum());
        tvRanking.setText(String.valueOf(baseViewHolder.getLayoutPosition() + 1));
        ImageLoader.loadNetImage(getContext(), patUserBean.getUserAvatar(), R.mipmap.ava_default, ivAvatar);
        int userSex = patUserBean.getUserSex();
        if (userSex > 0) {
            ivSex.setVisibility(View.VISIBLE);
            ivSex.setImageResource(userSex == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);
        } else {
            ivSex.setVisibility(View.GONE);
        }
    }
}
