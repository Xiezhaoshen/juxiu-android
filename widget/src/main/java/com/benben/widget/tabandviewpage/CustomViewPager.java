package com.benben.widget.tabandviewpage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.viewpager.widget.ViewPager;

public class CustomViewPager extends ViewPager {
    private boolean canSwipe = true;
    public CustomViewPager(Context context, AttributeSet attributeSet){
        super(context, attributeSet);
    }
    public void setCanScroll(boolean canScroll)
    {
        this.canSwipe = canScroll;
    }
    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        return canSwipe && super.onTouchEvent(ev);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        return canSwipe && super.onInterceptTouchEvent(ev);
    }

}
