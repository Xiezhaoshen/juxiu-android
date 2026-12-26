package com.benben.basecommon.adapter;


import android.view.View;

import androidx.databinding.ViewDataBinding;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;

import java.util.List;

public abstract class DBCommonQuickAdapter<T, DH extends ViewDataBinding> extends BaseQuickAdapter<T, BaseDataBindingHolder<DH>> {
    public int curPos = -1;
    private static long lastClickTime;

    public DBCommonQuickAdapter(int layoutResId) {
        super(layoutResId);
    }
    public DBCommonQuickAdapter(int layoutResId, List list) {
        super(layoutResId,list);
    }
    public synchronized static boolean isFastClick() {
        long time = System.currentTimeMillis();
        if (time - lastClickTime < 1000) {
            return true;
        }
        lastClickTime = time;
        return false;
    }


    public void addNewData(List<T> data) {
        getData().clear();
        addData(data);
    }

    public void refreshData(List<T> data) {
        if (data == null) {
            return;
        }
        addData(data);
    }

    public void setCurPos(int curPos) {
        this.curPos = curPos;
        notifyDataSetChanged();
    }

    @Override
    public void setOnItemClick(View v, int position) {
        if (position == curPos && isFastClick()) {
            return;
        }
        super.setOnItemClick(v, position);
    }




}
