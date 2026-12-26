package com.example.family_lib.adapter;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.ZhuboListBean;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.List;

public class FamilyManagerAdapter extends CommonQuickAdapter<ZhuboListBean> {

    public FamilyManagerAdapter() {
        super(R.layout.item_family_manager);
        addChildClickViewIds(R.id.tv_cancel);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, ZhuboListBean bean) {
        RoundedImageView rivHeader = baseViewHolder.getView(R.id.riv_header);
        ImageLoaderUtils.display(getContext(), rivHeader, bean.getAvatar());

        baseViewHolder.setText(R.id.tv_name, bean.getNickname());

        if (bean.getSex() == 0) {
            baseViewHolder.setGone(R.id.iv_sex, true);
        } else if (bean.getSex() == 1) {
            baseViewHolder.setVisible(R.id.iv_sex, true);
            baseViewHolder.setImageResource(R.id.iv_sex, R.mipmap.ic_sex_man);
        } else if (bean.getSex() == 2) {
            baseViewHolder.setVisible(R.id.iv_sex, true);
            baseViewHolder.setImageResource(R.id.iv_sex, R.mipmap.ic_sex_woman);
        }


        List<UserDetailsLabelView.LabelItem> imageList = new ArrayList<>();
        //爵位
        if (ObjectUtils.isNotEmpty(bean.getPeerageImage())) {
            String peerageImage = bean.getPeerageImage();
            imageList.add(new UserDetailsLabelView.LabelItem(true, true, peerageImage));
        }
        //铭牌
        if (ObjectUtils.isNotEmpty(bean.getNameplateName())) {
            String nameplateImage = bean.getNameplateImage();
            String nameplateName = bean.getNameplateName();
            imageList.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, nameplateName,
                    ColorUtils.getColor(R.color.color_FFFFFF), 7, 0, 0));
        }
        //财富等级
        if (ObjectUtils.isNotEmpty(bean.getWealthImage())) {
            String consumeImage = bean.getWealthImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        //魅力等级
        if (ObjectUtils.isNotEmpty(bean.getCharmImage())) {
            String consumeImage = bean.getCharmImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        if (ObjectUtils.isNotEmpty(bean.getLabelImage())) {
            String consumeImage = bean.getLabelImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }

        UserDetailsLabelView userDetailsLabelView =   baseViewHolder.getView(R.id.user_details_label_view);
        userDetailsLabelView.refreshItems(imageList);
    }
}
