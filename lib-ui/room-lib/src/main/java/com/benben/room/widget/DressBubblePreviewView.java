package com.benben.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.benben.room.R;
import com.benben.room.utils.DressBubblePreviewHelper;

/**
 * 装扮商城 / 个人装扮：聊天气泡（.9 + 四角动效）预览。
 */
public class DressBubblePreviewView extends FrameLayout {

    private final TextView tvBubble;
    private final ImageView ivLt;
    private final ImageView ivRt;
    private final ImageView ivLb;
    private final ImageView ivRb;

    public DressBubblePreviewView(@NonNull Context context) {
        this(context, null);
    }

    public DressBubblePreviewView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public DressBubblePreviewView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setClipChildren(false);
        setClipToPadding(false);
        LayoutInflater.from(context).inflate(R.layout.layout_dress_bubble_preview_inner, this, true);
        tvBubble = findViewById(R.id.tv_bubble_preview);
        ivLt = findViewById(R.id.iv_bubble_lt);
        ivRt = findViewById(R.id.iv_bubble_rt);
        ivLb = findViewById(R.id.iv_bubble_lb);
        ivRb = findViewById(R.id.iv_bubble_rb);
    }

    public void bind(@Nullable String bubbleImageUrl, @Nullable String bubbleEffectsUrl) {
        DressBubblePreviewHelper.bind(
                getContext(),
                this,
                tvBubble,
                ivLt,
                ivRt,
                ivLb,
                ivRb,
                bubbleImageUrl,
                bubbleEffectsUrl
        );
    }

    public void clearPreview() {
        DressBubblePreviewHelper.clear(this, tvBubble, ivLt, ivRt, ivLb, ivRb);
    }
}
