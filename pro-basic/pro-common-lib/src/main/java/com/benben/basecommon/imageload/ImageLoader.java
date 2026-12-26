package com.benben.basecommon.imageload;

import static com.bumptech.glide.load.resource.bitmap.VideoDecoder.FRAME_OPTION;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.basecommon.BuildConfig;
import com.benben.basecommon.R;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;

import java.security.MessageDigest;


/**
 * 图片加载库
 */
public class ImageLoader {

    private static RequestManager glide;

    /**
     * 网络图片加载
     *
     * @param context
     * @param imageUrl
     * @param targetImageView
     */
    public static void loadNetImage(Context context, String imageUrl, ImageView targetImageView) {
        if (context == null) {
            return;
        }
        try {
            glide = Glide.with(context);
            glide.load(getOSSURL(imageUrl)).fitCenter().diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(targetImageView);
        } catch (Exception e) {

        }
    }


    public static void loadNetImage(Context context, String imageUrl, int errorDefaultImg, ImageView targetImageView) {
        try {
            glide = Glide.with(context);
            glide.load(getOSSURL(imageUrl)).fitCenter().diskCacheStrategy(DiskCacheStrategy.RESOURCE).error(errorDefaultImg).into(targetImageView);
        } catch (Exception e) {

        }
    }

    public static void loadNetImage(Context context, String imageUrl, int waitingImageId, int defaultImageId, ImageView targetImageView) {
        try {
            glide = Glide.with(context);
            glide.load(getOSSURL(imageUrl)).placeholder(waitingImageId).error(defaultImageId).fitCenter().diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(targetImageView);

        } catch (Exception e) {

        }
    }

    public static void loadNetImageNoCache(Context context, String imageUrl, int waitingImageId, int defaultImageId, ImageView targetImageView) {
        try {
            glide = Glide.with(context);
            glide.load(getOSSURL(imageUrl)).placeholder(waitingImageId).error(defaultImageId).fitCenter().skipMemoryCache(true).diskCacheStrategy(DiskCacheStrategy.NONE).into(targetImageView);

        } catch (Exception e) {

        }
    }

    public static void loadLocalImage(Context context, ImageView imageView, int url, int defaultImg) {
        if (imageView == null) {
            throw new IllegalArgumentException("argument error");
        }
        RequestOptions options = new RequestOptions();
        options.error(defaultImg);
        options.placeholder(defaultImg);
        options.diskCacheStrategy(DiskCacheStrategy.RESOURCE);
        options.skipMemoryCache(false);
        Glide.with(context).load(url).apply(options).listener(new RequestListener<Drawable>() {
            @Override
            public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                return false;
            }

            @Override
            public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                return false;
            }
        }).into(imageView);
    }

    public static void display(Context context, ImageView imageView, int url) {
        if (imageView == null) {
            throw new IllegalArgumentException("argument error");
        }
        RequestOptions options = new RequestOptions();
        options.error(R.color.gray_98);
        options.diskCacheStrategy(DiskCacheStrategy.ALL);
        options.skipMemoryCache(false);
        Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
    }


    /**
     * 圆角图
     *
     * @param context
     * @param imageView
     * @param url
     * @param waitingImageId
     * @param radius
     */
    public static void displayRound(Context context, ImageView imageView, String url, int waitingImageId, int radius) {
        try {
            RequestOptions options = new RequestOptions();
            options.error(waitingImageId);
            options.placeholder(waitingImageId);
            options.transform(new GlideRoundTransform(radius));
            options.diskCacheStrategy(DiskCacheStrategy.ALL);
            options.skipMemoryCache(false);
            Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
        } catch (Exception e) {

        }
    }

    public static void location(Context context, ImageView imageView, String url, int waitingImageId) {
        try {
            RequestOptions options = new RequestOptions();
            options.error(waitingImageId);
            options.placeholder(waitingImageId);
            options.diskCacheStrategy(DiskCacheStrategy.ALL);
            options.skipMemoryCache(false);
            Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
        } catch (Exception e) {

        }
    }

    /**
     * @param context
     * @param imageView
     * @param url
     * @param round
     */
    public static void displayRound(Context context, ImageView imageView, String url, int round) {
        try {
            RequestOptions options = new RequestOptions();
            options.transform(new GlideRoundTransform(round));
            options.diskCacheStrategy(DiskCacheStrategy.ALL);
            options.skipMemoryCache(false);
            Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
        } catch (Exception e) {

        }
    }

    /**
     * @param context
     * @param uri
     * @param imageView
     * @param frameTimeMicros
     * @param round
     * @return void
     * @author yangxin
     * @description 获取某一时间帧
     * @createTime 2021/7/15 11:27
     * @version 1.0
     */
    public static void loadVideoScreenshot(final Context context, String uri, ImageView imageView, long frameTimeMicros, final int round) {
        RequestOptions requestOptions = RequestOptions.frameOf(frameTimeMicros);
        requestOptions.set(FRAME_OPTION, MediaMetadataRetriever.OPTION_CLOSEST);
        requestOptions.transform(new BitmapTransformation() {
            private float radius = Resources.getSystem().getDisplayMetrics().density * round;

            @Override
            protected Bitmap transform(@NonNull BitmapPool pool, @NonNull Bitmap toTransform, int outWidth, int outHeight) {
                Bitmap bitmap = TransformationUtils.centerCrop(pool, toTransform, outWidth, outHeight);
                return roundCrop(pool, bitmap);
            }

            @Override
            public void updateDiskCacheKey(MessageDigest messageDigest) {
                try {
                    messageDigest.update((context.getPackageName() + "RotateTransform").getBytes("utf-8"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            public String getId() {
                return getClass().getName() + Math.round(radius);
            }


            private Bitmap roundCrop(BitmapPool pool, Bitmap source) {
                if (source == null) return null;

                Bitmap result = pool.get(source.getWidth(), source.getHeight(), Bitmap.Config.ARGB_8888);
                if (result == null) {
                    result = Bitmap.createBitmap(source.getWidth(), source.getHeight(), Bitmap.Config.ARGB_8888);
                }

                Canvas canvas = new Canvas(result);
                Paint paint = new Paint();
                paint.setShader(new BitmapShader(source, BitmapShader.TileMode.CLAMP, BitmapShader.TileMode.CLAMP));
                paint.setAntiAlias(true);
                RectF rectF = new RectF(0f, 0f, source.getWidth(), source.getHeight());
                canvas.drawRoundRect(rectF, radius, radius, paint);
                return result;
            }


        });
        Glide.with(context).load(uri).apply(requestOptions).into(imageView);
    }

    /**
     * @param context
     * @param imageView
     * @param url
     * @param errorImg
     */
    public static void displayRoundError(Context context, ImageView imageView, String url, int round, int errorImg) {
        try {
            RequestOptions options = new RequestOptions();
            options.error(errorImg);
            options.transform(new GlideRoundTransform(round));
            options.diskCacheStrategy(DiskCacheStrategy.ALL);
            options.skipMemoryCache(false);
            Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
        } catch (Exception e) {

        }
    }

    public static void displayRoundError(Context context, ImageView imageView, String url, int errorImg) {
        try {
            RequestOptions options = new RequestOptions();
            options.error(errorImg);
            options.transform(new GlideRoundTransform(5));
            options.diskCacheStrategy(DiskCacheStrategy.ALL);
            options.skipMemoryCache(false);
            Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
        } catch (Exception e) {

        }
    }

    /**
     * @param context
     * @param imageView
     * @param url
     * @param placeholder
     * @param error
     */
    public static void displayCircle(Context context, ImageView imageView, String url, int placeholder, int error) {
        try {
            if (url == null || TextUtils.isEmpty(url)) {
                imageView.setImageResource(error);
            } else {
                RequestOptions options = new RequestOptions();
                if (error != 0) {
                    options.error(error);
                }
                options.placeholder(placeholder);
                options.transform(new GlideCircleWithBorder(0, R.color.transparent));
                options.diskCacheStrategy(DiskCacheStrategy.ALL);
                options.skipMemoryCache(false);
                Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
            }
        } catch (Exception e) {

        }
    }

    /**
     * @param context
     * @param imageView
     * @param url
     */
    public static void displayCircle(Context context, ImageView imageView, String url) {
        try {
            RequestOptions options = new RequestOptions();
            options.transform(new GlideCircleWithBorder(0, R.color.transparent));
            options.diskCacheStrategy(DiskCacheStrategy.ALL);
            options.skipMemoryCache(false);
            Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
        } catch (Exception e) {

        }
    }

    /**
     * 圆图头像
     *
     * @param context
     * @param imageView
     * @param url
     */
    public static void displayCircle(Context context, ImageView imageView, String url, int err) {
        try {
            RequestOptions options = new RequestOptions();
            options.placeholder(err);
            options.error(err);
            options.transform(new GlideCircleWithBorder(0, R.color.transparent));
            options.diskCacheStrategy(DiskCacheStrategy.ALL);
            options.skipMemoryCache(false);
            Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
        } catch (Exception e) {

        }
    }

    /**
     * 圆图头像
     *
     * @param context
     * @param imageView
     * @param url
     */
    public static void displayCircle(Context context, ImageView imageView, int url, int err) {
        try {
            RequestOptions options = new RequestOptions();
            options.placeholder(err);
            options.error(err);
            options.transform(new GlideCircleWithBorder(0, R.color.transparent));
            options.diskCacheStrategy(DiskCacheStrategy.ALL);
            options.skipMemoryCache(false);
            Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
        } catch (Exception e) {

        }
    }


    public static void destroyGlide() {
        if (glide != null) {
//            glide.pauseRequests();
        }
    }

    /**
     * 普通图片加载处理加载异常问题
     *
     * @param context
     * @param imageView
     * @param url
     * @param error
     */
    public static void display(Context context, ImageView imageView, String url, int error) {
        if (imageView == null) {
            throw new IllegalArgumentException("argument error");
        }
        display(context, imageView, url, 0, error);
    }

    public static void display(Context context, ImageView imageView, String url, int placeholder, int error) {
        if (imageView == null) {
            throw new IllegalArgumentException("argument error");
        }
        if (url == null || TextUtils.isEmpty(url)) {
            imageView.setImageResource(error);
        } else {
            RequestOptions options = new RequestOptions();
            if (placeholder != 0) {
                options.placeholder(placeholder);
            }
            if (error != 0) {
                options.error(error);
            }
            options.diskCacheStrategy(DiskCacheStrategy.ALL);
            options.skipMemoryCache(false);
            options.centerCrop();
            Glide.with(context).load(url).apply(options).thumbnail(0.3f).into(imageView);
        }
    }

    public static String getOSSURL(String path) {
        if (TextUtils.isEmpty(path)) {
            return "";
        }
        if (path.contains("http://") || path.contains("https://")) {
            return path;
        }
        return BuildConfig.OSSURL + path;
    }
}
