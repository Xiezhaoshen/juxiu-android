package com.benben.adapter;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.widget.R;
import com.makeramen.roundedimageview.RoundedImageView;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/9/29
 * Time: 15:48
 * 项目名称：loverv
 * 类名称：BannerHolder
 */
public class BannerHolder extends RecyclerView.ViewHolder {
    public RoundedImageView imageView;
    public BannerHolder(@NonNull View itemView) {
        super(itemView);
        imageView = itemView.findViewById(R.id.riv);
    }
}
