package com.example.family_lib.adapter;

import androidx.annotation.NonNull;

import com.allen.library.helper.ShapeBuilder;
import com.allen.library.shape.ShapeTextView;
import com.benben.basecommon.imageload.ImageLoader;
import com.blankj.utilcode.util.ColorUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.ZhuboListBean;
import com.makeramen.roundedimageview.RoundedImageView;

public class FamilyUserAdapter extends BaseQuickAdapter<ZhuboListBean, BaseViewHolder> {
    public FamilyUserAdapter() {
        super(R.layout.item_family_user);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, ZhuboListBean gonghuiShoujiBean) {
        RoundedImageView ivHeader = viewHolder.getView(R.id.iv_header);
        ImageLoader.loadNetImage(ivHeader.getContext(), gonghuiShoujiBean.getAvatar(), ivHeader);
        viewHolder.setText(R.id.tv_name, gonghuiShoujiBean.getNickname());

        //身份（1.公会长，2.管理员，3.用户）
        if (gonghuiShoujiBean.getIdentity() == 1 || gonghuiShoujiBean.getIdentity() == 3) {
            ShapeTextView view = viewHolder.getView(R.id.tv_family_owner);
            viewHolder.setVisible(R.id.tv_family_owner, true);
            viewHolder.setText(R.id.tv_family_owner, gonghuiShoujiBean.getIdentity() == 1 ? "会长" : "管理员");
            ShapeBuilder shapeBuilder = view.getShapeBuilder();
            shapeBuilder.setShapeSolidColor(ColorUtils.getColor(gonghuiShoujiBean.getIdentity() == 1 ? R.color.main_color : R.color.color_FFF689));
            shapeBuilder.into(view);
        } else {
            viewHolder.setVisible(R.id.tv_family_owner, false);
        }

        viewHolder.setVisible(R.id.tv_family_owner, gonghuiShoujiBean.getIdentity() == 1);
    }
}
