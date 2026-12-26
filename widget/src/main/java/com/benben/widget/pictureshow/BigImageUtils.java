package com.benben.widget.pictureshow;

import android.app.Activity;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.ImageBean;
import com.previewlibrary.GPreviewBuilder;
import com.previewlibrary.loader.VideoClickListener;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/10/19
 * Time: 2:48 下午
 * 项目名称：loverv
 * 类名称：查看大图
 */
public class BigImageUtils {
    public static void showBigImage(Activity context, int position, List<String> imags, boolean isNet) {
        if (imags == null || position >= imags.size()) {
            return;
        }
        List<ImageBean> list = new ArrayList<>();
        for (int i = 0; i < imags.size(); i++) {
            if (isNet) {
                list.add(new ImageBean(ImageLoader.getOSSURL(imags.get(i))));
            } else {
                list.add(new ImageBean(imags.get(i)));
            }
        }
        GPreviewBuilder.from(context)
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
    }

    public static void showBigImage(Activity context, int position, List<String> imags) {
        showBigImage(context, position, imags, true);
    }

}
