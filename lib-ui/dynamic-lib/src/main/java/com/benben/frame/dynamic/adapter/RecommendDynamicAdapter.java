package com.benben.frame.dynamic.adapter;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.dynamic.R;
import com.benben.frame.dynamic.bean.DynamicBean;
import com.benben.frame.dynamic.bean.EnchargeImageInfo;
import com.benben.frame.dynamic.util.DynamicTimeUtils;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.previewlibrary.GPreviewBuilder;
import com.previewlibrary.loader.VideoClickListener;

import java.util.ArrayList;
import java.util.List;

public class RecommendDynamicAdapter extends CommonQuickAdapter<DynamicBean.Records> {


    private String userId;

    public RecommendDynamicAdapter(String userId) {
        super(R.layout.item_recommend_dynamic);
        this.userId = userId;
        addChildClickViewIds(R.id.tv_thumb_num,
                R.id.riv_video_cover,
                R.id.rl_avatar,
                R.id.tv_attention,
                R.id.tv_delete);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder, DynamicBean.Records records) {
        String createTimeStr = DynamicTimeUtils.format(records.getCreateTime(), records.getCreateDate());
        if (ObjectUtils.isNotEmpty(createTimeStr)) {
            baseViewHolder.setText(R.id.tv_time, createTimeStr);
        }
        RoundedImageView rivHeader = baseViewHolder.getView(R.id.riv_header);
        ImageLoaderUtils.display(getContext(), rivHeader, records.getAvatar());

        if (userId.equals(records.getUserId())) {
            baseViewHolder.setGone(R.id.tv_attention, true);
            baseViewHolder.setVisible(R.id.tv_delete, true);
        } else {
            int whetherFollow = records.getWhetherFollow();
            TextView tvAttention = baseViewHolder.getView(R.id.tv_attention);
            tvAttention.setText(whetherFollow == 1 ? "已关注" : "+关注");
            tvAttention.setSelected(whetherFollow == 1);
            baseViewHolder.setVisible(R.id.tv_attention, true);
            baseViewHolder.setGone(R.id.tv_delete, true);
        }
        if (TextUtils.isEmpty(records.getDirectId())) {
            baseViewHolder.setGone(R.id.ring_view, true);
        } else {
            baseViewHolder.setVisible(R.id.ring_view, true);
        }

        baseViewHolder.setText(R.id.tv_name, records.getNickName());
        baseViewHolder.setGone(R.id.iv_sex, records.getSex() == 0);
        baseViewHolder.setImageResource(R.id.iv_sex, records.getSex() == 1 ? R.mipmap.ic_sex_man : R.mipmap.ic_sex_woman);


        baseViewHolder.setText(R.id.tv_content, records.getContent());
        if (records.getIsPosition() == 1) {
            baseViewHolder.setVisible(R.id.ll_location, true);
            baseViewHolder.setVisible(R.id.tv_city, true);

            if (TextUtils.isEmpty(records.getCityName())) {
                baseViewHolder.setText(R.id.tv_city, "未知");
            } else {
                baseViewHolder.setText(R.id.tv_city, records.getCityName() + "");
            }
        } else {
            baseViewHolder.setGone(R.id.ll_location, true);
            baseViewHolder.setGone(R.id.tv_city, true);
        }


        TextView tvThumb = baseViewHolder.getView(R.id.tv_thumb_num);

        if (records.getExistLike() == 1) {
            tvThumb.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_checked, 0, 0, 0);
        } else {
            tvThumb.setCompoundDrawablesRelativeWithIntrinsicBounds(R.mipmap.img_thumb_unchecked, 0, 0, 0);
        }
        tvThumb.setText(records.getLikeNum() + "");


        baseViewHolder.setText(R.id.tv_comment_num, records.getCommentNum() + "");


        ArrayList<String> imageStr = new ArrayList<>();

//        if (!TextUtils.isEmpty(records.getImgs())) {
        if (records.getType() == 1) {
            baseViewHolder.setGone(R.id.riv_video_cover, true);
            baseViewHolder.setGone(R.id.iv_play, true);

            String imagesUrl = records.getImgs();
            String[] split = null;
            split = imagesUrl.split(",");

            if (split != null) {
                for (int i = 0; i < split.length; i++) {
                    imageStr.add(split[i]);
                }
            } else {
                if (!TextUtils.isEmpty(imagesUrl)) {
                    imageStr.add(imagesUrl);
                }
            }

            RecyclerView recyclerView = baseViewHolder.getView(R.id.rv_img);
            DynamicImageAdapter dynamicImageAdapter = new DynamicImageAdapter();
            dynamicImageAdapter.setOnItemClickListener((adapter, view1, position) -> {

                List<EnchargeImageInfo> list = new ArrayList<>();
                for (String image : imageStr) {
                    EnchargeImageInfo imageInfo = new EnchargeImageInfo();
                    imageInfo.url = image;
                    list.add(imageInfo);
                }

                GPreviewBuilder.from((Activity) getContext())
                        .setData(list)
                        .setCurrentIndex(position)
                        .setSingleFling(true)//是否在黑屏区域点击返回
                        .setFullscreen(true)
                        .setType(GPreviewBuilder.IndicatorType.Number)
                        .setOnVideoPlayerListener(new VideoClickListener() {
                            @Override
                            public void onPlayerVideo(String url) {

                            }
                        })
                        .start();

            });

            if (imageStr.size() == 1) {
                recyclerView.setVisibility(View.GONE);
                baseViewHolder.setVisible(R.id.iv_image, true);

                RoundedImageView ivImage = baseViewHolder.getView(R.id.iv_image);
                ImageLoaderUtils.display(getContext(), ivImage, imageStr.get(0));
                ivImage.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        List<EnchargeImageInfo> list = new ArrayList<>();
                        for (String image : imageStr) {
                            EnchargeImageInfo imageInfo = new EnchargeImageInfo();
                            imageInfo.url = image;
                            list.add(imageInfo);
                        }

                        GPreviewBuilder.from((Activity) getContext())
                                .setData(list)
                                .setCurrentIndex(0)
                                .setSingleFling(true)//是否在黑屏区域点击返回
                                .setFullscreen(true)
                                .setType(GPreviewBuilder.IndicatorType.Number)
                                .setIsScale(true)
                                .setOnVideoPlayerListener(new VideoClickListener() {
                                    @Override
                                    public void onPlayerVideo(String url) {

                                    }
                                })
                                .start();
                    }
                });

            } else if (imageStr.size() == 2 || imageStr.size() == 4) {
                baseViewHolder.setGone(R.id.iv_image, true);
                recyclerView.setVisibility(View.VISIBLE);
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
                recyclerView.setAdapter(dynamicImageAdapter);

                dynamicImageAdapter.setList(imageStr);
            } else {
                Log.e("ywh", "imageStr-----" + imageStr.size());
                recyclerView.setVisibility(View.VISIBLE);
                baseViewHolder.setGone(R.id.iv_image, true);
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
                recyclerView.setAdapter(dynamicImageAdapter);
                dynamicImageAdapter.setList(imageStr);
            }
        } else if (!TextUtils.isEmpty(records.getVideoUrl())) {

            baseViewHolder.setVisible(R.id.riv_video_cover, true);
            baseViewHolder.setVisible(R.id.iv_play, true);
            baseViewHolder.setGone(R.id.rv_img, true);
            baseViewHolder.setGone(R.id.iv_image, true);

            RoundedImageView ivVideo = baseViewHolder.getView(R.id.riv_video_cover);
            ImageLoaderUtils.display(getContext(), ivVideo, records.getVideoUrl());
        } else {
            baseViewHolder.setGone(R.id.riv_video_cover, true);
            baseViewHolder.setGone(R.id.iv_play, true);
            baseViewHolder.setGone(R.id.rv_img, true);
            baseViewHolder.setGone(R.id.iv_image, true);
        }
    }


}
