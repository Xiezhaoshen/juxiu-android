package com.benben.picture.selectgvimage.picture;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;

import com.benben.picture.R;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;

import jp.wasabeef.glide.transformations.BlurTransformation;
import jp.wasabeef.glide.transformations.GrayscaleTransformation;

/**
 * @author：luck
 * @date：2021/7/14 3:15 PM
 * @describe：ImageLoaderUtils
 */
public class ImageLoaderUtils {

    public static boolean assertValidRequest(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            return !isDestroy(activity);
        } else if (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof Activity) {
                Activity activity = (Activity) contextWrapper.getBaseContext();
                return !isDestroy(activity);
            }
        }
        return true;
    }

    private static boolean isDestroy(Activity activity) {
        if (activity == null) {
            return true;
        }
        return activity.isFinishing() || activity.isDestroyed();
    }


    public static void display(Context context, ImageView imageView, Object uri) {
        Glide.with(context)
                .load(uri)
                .placeholder(imageView.getDrawable())
                .skipMemoryCache(false)
                .dontAnimate()
                .apply(new RequestOptions().centerCrop().error(R.mipmap.banner_default))
                .into(imageView);
    }


    public static void displayBlur(Context context, ImageView imageView, Object uri) {
        Glide.with(context).load(uri)
                .placeholder(imageView.getDrawable())
                .apply(new RequestOptions().centerCrop())
                .apply(RequestOptions.bitmapTransform(new BlurTransformation(50, 50)))
                .into(imageView);
    }

    /**
     * 加载黑白色图片
     *
     * @param context
     * @param imageUrl
     * @param targetImageView
     */
    public static void loadInvertImage(Context context, String imageUrl, ImageView targetImageView) {
        Glide.with(context)
                .load(imageUrl)
                .apply(RequestOptions.bitmapTransform(
                        new MultiTransformation<>(
                                new CenterCrop(),
                                new GrayscaleTransformation()
                        )))
                .into(targetImageView);
    }
}
