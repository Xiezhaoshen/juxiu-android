package com.benben.widget.customrecyclerview;


import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import com.benben.utils.LoadDataLayout;
import com.benben.widget.R;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/7/1
 * Time: 10:27
 * 项目名称：BaseFramework
 * 类名称：空布局
 */
public abstract class BaseEmptyView extends BaseCustomRecyclerView {
    private LoadDataLayoutUtils loadDataLayoutUtils;
    private int emptyID;
    private String emptyContent;

    public BaseEmptyView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public BaseEmptyView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public BaseEmptyView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    protected void showContent() {
        loadDataLayoutUtils.showContent();
    }

    @Override
    protected void showEmpty() {
        if(!TextUtils.isEmpty(emptyContent)|| emptyID!=0){
            loadDataLayoutUtils.showEmpty(emptyContent,emptyID);
        }else {
            loadDataLayoutUtils.showEmpty(getContext().getString(R.string.no_data));
        }
    }
    @Override
    protected void showEmpty(int res) {
        loadDataLayoutUtils.showEmpty(getContext().getString(R.string.no_data),res);
    }

    @Override
    protected void initEmptyView() {
        loadDataLayoutUtils = new LoadDataLayoutUtils(getEmptyView(), new LoadDataLayout.OnReloadListener() {
            @Override
            public void onReload(View v, int status) {
                if(isEmptyClick){
                    isRefresh = true;
                    page = 1;
                    if (refreshListener != null) {
                        refreshListener.refresh(page);
                    }
                }
            }
        });
    }
    public void setEmPtyView(int resID,String content){
            this.emptyID = resID;
            this.emptyContent = content;
    }

}
