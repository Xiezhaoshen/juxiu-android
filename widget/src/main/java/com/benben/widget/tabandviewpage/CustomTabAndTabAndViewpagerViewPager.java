package com.benben.widget.tabandviewpage;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.benben.widget.tabandviewpage.model.CustomTabAndViewpageBean;

import java.util.List;

public class CustomTabAndTabAndViewpagerViewPager extends BaseTopTabTabAndViewpagerView {



    public CustomTabAndTabAndViewpagerViewPager(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public CustomTabAndTabAndViewpagerViewPager(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);

    }

    public CustomTabAndTabAndViewpagerViewPager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    public void initView(AttributeSet attrs) {
        super.initView(attrs);
    }

    @Override
    public void scrollSelector(int position) {
            super.scrollSelector(position);
    }

    /**
     * 初始化数据
     * @param fm
     * @param list
     * @param mDatas
     */
    public void init(FragmentManager fm, List<Fragment> list,List<CustomTabAndViewpageBean> mDatas){
        if(mDatas!=null) {
            mContent.setOffscreenPageLimit(list.size());
        }
        initViewpagerData(list,fm);

        setDatas(mDatas);
    }

    public void setCurrentItem(int postion){
        if(type ==2){
            setCurrentLiveItem(postion);
        }else {
            mContent.setCurrentItem(postion, false);
        }
    }
}
