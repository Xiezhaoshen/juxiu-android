package com.phyl.app.frame.ui.message.adapter;

import android.text.Html;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.phyl.app.R;
import com.phyl.app.frame.ui.message.bean.InteractionMessageBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.blankj.utilcode.util.StringUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;

public class InteractionMessageAdapter extends CommonQuickAdapter<InteractionMessageBean.Records> {

    public InteractionMessageAdapter() {
        super(R.layout.item_interaction_message);
        addChildClickViewIds(R.id.riv_header);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, InteractionMessageBean.Records bean) {
        RoundedImageView rivHeader = baseViewHolder.getView(R.id.riv_header);
        ImageLoaderUtils.display(getContext(), rivHeader, bean.getAvatar());

        baseViewHolder.setText(R.id.tv_name, bean.getNickname());

        baseViewHolder.setText(R.id.tv_title, bean.getContent());
        baseViewHolder.setText(R.id.tv_time, bean.getCreateData());

        //	消息类型 1：系统通知 2：点赞动态 3.评论动态 4.回复了评论
        //消息类型: 1：官方通知 4：赞我的 5：评论我的 6,回复评论。7赞评论
        switch (bean.getType()) {
            case 4:
                if (bean.getUserDelFlag() == 1) {
                    baseViewHolder.setText(R.id.tv_content, "该用户已注销");
                } else if (bean.getPostDelFlag() == 1) {
                    baseViewHolder.setText(R.id.tv_content, "该动态已删除");
                } else {
                    baseViewHolder.setText(R.id.tv_content, bean.getTitle());
                }
                break;
            case 5:
                if (bean.getUserDelFlag() == 1) {
                    baseViewHolder.setText(R.id.tv_content, "该用户已注销");
                } else if (bean.getPostDelFlag() == 1) {
                    baseViewHolder.setText(R.id.tv_content, "该动态已删除");
                } else if (bean.getPostCommentDelFlag() == 1) {
                    baseViewHolder.setText(R.id.tv_content, "该评论已删除");
                } else {
                    baseViewHolder.setText(R.id.tv_content, "回复了你：" + bean.getTitle());
                }
                break;
            case 6:
                if (bean.getUserDelFlag() == 1) {
                    baseViewHolder.setText(R.id.tv_content, "该用户已注销");
                } else if (bean.getPostDelFlag() == 1) {
                    baseViewHolder.setText(R.id.tv_content, "该动态已删除");
                } else if (bean.getPostCommentDelFlag() == 1) {
                    baseViewHolder.setText(R.id.tv_content, "该评论已删除");
                } else {
                    baseViewHolder.setText(R.id.tv_content, "回复了你的评论：" + setComment(bean.getTitle()));
                }
                break;
            case 7:
                if (bean.getUserDelFlag() == 1) {
                    baseViewHolder.setText(R.id.tv_content, "该用户已注销");
                } else {
                    baseViewHolder.setText(R.id.tv_content, bean.getTitle());
                }
                break;
        }

        RoundedImageView rivCover = baseViewHolder.getView(R.id.riv_cover);

        if (bean.getType() == 1) {
            rivCover.setVisibility(View.VISIBLE);
            if (!TextUtils.isEmpty(bean.getImgs())) {
                String[] images = bean.getImgs().split(",");
                ImageLoaderUtils.display(getContext(), rivCover, images[0]);
            }
        } else if (bean.getType() == 2) {
            rivCover.setVisibility(View.VISIBLE);
            ImageLoaderUtils.display(getContext(), rivCover, bean.getVideoCoverUrl());
        } else {
            if (StringUtils.isEmpty(bean.getVideoCoverUrl())) {
                rivCover.setVisibility(View.GONE);
            } else {
                rivCover.setVisibility(View.VISIBLE);
                ImageLoaderUtils.display(getContext(), rivCover, bean.getVideoCoverUrl());
            }
        }


    }

    private String setComment(String title) {
        return Html.fromHtml("<font color='#FEA30F'>$title</font>").toString();
    }
}
