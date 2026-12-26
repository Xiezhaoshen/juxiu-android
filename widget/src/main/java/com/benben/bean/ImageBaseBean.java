package com.benben.bean;

import android.graphics.Rect;

import androidx.annotation.Nullable;

import com.benben.utils.MediaFile;
import com.previewlibrary.enitity.IThumbViewInfo;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/28
 * Time: 15:10
 * 项目名称：base-demo
 * 类名称：ImageBaseBean
 */
public abstract class ImageBaseBean implements IThumbViewInfo {
    private Rect mBounds; // 记录坐标


    public void setmBounds(Rect mBounds) {
        this.mBounds = mBounds;
    }

    public abstract String imageUrl();
    public boolean isVideo(){
        return MediaFile.isVideoFileType(imageUrl());
    }

    @Override
    public String getUrl() {
        return imageUrl();
    }

    @Nullable
    @Override
    public String getVideoUrl() {
        String url = "";
        url =  MediaFile.isVideoFileType(imageUrl())?imageUrl():"";
        return url;
    }

    @Override
    public Rect getBounds() {
        return mBounds;
    }
}
