package com.benben.frame.user.adapter;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.FriendApplyBean;
import com.blankj.utilcode.util.ColorUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

import java.util.List;

public class FriendApplyAdapter extends BaseQuickAdapter<FriendApplyBean, BaseViewHolder> {

    private final int type;//1收到的，2：发出的

    public FriendApplyAdapter(int type) {
        super(R.layout.item_friend_notice);
        addChildClickViewIds(R.id.tv_agree_apply, R.id.tv_refuse_apply, R.id.iv_avatar);
        this.type = type;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder viewHolder, FriendApplyBean friendApplyBean) {
        TextView tv = viewHolder.getView(R.id.tv);
        TextView tvApplyStatus = viewHolder.getView(R.id.tv_apply_status);
        int type1 = friendApplyBean.getType();
        tv.setText(type == 1 ? String.format("邀请您成为%s", type1 == 1 ? "CP" : friendApplyBean.getRelationName()) : String.format("邀请Ta成为%s", type1 == 1 ? "CP" : friendApplyBean.getRelationName()));
        String avatar = friendApplyBean.getUserAvatar();
        ImageLoader.loadNetImage(getContext(), avatar, R.mipmap.ava_default, viewHolder.getView(R.id.iv_avatar));
        String goodsImage = friendApplyBean.getGoodsImage();
        ImageLoader.loadNetImage(getContext(), goodsImage, viewHolder.getView(R.id.iv_gift_cover));
        String goodsName = friendApplyBean.getGoodsName();
        viewHolder.setText(R.id.tv_gift_name, goodsName);
        String nickname = friendApplyBean.getUserName();
        viewHolder.setText(R.id.tv_nick_name, nickname);
        int applyStatus = friendApplyBean.getApplyStatus();//0:申请中，1：已同意，2：已拒绝
        LinearLayout llApplyStatus = viewHolder.getView(R.id.ll_apply_status);
        switch (applyStatus) {
            case 0:
                tvApplyStatus.setText("等待同意");
                tvApplyStatus.setTextColor(ColorUtils.getColor(R.color.main_color));
                tvApplyStatus.setSelected(true);
                break;
            case 1:
                tvApplyStatus.setText("已接受");
                tvApplyStatus.setTextColor(ColorUtils.getColor(R.color.color_CACCD1));
                tvApplyStatus.setSelected(false);
                break;
            case 2:
                tvApplyStatus.setText("已拒绝");
                tvApplyStatus.setTextColor(ColorUtils.getColor(R.color.color_FF6F6F));
                tvApplyStatus.setSelected(false);
                break;
        }
        if (type == 2) {
            llApplyStatus.setVisibility(View.GONE);
        } else {
            if (applyStatus == 0) {
                llApplyStatus.setVisibility(View.VISIBLE);
            } else {
                llApplyStatus.setVisibility(View.GONE);
            }
        }
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, FriendApplyBean item, @NonNull List<?> payloads) {
        if (!payloads.isEmpty()) {
            TextView tvApplyStatus = holder.getView(R.id.tv_apply_status);
            int applyStatus = item.getApplyStatus();//0:申请中，1：已同意，2：已拒绝
            LinearLayout llApplyStatus = holder.getView(R.id.ll_apply_status);
            switch (applyStatus) {
                case 0:
                    tvApplyStatus.setText("等待同意");
                    tvApplyStatus.setTextColor(ColorUtils.getColor(R.color.main_color));
                    tvApplyStatus.setSelected(true);
                    break;

                case 1:
                    tvApplyStatus.setText("已接受");
                    tvApplyStatus.setTextColor(ColorUtils.getColor(R.color.color_CACCD1));
                    tvApplyStatus.setSelected(false);
                    break;
                case 2:
                    tvApplyStatus.setText("已拒绝");
                    tvApplyStatus.setTextColor(ColorUtils.getColor(R.color.color_FF6F6F));
                    tvApplyStatus.setSelected(false);
                    break;
            }
            if (type == 2) {
                llApplyStatus.setVisibility(View.GONE);
            } else {
                if (applyStatus == 0) {
                    llApplyStatus.setVisibility(View.VISIBLE);
                } else {
                    llApplyStatus.setVisibility(View.GONE);
                }
            }
        }
    }
}
