package com.benben.room.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.room.R;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;

import java.io.File;
import java.io.FileInputStream;

/**
 * 装扮商城 / 个人装扮：聊天气泡预览（.9 底图 + 四角动效）。
 * dressType=2 时使用；头像框等仍走 EffectView。
 */
public final class DressBubblePreviewHelper {

    /** 个性装扮：聊天气泡 */
    public static final int DRESS_TYPE_CHAT_BUBBLE = 2;

    private DressBubblePreviewHelper() {
    }

    public static boolean isChatBubbleDress(int dressType) {
        return dressType == DRESS_TYPE_CHAT_BUBBLE;
    }

    public static void hide(@Nullable View previewRoot) {
        if (previewRoot != null) {
            previewRoot.setVisibility(View.GONE);
        }
    }

    /**
     * 展示气泡预览；失败时仍显示文案区，四角可空。
     */
    public static void bind(
            @NonNull Context context,
            @NonNull View previewRoot,
            @NonNull TextView tvBubble,
            @NonNull ImageView ivLt,
            @NonNull ImageView ivRt,
            @NonNull ImageView ivLb,
            @NonNull ImageView ivRb,
            @Nullable String bubbleImageUrl,
            @Nullable String bubbleEffectsUrl
    ) {
        previewRoot.setVisibility(View.VISIBLE);
        tvBubble.setText(R.string.dress_bubble_preview_sample);
        tvBubble.setTextColor(Color.WHITE);
        final int padL = SizeUtils.dp2px(NinePatchDrawableFactory.PADDING_LEFT_DP);
        final int padT = SizeUtils.dp2px(NinePatchDrawableFactory.PADDING_TOP_DP);
        final int padR = SizeUtils.dp2px(NinePatchDrawableFactory.PADDING_RIGHT_DP);
        final int padB = SizeUtils.dp2px(NinePatchDrawableFactory.PADDING_BOTTOM_DP);
        tvBubble.setPadding(padL, padT, padR, padB);
        tvBubble.setBackground(null);
        tvBubble.setTag(R.id.tv_msg, bubbleImageUrl);

        // 装扮预览 fl_bubble_body 已有 XML padding；cornerHost 传 null，避免 clear 清掉固定留白
        DynamicBubbleEffectsHelper.bindCorners(
                context,
                bubbleImageUrl,
                bubbleEffectsUrl,
                null,
                bubbleImageUrl,
                true,
                null,
                ivLt,
                ivRt,
                ivLb,
                ivRb
        );

        if (ObjectUtils.isEmpty(bubbleImageUrl)) {
            return;
        }
        final String requestUrl = bubbleImageUrl;
        Glide.with(context)
                .asFile()
                .load(bubbleImageUrl)
                .into(new CustomTarget<File>() {
                    @Override
                    public void onResourceReady(
                            @NonNull File resource,
                            @Nullable Transition<? super File> transition
                    ) {
                        ThreadUtils.executeByIo(new ThreadUtils.SimpleTask<BgResult>() {
                            @Override
                            public BgResult doInBackground() {
                                FileInputStream inputStream = null;
                                try {
                                    inputStream = new FileInputStream(resource);
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                    Bitmap bitmap = BitmapFactory.decodeStream(inputStream, null, options);
                                    if (bitmap == null) {
                                        return null;
                                    }
                                    Resources res = context.getResources();
                                    NinePatchDrawableFactory.BubbleBackgroundMeta meta =
                                            NinePatchDrawableFactory.createBubbleBackgroundMeta(res, bitmap);
                                    return new BgResult(meta.drawable, meta.isLight);
                                } catch (Throwable t) {
                                    return null;
                                } finally {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable ignored) {
                                        }
                                    }
                                }
                            }

                            @Override
                            public void onSuccess(BgResult result) {
                                Object tag = tvBubble.getTag(R.id.tv_msg);
                                if (result == null || result.drawable == null
                                        || requestUrl == null || !requestUrl.equals(tag)) {
                                    return;
                                }
                                tvBubble.setBackground(result.drawable);
                                Rect patchPad = new Rect();
                                if (result.drawable.getPadding(patchPad)) {
                                    tvBubble.setPadding(
                                            Math.max(patchPad.left, padL),
                                            Math.max(patchPad.top, padT),
                                            Math.max(patchPad.right, padR),
                                            Math.max(patchPad.bottom, padB));
                                }
                                tvBubble.setTextColor(result.light ? Color.BLACK : Color.WHITE);
                            }
                        });
                    }

                    @Override
                    public void onLoadCleared(@Nullable Drawable placeholder) {
                    }
                });
    }

    public static void clear(
            @Nullable View previewRoot,
            @Nullable TextView tvBubble,
            @Nullable ImageView ivLt,
            @Nullable ImageView ivRt,
            @Nullable ImageView ivLb,
            @Nullable ImageView ivRb
    ) {
        DynamicBubbleEffectsHelper.clearCorners(ivLt, ivRt, ivLb, ivRb);
        if (tvBubble != null) {
            tvBubble.setTag(R.id.tv_msg, null);
            tvBubble.setBackground(null);
        }
        hide(previewRoot);
    }

    private static final class BgResult {
        final Drawable drawable;
        final boolean light;

        BgResult(Drawable drawable, boolean light) {
            this.drawable = drawable;
            this.light = light;
        }
    }
}
