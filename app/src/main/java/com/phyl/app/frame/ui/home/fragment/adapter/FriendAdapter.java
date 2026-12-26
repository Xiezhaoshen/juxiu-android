package com.phyl.app.frame.ui.home.fragment.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.phyl.app.R;
import com.phyl.app.frame.bean.FriendBean;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

import java.util.ArrayList;

public class FriendAdapter extends BaseQuickAdapter<FriendBean, BaseViewHolder> {
    public FriendAdapter() {
        super(R.layout.item_contacts);
        addChildClickViewIds( R.id.iv_avatar,R.id.tv_flow_status);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, FriendBean friendBean) {
        String avatar = friendBean.getAvatar();
        String colorTone = friendBean.getColorTone();
        TextView tvAttention = viewHolder.getView(R.id.tv_flow_status);
        int attentionStatus = friendBean.getAttentionStatus();
        switch (attentionStatus) {
            case 0:
            case 1:
                tvAttention.setText("+关注");
                tvAttention.setSelected(false);
                break;
            case 2:
                tvAttention.setText("已关注");
                tvAttention.setSelected(true);
                break;
            case 3:
                tvAttention.setText("互相关注");
                tvAttention.setSelected(true);
                break;
        }
        RoundedImageView ivAvatar = viewHolder.getView(R.id.iv_avatar);
        ImageView ivVip = viewHolder.getView(R.id.iv_vip);
        UserDetailsLabelView userDetailsLabel = viewHolder.getView(R.id.user_details_label);
        ImageLoader.loadNetImage(getContext(), avatar, R.mipmap.ava_default, ivAvatar);

        viewHolder.setText(R.id.tv_nick_name, friendBean.getNickname());
        if (ObjectUtils.isNotEmpty(colorTone)) {
            viewHolder.setTextColor(R.id.tv_nick_name, ColorUtils.string2Int(colorTone));
        } else {
            viewHolder.setTextColor(R.id.tv_nick_name, ColorUtils.getColor(R.color.white));
        }
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);

        int sex = friendBean.getSex();
        ivSex.setVisibility(sex > 0 ? View.VISIBLE : View.GONE);
        ivSex.setImageResource(sex == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);

        // 爵位统一走 LabelView（支持 peerageImage 为 VAP）
        ivVip.setVisibility(View.GONE);
        ArrayList<UserDetailsLabelView.LabelItem> objects = new ArrayList<>();
        String peerageImage = friendBean.getPeerageImage();
        String charmImage = friendBean.getCharmImage();
        String wealthImage = friendBean.getWealthImage();
        if (ObjectUtils.isNotEmpty(peerageImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, peerageImage));
        }
        //财富
        if (ObjectUtils.isNotEmpty(wealthImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, wealthImage));
        }
        //魅力
        if (ObjectUtils.isNotEmpty(charmImage)) {
            objects.add(new UserDetailsLabelView.LabelItem(false, true, charmImage));
        }
        //铭牌
        if (ObjectUtils.isNotEmpty(friendBean.getNameplateName())) {
            String nameplateImage = friendBean.getNameplateImage();
            String nameplateName = friendBean.getNameplateName();
            objects.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, nameplateName,
                    ColorUtils.getColor(com.benben.frame.user.R.color.color_FFFFFF), 7, 0, 0));
        }
        userDetailsLabel.refreshItems(objects);
    }
}
