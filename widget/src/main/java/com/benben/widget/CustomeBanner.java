package com.benben.widget;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.Nullable;

import com.youth.banner.Banner;

/**
 * 自定义 16:9的首页banner
 */
public class CustomeBanner extends Banner {
    public CustomeBanner(Context context) {
        super(context);
    }

    public CustomeBanner(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public CustomeBanner(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(getDefaultSize(0, widthMeasureSpec), getDefaultSize(0, heightMeasureSpec));
        // Children are just made to fill our space.
        int childWidthSize = getMeasuredWidth();
        int childHeightSize = getMeasuredHeight();
        heightMeasureSpec = MeasureSpec.makeMeasureSpec(childWidthSize / 10 * 4, MeasureSpec.EXACTLY);
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
