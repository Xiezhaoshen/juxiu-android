package com.example.family_lib.adapter;

import android.view.View;

import androidx.annotation.NonNull;

import com.allen.library.helper.ShapeBuilder;
import com.allen.library.shape.ShapeTextView;
import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.ZhuboListBean;

import java.util.ArrayList;
import java.util.List;

public class FamilyDetailsAdapter extends CommonQuickAdapter<ZhuboListBean> {
    //所在公会类型（1.会长，2.管理员，3.用户）
    private int unionType = 0;

    public FamilyDetailsAdapter(int unionType) {
        super(R.layout.item_family_details);
        this.unionType = unionType;
        addChildClickViewIds(R.id.btnSendCoins, R.id.iv_more);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, ZhuboListBean bean) {
        baseViewHolder.setText(R.id.tvAnchorName, bean.getNickname() + "");
        baseViewHolder.setGone(com.benben.frame.dynamic.R.id.iv_sex, bean.getSex() == 0);
        baseViewHolder.setImageResource(com.benben.frame.dynamic.R.id.iv_sex, bean.getSex() == 1 ? com.benben.frame.dynamic.R.mipmap.ic_sex_man : com.benben.frame.dynamic.R.mipmap.ic_sex_woman);

        ImageLoader.loadNetImage(getContext(), bean.getAvatar(), baseViewHolder.getView(R.id.ivAnchorAvatar));

        baseViewHolder.setText(R.id.tv_gold_num, bean.getMonthIntegralNum() + "星币");
        baseViewHolder.setText(R.id.tv_time_num, formatLiveDuration(bean.getMonthDirectDuration()));
        baseViewHolder.setText(R.id.tv_all_gold_num, bean.getAllDiamondNum() + "星钻");
        baseViewHolder.setText(R.id.tv_withdraw_gold, bean.getAllWithdrawNum() + "星钻");


        if (unionType == 1) {
            //1.公会长，2.管理员，3.用户）
            baseViewHolder.setVisible(R.id.iv_more, bean.getIdentity() != 1);
        } else {
            baseViewHolder.setGone(R.id.iv_more, true);
        }
        ShapeTextView tvFamilyOwner = baseViewHolder.getView(R.id.tv_family_owner);
        if (bean.getIdentity() == 3) {
            tvFamilyOwner.setVisibility(View.GONE);
        } else {
            tvFamilyOwner.setVisibility(View.VISIBLE);
            tvFamilyOwner.setText(bean.getIdentity() == 1 ? "会长" : "管理员");
            ShapeBuilder shapeBuilder = tvFamilyOwner.getShapeBuilder();
            shapeBuilder.setShapeSolidColor(ColorUtils.getColor(bean.getIdentity() == 1 ? R.color.main_color : R.color.color_FFF689));
            shapeBuilder.into(tvFamilyOwner);
        }
//    baseViewHolder.setText(R.id.tvDiamondCount,s.getIncomeMonthNum()+"星钻");
//        baseViewHolder.setText(R.id.tvLiveTime,s.getMonthDuration()+"");
//        baseViewHolder.setText(R.id.tvTotalCoins,s.getInviteNum()+"星币");
//        baseViewHolder.setText(R.id.tvWithdrawCoins,s.getIncomePlaceNum()+"星币");
//        if(s.getInOut()==1){
//            baseViewHolder.setTextColor(R.id.tv_money,getContext().getResources().getColor(R.color.color_FF5D5F));
//        }else{
//            baseViewHolder.setTextColor(R.id.tv_money,getContext().getResources().getColor(R.color.future_text_secondary));
//        }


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

        UserDetailsLabelView userDetailsLabelView = baseViewHolder.getView(R.id.user_details_label_view);
        userDetailsLabelView.refreshItems(imageList);

    }

    private String formatLiveDuration(String secondsText) {
        if (ObjectUtils.isEmpty(secondsText)) {
            return "0\u79d2";
        }
        long totalSeconds;
        try {
            totalSeconds = Math.max(0, Long.parseLong(secondsText.trim()));
        } catch (NumberFormatException ignored) {
            return "0\u79d2";
        }
        long hours = totalSeconds / 3600;
        long minutes = totalSeconds % 3600 / 60;
        long seconds = totalSeconds % 60;
        StringBuilder result = new StringBuilder();
        if (hours > 0) {
            result.append(hours).append("\u5c0f\u65f6");
        }
        if (minutes > 0) {
            result.append(minutes).append("\u5206\u949f");
        }
        if (seconds > 0) {
            result.append(seconds).append("\u79d2");
        }
        return result.length() == 0 ? "0\u79d2" : result.toString();
    }
}
