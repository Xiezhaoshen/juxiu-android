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

public class ApplyWheatAdapter extends BaseQuickAdapter<UserApplyWheatListBean, BaseViewHolder> {
    public ApplyWheatAdapter() {
        super(R.layout.item_apply_wheat);
        addChildClickViewIds(R.id.riv_header, R.id.tv_remove, R.id.tv_refuse, R.id.tv_apply);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, UserApplyWheatListBean userApplyWheatListBean) {
        RoundedImageView ivAvatar = viewHolder.getView(R.id.riv_header);
        UserDetailsLabelView userDetailsLabelView = viewHolder.getView(R.id.user_details_label);
        TextView tvName = viewHolder.getView(R.id.tv_name);
        ImageView ivSex = viewHolder.getView(R.id.iv_sex);
        ImageView ivLevel = viewHolder.getView(R.id.iv_level);
        ImageLoader.loadNetImage(ivAvatar.getContext(), userApplyWheatListBean.getAvatar(), R.mipmap.ava_default, ivAvatar);
        tvName.setText(userApplyWheatListBean.getNickname());
        ivSex.setVisibility(userApplyWheatListBean.getSex() > 0 ? View.VISIBLE : View.GONE);
        ivSex.setImageResource(userApplyWheatListBean.getSex() == 2 ? R.mipmap.ic_sex_woman : R.mipmap.ic_sex_man);
        // 爵位统一走 LabelView（支持 peerageImage 为 VAP）
        ivLevel.setVisibility(View.GONE);
        List<UserDetailsLabelView.LabelItem> imageList = new ArrayList<>();
        if (ObjectUtils.isNotEmpty(userApplyWheatListBean.getPeerageImage())) {
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, userApplyWheatListBean.getPeerageImage()));
        }
        //财富等级
        if (ObjectUtils.isNotEmpty(userApplyWheatListBean.getWealthImage())) {
            String consumeImage = userApplyWheatListBean.getWealthImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        //魅力等级
        if (ObjectUtils.isNotEmpty(userApplyWheatListBean.getCharmImage())) {
            String consumeImage = userApplyWheatListBean.getCharmImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        userDetailsLabelView.refreshItems(imageList);
    }

    public void remove(String mackId) {
        UserApplyWheatListBean data = null;
        for (UserApplyWheatListBean datum : getData()) {
            if (datum.getMackId().equals(mackId)) {
                data = datum;
                break;
            }
        }
        if (data != null) {
            remove(data);
        }
    }
}
