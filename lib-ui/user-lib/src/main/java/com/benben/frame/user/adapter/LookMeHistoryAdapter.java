package com.benben.frame.user.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.MyAttentionBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class LookMeHistoryAdapter extends CommonQuickAdapter<MyAttentionBean> {

    public LookMeHistoryAdapter() {
        super(R.layout.item_look_history);
        addChildClickViewIds(R.id.riv_header, R.id.iv_chat);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, MyAttentionBean records) {
        RoundedImageView rivHeader = baseViewHolder.getView(R.id.riv_header);
        ImageLoaderUtils.display(getContext(), rivHeader, records.getAvatar());
        String directId = records.getDirectId();
        rivHeader.setBorderWidth(ObjectUtils.isEmpty(directId) ? 0f : 2f);
        View view = baseViewHolder.getView(R.id.view_online);
        view.setVisibility("1".equals(records.getIsOnline()) ? View.VISIBLE : View.GONE);
        TextView tvName = baseViewHolder.getView(R.id.tv_name);
        tvName.setText(records.getNickname());
        String colorTone = records.getColorTone();
        if (ObjectUtils.isNotEmpty(colorTone)) {
            tvName.setTextColor(ColorUtils.string2Int(colorTone));
        }else{
            tvName.setTextColor(ColorUtils.getColor(R.color.white));
        }
        if (records.getSex() == 0) {
            baseViewHolder.setGone(R.id.iv_sex, true);
        } else if (records.getSex() == 1) {
            baseViewHolder.setVisible(R.id.iv_sex, true);
            baseViewHolder.setImageResource(R.id.iv_sex, R.mipmap.ic_sex_man);
        } else if (records.getSex() == 2) {
            baseViewHolder.setVisible(R.id.iv_sex, true);
            baseViewHolder.setImageResource(R.id.iv_sex, R.mipmap.ic_sex_woman);
        }
        baseViewHolder.setText(R.id.tv_doing, "在一天内看了你" + records.getVisitNum() + "次");
        baseViewHolder.setText(R.id.tv_sign, ObjectUtils.isEmpty(records.getSignature()) ? "" : records.getSignature());
    }
}
