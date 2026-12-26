package com.benben.widget;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;

public class NestedScrollableViewPager extends ViewPager {
    public NestedScrollableViewPager(@NonNull Context context) {
        super(context);
    }

    public NestedScrollableViewPager(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public boolean canScrollVertically(int direction) {
        return true;
    }
}
