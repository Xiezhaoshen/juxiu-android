package com.benben.room.adapter;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.room.R;
import com.benben.room.bean.PlanetRelationListBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class PlanetRelationListAdapter extends BaseQuickAdapter<PlanetRelationListBean, BaseViewHolder> {
    public PlanetRelationListAdapter() {
        super(R.layout.item_planet_relation_list);
        addChildClickViewIds(R.id.iv_left_avatar,R.id.iv_right_avatar);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, PlanetRelationListBean planetRelationListBean) {
        RoundedImageView ivLeftAvatar = baseViewHolder.getView(R.id.iv_left_avatar);
        RoundedImageView ivRightAvatar = baseViewHolder.getView(R.id.iv_right_avatar);
        TextView tvLeftName = baseViewHolder.getView(R.id.tv_left_name);
        TextView tvRightName = baseViewHolder.getView(R.id.tv_right_name);
        TextView tvTime = baseViewHolder.getView(R.id.tv_time);
        TextView tvRelationName = baseViewHolder.getView(R.id.tv_relation_name);
        TextView tvRelationValue = baseViewHolder.getView(R.id.tv_relation_value);
        tvLeftName.setText(planetRelationListBean.getNickname());
        tvRightName.setText(planetRelationListBean.getToNickname());
        tvRelationName.setText(planetRelationListBean.getGoodFateTitle());
        tvRelationValue.setText(planetRelationListBean.getHeartRate());
        ImageLoader.loadNetImage(ivLeftAvatar.getContext(), planetRelationListBean.getAvatar(), R.mipmap.ava_default, ivLeftAvatar);
        ImageLoader.loadNetImage(ivRightAvatar.getContext(), planetRelationListBean.getToAvatar(), R.mipmap.ava_default, ivRightAvatar);
        SpannableStringBuilder spannableStringBuilder = SpannableStringBuilder.valueOf("剩余：");
        spannableStringBuilder.append(planetRelationListBean.getDayNum())
                .append("天")
                .setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.main_color)), spannableStringBuilder.length() - planetRelationListBean.getDayNum().length() - 1,
                        spannableStringBuilder.length(), SpannableStringBuilder.SPAN_INCLUSIVE_EXCLUSIVE);
        tvTime.setText(spannableStringBuilder);
    }
}
