package com.benben.frame.base.utils;

import android.widget.ImageView;

import androidx.databinding.BindingAdapter;

import com.benben.basecommon.R;
import com.benben.basecommon.imageload.ImageLoader;
import com.benben.frame.base.app.BaseApplication;
import com.benben.widget.CustomMineTextView;
import com.bumptech.glide.Glide;

/**
 * author : yzhg
 * 包名: com.benben.base.model
 * 时间: 2023-03-14 15:48
 * 描述：
 */
public class BindingGlideImage {

    @BindingAdapter({"imageGlide", "isLocal","defaultImage"})
    public static void glideImage(ImageView view, String url, Boolean isLocal,int defaultImage){
       if(!isLocal) ImageLoader.loadNetImage(BaseApplication.instance,url,defaultImage>0?defaultImage:R.mipmap.banner_default,view);
       else  Glide.with(BaseApplication.instance).load(url).error(defaultImage>0?defaultImage:R.mipmap.banner_default).into(view);
    }


    @BindingAdapter({"ctv_right"})
    public static void customMineTextView(CustomMineTextView view, String url){
            view.setRightText(url);
    }
}
