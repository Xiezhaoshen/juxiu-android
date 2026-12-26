package com.benben.adapter;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

import androidx.databinding.BindingAdapter;


import com.benben.basecommon.imageload.ImageLoader;
import com.benben.widget.R;
import com.benben.widget.pictureshow.BigImageUtils;
import com.bumptech.glide.Glide;

import java.util.ArrayList;


public class ImageViewAdapter {
    @BindingAdapter("android:src")
    public static void setSrc(ImageView view, Bitmap bitmap) {
        view.setImageBitmap(bitmap);
    }

    @BindingAdapter("android:src")
    public static void setSrc(ImageView view, int resId) {
        view.setImageResource(resId);
    }

    @BindingAdapter("imageUrl")
    public static void setSrc(ImageView imageView, String url) {
        Glide.with(imageView.getContext()).load(ImageLoader.getOSSURL(url))
                .placeholder(R.mipmap.ic_default_wide)
                .error(R.mipmap.ic_default_wide)
                .into(imageView);
    }


    @BindingAdapter("imageUrlOnClick")
    public static void setSrcs(ImageView imageView, String url) {
        Glide.with(imageView.getContext()).load(ImageLoader.getOSSURL(url))
                .placeholder(R.mipmap.ic_default_wide)
                .error(R.mipmap.ic_default_wide)
                .into(imageView);


        ArrayList<String> urlList = new ArrayList<>();
        urlList.add(ImageLoader.getOSSURL(url));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              BigImageUtils.showBigImage((Activity) imageView.getContext(), 0, urlList);
            }
        });

    }




    @BindingAdapter({"imageUrl", "placeHolder" })
    public static void setSrc(ImageView imageView, String url, Integer holderDrawable ) {
        Glide.with(imageView.getContext()).load(ImageLoader.getOSSURL(url))
                .placeholder(holderDrawable)
                .error(holderDrawable)
                .into(imageView);

    }


}