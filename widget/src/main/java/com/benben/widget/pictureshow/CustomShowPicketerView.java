package com.benben.widget.pictureshow;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.widget.R;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/12/5
 * Time: 16:44
 * 项目名称：基础框架
 * 类名称：图片显示
 */
public class CustomShowPicketerView extends LinearLayout {

    private Context mContext;
    private AppCompatActivity mActivity;
    private float itemHorizontalSpacing;
    private float itemVerticalSpacing;
    private float itemCorner;
    private int itemCount;
    private int type;
    private boolean isWxCircle;
    ShowAdapter showAdapter;
    RecyclerView recyclerView;
    public CustomShowPicketerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(context,attrs);
    }


    public CustomShowPicketerView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(context,attrs);
    }

    public CustomShowPicketerView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(context,attrs);
    }

    private void initView(Context context,AttributeSet attrs) {
        mContext = context;
        if (mContext instanceof AppCompatActivity) {
            mActivity = (AppCompatActivity) mContext;
        }
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.CustomShowPicketerView);
        itemHorizontalSpacing = typedArray.getDimension(R.styleable.CustomShowPicketerView_show_item_horizontalSpacing, 0);
        itemVerticalSpacing = typedArray.getDimension(R.styleable.CustomShowPicketerView_show_item_verticalSpacing, 0);
        itemCorner = typedArray.getDimension(R.styleable.CustomShowPicketerView_show_item_corner, 0);
        itemCount = typedArray.getInt(R.styleable.CustomShowPicketerView_show_item_count, 3);
        type = typedArray.getInt(R.styleable.CustomShowPicketerView_show_type, 1);
        isWxCircle = typedArray.getBoolean(R.styleable.CustomShowPicketerView_show_wx_circle, true);

        loadView();
    }

    private void loadView() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_custom_show_image, this, true);
        recyclerView = findViewById(R.id.custom_show);
        showAdapter = new ShowAdapter();
        recyclerView.setAdapter(showAdapter);
        if(type==2){
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }else {
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(),isWxCircle?3:itemCount));
        }
        showAdapter.setOnItemClickListener((baseQuickAdapter, view, i) -> {
            BigImageUtils.showBigImage((Activity) getContext(),i,showAdapter.getData());
        });
    }

    public void setData(List<String> list){
        if(list == null|| list.size()==0){
            return;
        }
        if(isWxCircle&&type==1){
            showWxCircle( list.size());
        }
        showAdapter.addNewData(list);

    }

    private void showWxCircle(int size) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) recyclerView.getLayoutParams();
        float percent = 1;
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(),isWxCircle?3:itemCount));
        switch (size){
            case 1:
                recyclerView.setLayoutManager(new LinearLayoutManager(mContext));
                percent = 0.68f;
                break;
            case 2:
            case 4:
                recyclerView.setLayoutManager(new GridLayoutManager(mContext,2));
                percent = 0.68f;
                break;
        }
        layoutParams.matchConstraintPercentWidth = percent;

    }

}
