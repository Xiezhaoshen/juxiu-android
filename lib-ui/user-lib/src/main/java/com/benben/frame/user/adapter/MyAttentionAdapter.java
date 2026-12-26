package com.benben.frame.user.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.MyFansBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;
import java.util.List;

/**
 * 我的关注/粉丝
 */
public class MyAttentionAdapter extends CommonQuickAdapter<MyFansBean> {

    private final boolean isShowButton;

    public MyAttentionAdapter(boolean isShowButton) {
        super(R.layout.item_my_attention);
        this.isShowButton = isShowButton;
        addChildClickViewIds(R.id.riv_header, R.id.tv_attention);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, MyFansBean records) {
        RoundedImageView rivHeader = baseViewHolder.getView(R.id.riv_header);
        ImageLoaderUtils.display(getContext(), rivHeader, records.getAvatar());
        TextView tvName = baseViewHolder.getView(R.id.tv_name);
        tvName.setText(records.getNickname());
        String colorTone = records.getColorTone();
        if (ObjectUtils.isNotEmpty(colorTone)) {
            tvName.setTextColor(ColorUtils.string2Int(colorTone));
        } else {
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
        TextView tvAttention = baseViewHolder.getView(R.id.tv_attention);
        String directId = records.getDirectId();
        if (ObjectUtils.isNotEmpty(directId)) {

        }
        if (isShowButton) {
            //1:关注，2：已关注，3：互相关注
            int attentionStatus = records.getAttentionStatus();
            switch (attentionStatus) {
                case 0:
                case 1:
                    tvAttention.setText("关注");
                    tvAttention.setSelected(false);
                    break;
                case 2:
                    tvAttention.setText("取消关注");
                    tvAttention.setSelected(true);
                    break;
                case 3:
                    tvAttention.setText("互相关注");
                    tvAttention.setSelected(true);
                    break;
            }
        } else {
            tvAttention.setVisibility(View.GONE);
        }


        List<UserDetailsLabelView.LabelItem> imageList = new ArrayList<>();
        //爵位
        if (ObjectUtils.isNotEmpty(records.getPeerageImage())) {
            String peerageImage = records.getPeerageImage();
            imageList.add(new UserDetailsLabelView.LabelItem(true, true, peerageImage));
        }
        //铭牌
        if (ObjectUtils.isNotEmpty(records.getNameplateName())) {
            String nameplateImage = records.getNameplateImage();
            String nameplateName = records.getNameplateName();
            imageList.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, nameplateName,
                    ColorUtils.getColor(R.color.color_FFFFFF), 7, 0, 0));
        }
        //财富等级
        if (ObjectUtils.isNotEmpty(records.getWealthImage())) {
            String consumeImage = records.getWealthImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        //魅力等级
        if (ObjectUtils.isNotEmpty(records.getCharmImage())) {
            String consumeImage = records.getCharmImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        if (ObjectUtils.isNotEmpty(records.getLabelImage())) {
            String consumeImage = records.getLabelImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }

        UserDetailsLabelView userDetailsLabelView = baseViewHolder.getView(R.id.user_details_label_view);
        userDetailsLabelView.refreshItems(imageList);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, MyFansBean item, @NonNull List<?> payloads) {
        if (!payloads.isEmpty()) {
            TextView tvAttention = holder.getView(R.id.tv_attention);
            //1:关注，2：已关注，3：互相关注
            int attentionStatus = item.getAttentionStatus();
            switch (attentionStatus) {
                case 0:
                case 1:
                    tvAttention.setText("关注");
                    tvAttention.setSelected(false);
                    break;
                case 2:
                    tvAttention.setText("取消关注");
                    tvAttention.setSelected(true);
                    break;
                case 3:
                    tvAttention.setText("互相关注");
                    tvAttention.setSelected(true);
                    break;
            }
        }
    }
}
