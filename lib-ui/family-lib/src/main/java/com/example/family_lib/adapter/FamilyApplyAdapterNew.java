package com.example.family_lib.adapter;

import android.app.Activity;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.widget.UserDetailsLabelView;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.family_lib.R;
import com.example.family_lib.bean.GonghuiShenqingBean;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * 创建日期   2024/12/31 17:32
 *
 * @author bcai
 * @类说明
 */
public class FamilyApplyAdapterNew extends CommonQuickAdapter<GonghuiShenqingBean> {

    private Activity mContext;
    private int      mType = 0;

    public FamilyApplyAdapterNew(Activity context, int type) {
        super(R.layout.item_family_list_new);
        this.mContext = context;
        this.mType = type;
        addChildClickViewIds(R.id.tv_submit, R.id.tv_refuse);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder baseViewHolder, GonghuiShenqingBean s) {

        baseViewHolder.setText(R.id.tv_name,s.getNickname()+"");

        ImageLoader.loadNetImage(getContext(), s.getAvatar(), baseViewHolder.getView(R.id.iv_header));

        //申请状态（0.申请中，1.公已同意，2.已拒绝）
        if(s.getApplyStatus().equals("0")){
            baseViewHolder.setVisible(R.id.tv_submit,true);
            baseViewHolder.setVisible(R.id.tv_refuse,true);
            baseViewHolder.setGone(R.id.tv_state,true);
        } else if(s.getApplyStatus().equals("1")){
            baseViewHolder.setGone(R.id.tv_submit,true);
            baseViewHolder.setGone(R.id.tv_refuse,true);
            baseViewHolder.setVisible(R.id.tv_state,true);
            baseViewHolder.setText(R.id.tv_state,"已同意");
        } else if(s.getApplyStatus().equals("2")){
            baseViewHolder.setGone(R.id.tv_submit,true);
            baseViewHolder.setGone(R.id.tv_refuse,true);
            baseViewHolder.setVisible(R.id.tv_state,true);
            baseViewHolder.setText(R.id.tv_state,"已拒绝");
        }
        List<UserDetailsLabelView.LabelItem> imageList = new ArrayList<>();
        //爵位
        if (ObjectUtils.isNotEmpty(s.getPeerageImage())) {
            String peerageImage = s.getPeerageImage();
            imageList.add(new UserDetailsLabelView.LabelItem(true, true, peerageImage));
        }
        //铭牌
        if (ObjectUtils.isNotEmpty(s.getNameplateName())) {
            String nameplateImage = s.getNameplateImage();
            String nameplateName = s.getNameplateName();
            imageList.add(new UserDetailsLabelView.LabelItem(false, nameplateImage, nameplateName,
                    ColorUtils.getColor(R.color.color_FFFFFF), 7, 0, 0));
        }
        //财富等级
        if (ObjectUtils.isNotEmpty(s.getWealthImage())) {
            String consumeImage = s.getWealthImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        //魅力等级
        if (ObjectUtils.isNotEmpty(s.getCharmImage())) {
            String consumeImage = s.getCharmImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }
        if (ObjectUtils.isNotEmpty(s.getLabelImage())) {
            String consumeImage = s.getLabelImage();
            imageList.add(new UserDetailsLabelView.LabelItem(false, true, consumeImage));
        }

        UserDetailsLabelView userDetailsLabelView =   baseViewHolder.getView(R.id.user_details_label_view);
        userDetailsLabelView.refreshItems(imageList);
    }
}
