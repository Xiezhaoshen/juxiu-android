package com.example.family_lib.adapter;

import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.FamilyInviteMemberBean;
import com.makeramen.roundedimageview.RoundedImageView;

public class FamilyInviteMemberAdapter extends CommonQuickAdapter<FamilyInviteMemberBean> {

    public FamilyInviteMemberAdapter() {
        super(R.layout.item_family_invite_member);
        addChildClickViewIds(R.id.tv_invite);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, FamilyInviteMemberBean records) {
        RoundedImageView rivHeader = baseViewHolder.getView(R.id.riv_header);
        ImageLoaderUtils.display(getContext(), rivHeader, records.getAvatar());

        baseViewHolder.setText(R.id.tv_name, records.getNickname());

        if (records.getSex() == 0) {
            baseViewHolder.setGone(R.id.iv_sex, true);
        } else if (records.getSex() == 1) {
            baseViewHolder.setVisible(R.id.iv_sex, true);
            baseViewHolder.setImageResource(R.id.iv_sex, R.mipmap.ic_sex_man);
        } else if (records.getSex() == 2) {
            baseViewHolder.setVisible(R.id.iv_sex, true);
            baseViewHolder.setImageResource(R.id.iv_sex, R.mipmap.ic_sex_woman);
        }

    }
}
