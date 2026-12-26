package com.benben.widget;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.Nullable;

import com.makeramen.roundedimageview.RoundedImageView;

public class CustomSquareImageView extends RoundedImageView {

    /**
     * 1:1的图片
     *
     * @param context
     */
    public CustomSquareImageView(Context context) {
        super(context);
    }

    public CustomSquareImageView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public CustomSquareImageView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(getDefaultSize(0, widthMeasureSpec), getDefaultSize(0, heightMeasureSpec));
        // Children are just made to fill our space.
        int childWidthSize = getMeasuredWidth();
        int childHeightSize = getMeasuredHeight();
        // 高度和宽度一样
        heightMeasureSpec = MeasureSpec.makeMeasureSpec(childWidthSize / 1 * 1, MeasureSpec.EXACTLY);
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}

