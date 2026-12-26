package com.benben.frame.user.adapter;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.adapter.CommonQuickAdapter;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.dynamic.adapter.DynamicImageAdapter;
import com.benben.frame.dynamic.adapter.MyAttentionCharacterAdapter;
import com.benben.frame.dynamic.bean.EnchargeImageInfo;
import com.benben.frame.user.R;
import com.benben.frame.user.bean.DynamicBean;
import com.benben.picture.selectgvimage.picture.ImageLoaderUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.previewlibrary.GPreviewBuilder;
import com.previewlibrary.loader.VideoClickListener;

import java.util.ArrayList;
import java.util.List;

public class UserDynamicAdapter extends CommonQuickAdapter<DynamicBean.Records> {

    private String userId;

    public UserDynamicAdapter(String userId) {
        super(com.benben.frame.dynamic.R.layout.item_recommend_dynamic);
        this.userId = userId;
        addChildClickViewIds(com.benben.frame.dynamic.R.id.tv_thumb_num,
                com.benben.frame.dynamic.R.id.riv_header,
                com.benben.frame.dynamic.R.id.riv_video_cover);
    }


    @Override
    protected void convert(@NonNull BaseViewHolder baseViewHolder,DynamicBean.Records records) {
        Log.e("ywh","  "+records.getNickName()+"    "+userId+"   "+records.getUserId());
        if (userId.equals(records.getUserId())) {
        } else {

        }

        RoundedImageView rivHeader = baseViewHolder.getView(com.benben.frame.dynamic.R.id.riv_header);
        ImageLoaderUtils.display(getContext(), rivHeader, records.getAvatar());

        baseViewHolder.setText(com.benben.frame.dynamic.R.id.tv_name, records.getNickName());

        if (records.getSex() == 0) {
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.iv_sex, true);
        } else if (records.getSex() == 1) {
            baseViewHolder.setVisible(com.benben.frame.dynamic.R.id.iv_sex, true);
            baseViewHolder.setImageResource(com.benben.frame.dynamic.R.id.iv_sex, com.benben.frame.dynamic.R.mipmap.icon_sex_man);
        } else if (records.getSex() == 2) {
            baseViewHolder.setVisible(com.benben.frame.dynamic.R.id.iv_sex, true);
            baseViewHolder.setImageResource(com.benben.frame.dynamic.R.id.iv_sex, com.benben.frame.dynamic.R.mipmap.icon_sex_women);
        }





        baseViewHolder.setText(com.benben.frame.dynamic.R.id.tv_content, records.getContent());


        if (TextUtils.isEmpty(records.getHomeCity())) {
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.tv_city, true);
        } else {
            baseViewHolder.setVisible(com.benben.frame.dynamic.R.id.tv_city, true);
            baseViewHolder.setText(com.benben.frame.dynamic.R.id.tv_city,records.getHomeCity()+"");

        }

        TextView tvThumb = baseViewHolder.getView(com.benben.frame.dynamic.R.id.tv_thumb_num);

        if (records.getExistLike() == 1) {
            tvThumb.setCompoundDrawablesRelativeWithIntrinsicBounds(com.benben.frame.dynamic.R.mipmap.img_thumb_checked, 0, 0, 0);
        } else {
            tvThumb.setCompoundDrawablesRelativeWithIntrinsicBounds(com.benben.frame.dynamic.R.mipmap.img_thumb_unchecked, 0, 0, 0);
        }
        tvThumb.setText(records.getLikeNum() + "");


        baseViewHolder.setText(com.benben.frame.dynamic.R.id.tv_comment_num, records.getCommentNum() + "");


        ArrayList<String> imageStr = new ArrayList<>();

        if (!TextUtils.isEmpty(records.getImgs())) {
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.riv_video_cover, true);
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.iv_play, true);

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

            RecyclerView recyclerView = baseViewHolder.getView(com.benben.frame.dynamic.R.id.rv_img);
            com.benben.frame.dynamic.adapter.DynamicImageAdapter dynamicImageAdapter = new DynamicImageAdapter();
            dynamicImageAdapter.setOnItemClickListener((adapter, view1, position) -> {

                List<com.benben.frame.dynamic.bean.EnchargeImageInfo> list = new ArrayList<>();
                for (String image : imageStr) {
                    com.benben.frame.dynamic.bean.EnchargeImageInfo imageInfo = new com.benben.frame.dynamic.bean.EnchargeImageInfo();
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
                baseViewHolder.setVisible(com.benben.frame.dynamic.R.id.iv_image, true);

                ImageView ivImage = baseViewHolder.getView(com.benben.frame.dynamic.R.id.iv_image);
                ImageLoaderUtils.display(getContext(), ivImage, imageStr.get(0));
                ivImage.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        List<com.benben.frame.dynamic.bean.EnchargeImageInfo> list = new ArrayList<>();
                        for (String image : imageStr) {
                            com.benben.frame.dynamic.bean.EnchargeImageInfo imageInfo = new EnchargeImageInfo();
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
                baseViewHolder.setGone(com.benben.frame.dynamic.R.id.iv_image, true);
                recyclerView.setVisibility(View.VISIBLE);
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
                recyclerView.setAdapter(dynamicImageAdapter);

                dynamicImageAdapter.setList(imageStr);
            } else {
                recyclerView.setVisibility(View.VISIBLE);
                baseViewHolder.setGone(com.benben.frame.dynamic.R.id.iv_image, true);
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
                recyclerView.setAdapter(dynamicImageAdapter);
                dynamicImageAdapter.setList(imageStr);
            }
        } else if (!TextUtils.isEmpty(records.getVideoUrl())) {

            baseViewHolder.setVisible(com.benben.frame.dynamic.R.id.riv_video_cover, true);
            baseViewHolder.setVisible(com.benben.frame.dynamic.R.id.iv_play, true);
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.rv_img, true);
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.iv_image, true);

            RoundedImageView ivVideo = baseViewHolder.getView(com.benben.frame.dynamic.R.id.riv_video_cover);
            ImageLoaderUtils.display(getContext(), ivVideo, records.getVideoUrl());
        } else {
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.riv_video_cover, true);
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.iv_play, true);
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.rv_img, true);
            baseViewHolder.setGone(com.benben.frame.dynamic.R.id.iv_image, true);
        }
    }


}
