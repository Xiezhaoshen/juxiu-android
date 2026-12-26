package com.benben.room.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.UserApplyWheatListBean;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.List;

public class UserApplyWheatAdapter extends BaseQuickAdapter<UserApplyWheatListBean, BaseViewHolder> {
    public UserApplyWheatAdapter() {
        super(R.layout.item_apply_user);
        addChildClickViewIds(R.id.riv_header);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, UserApplyWheatListBean userApplyWheatListBean) {
        RoundedImageView ivAvatar = viewHolder.getView(R.id.riv_header);
        TextView tvName = viewHolder.getView(R.id.tv_name);
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        ImageLoader.loadNetImage(ivAvatar.getContext(), userApplyWheatListBean.getAvatar(), R.mipmap.ava_default, ivAvatar);
        tvName.setText(userApplyWheatListBean.getNickname());
        ivSex.setVisibility(userApplyWheatListBean.getSex() > 0 ? View.VISIBLE : View.GONE);
        ivSex.setImageResource(userApplyWheatListBean.getSex() == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
    }
}
