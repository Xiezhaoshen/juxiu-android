package com.benben.room.widget;


import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
// GridPagerRecyclerView.java
public class GridPagerRecyclerView extends RecyclerView {
    private float startX = 0;
    private final int columnCount = 4; // 网格列数
    private final int pageSize = 8; // 每页数量 (4列×2行)

    public GridPagerRecyclerView(Context context) {
        super(context);
        setupLayoutManager();
    }

    public GridPagerRecyclerView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        setupLayoutManager();
    }

    public GridPagerRecyclerView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setupLayoutManager();
    }

    private void setupLayoutManager() {
        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 2, HORIZONTAL, false);
        setLayoutManager(layoutManager);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent e) {
        switch (e.getAction()) {
            case MotionEvent.ACTION_DOWN:
                startX = e.getX();
                getParent().requestDisallowInterceptTouchEvent(true);
                break;
            case MotionEvent.ACTION_MOVE:
                handleHorizontalScroll(e);
                break;
        }
        return super.onInterceptTouchEvent(e);
    }

    private void handleHorizontalScroll(MotionEvent e) {
        float deltaX = e.getX() - startX;
        GridLayoutManager lm = (GridLayoutManager) getLayoutManager();
        boolean canScrollRight = lm.findLastCompletelyVisibleItemPosition() < getAdapter().getItemCount() - 1;

        if (deltaX < 0 && !canScrollRight) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
    }

    public int getCurrentPage() {
        GridLayoutManager lm = (GridLayoutManager) getLayoutManager();
        int firstVisible = lm.findFirstVisibleItemPosition();
        return firstVisible / pageSize;
    }
}


