package com.benben.room.widget.room;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

import com.benben.bean.RoomSeatBean;
import com.blankj.utilcode.util.ObjectUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;

public abstract class LayoutRoomView extends FrameLayout {


    public LayoutRoomView(@NonNull Context context) {
        super(context);
    }

    public LayoutRoomView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public LayoutRoomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public LayoutRoomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }
    public void loadGif(RoomSeatBean roomSeatBean, ImageView imageView) {
        String wheatGif = roomSeatBean.getWheatGifs().peek();
        String userId = roomSeatBean.getUserId();
        if (ObjectUtils.isNotEmpty(wheatGif)) {
            imageView.setVisibility(View.VISIBLE);
            imageView.measure(0, 0);
            imageView.post(() -> Glide.with(imageView.getContext())
                    .asGif()
                    .skipMemoryCache(true)
                    .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                    .load(wheatGif)
                    .override(imageView.getMeasuredWidth(), imageView.getMeasuredHeight())
                    .listener(new RequestListener<GifDrawable>() {
                        @Override
                        public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @NonNull Target<GifDrawable> target, boolean isFirstResource) {
                            gifPlayEnd(roomSeatBean, imageView);
                            return false;
                        }

                        @Override
                        public boolean onResourceReady(@NonNull GifDrawable resource, @NonNull Object model, Target<GifDrawable> target, @NonNull DataSource dataSource, boolean isFirstResource) {
                            resource.registerAnimationCallback(new Animatable2Compat.AnimationCallback() {
                                @Override
                                public void onAnimationStart(Drawable drawable) {
                                    super.onAnimationStart(drawable);
                                }

                                @Override
                                public void onAnimationEnd(Drawable drawable) {
                                    gifPlayEnd(roomSeatBean, imageView);
                                }
                            });
                            resource.setLoopCount(1);
                            resource.start();
                            return false;
                        }
                    }).into(imageView));
        } else {
            Glide.with(imageView).clear(imageView);
            imageView.setVisibility(View.GONE);
        }
    }

    private void gifPlayEnd(RoomSeatBean roomSeatBean, ImageView imageView) {
        roomSeatBean.getWheatGifs().poll();
        String gif = roomSeatBean.getWheatGifs().peek();
        if (ObjectUtils.isNotEmpty(gif)) {
            imageView.setVisibility(View.VISIBLE);
            loadGif(roomSeatBean, imageView);
        } else {
            imageView.setImageDrawable(null);
            imageView.setVisibility(View.GONE);
        }
    }
}
