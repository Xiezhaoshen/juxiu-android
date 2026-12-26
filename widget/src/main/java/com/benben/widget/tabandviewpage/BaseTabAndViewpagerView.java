package com.benben.widget.tabandviewpage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.benben.widget.R;
import com.benben.widget.tabandviewpage.model.CustomTabAndViewpageBean;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/6/21
 * Time: 19:15
 * 项目名称：BaseFramework
 * 类名称：BaseView
 */
public abstract class BaseTabAndViewpagerView extends LinearLayout {
    public View mTopView;
    public View mBottomView;
    public RecyclerView mTop;
    public RecyclerView mBottom;
    public CustomViewPager mContent;
    private LinearLayout mRight;
//    private ShadowLayout mTopBg;
    public int type;
    private boolean isCancelScroll;
    private ViewpagerFragmentAdapter viewpagerFragmentAdapter;
    List<Fragment> list;
    List<CustomTabAndViewpageBean> mDatas;
    private  OnPageChangeListener onPageChangeListener;
    private int currentlySelectedPosition;
    private boolean isTopFullScreen;
    private boolean isBottomFullScreen;
    private int mGravity = 2;

    public int getCurrentlySelectedPosition() {
        return currentlySelectedPosition;
    }

    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.onPageChangeListener = onPageChangeListener;
    }

    public int getGravity() {
        return mGravity;
    }

    public BaseTabAndViewpagerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(attrs);
    }

    public BaseTabAndViewpagerView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(attrs);
    }

    public BaseTabAndViewpagerView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(attrs);
    }

    public void initView(AttributeSet attrs) {
        TypedArray ta = getContext().obtainStyledAttributes(attrs, R.styleable.BaseTabAndViewpagerView);
        type = ta.getInt(R.styleable.BaseTabAndViewpagerView_type, 0);
        isTopFullScreen = ta.getBoolean(R.styleable.BaseTabAndViewpagerView_isTopFulScreen, false);
        isBottomFullScreen = ta.getBoolean(R.styleable.BaseTabAndViewpagerView_isBottomFulScreen, false);
        isCancelScroll = ta.getBoolean(R.styleable.BaseTabAndViewpagerView_cancelScroll, true);
        mGravity = ta.getInt(R.styleable.BaseTabAndViewpagerView_gravity,2);
        ta.recycle();
        setGravity(Gravity.CENTER);
        View view = LayoutInflater.from(getContext()).inflate(R.layout.view_custom_tab_viewpager, this, true);
        mTopView = view.findViewById(R.id.v_top);
        mTop = view.findViewById(R.id.top);
        mBottomView = view.findViewById(R.id.v_bottom);
        mBottom = view.findViewById(R.id.bottom);
        mContent = view.findViewById(R.id.vp_content);
        mRight = view.findViewById(R.id.ll_right);
//        mTopBg = view.findViewById(R.id.sl_bg);
        list = new ArrayList<>();

        //设置是否可滑动
        mContent.setCanScroll(!isCancelScroll);

        mTopView.setVisibility(isTopFullScreen?GONE:VISIBLE);
        mBottomView.setVisibility(isBottomFullScreen?GONE:VISIBLE);

        initListener();
    }

    //设置viewpager滚动事件
    private void initListener() {
        mContent.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {

                if(currentlySelectedPosition==position){
                    return;
                }
                if(onPageChangeListener!=null){
                    onPageChangeListener.onPageSelector(position);
                }
                currentlySelectedPosition = position;
                    scrollSelector(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }

    public  void scrollSelector(int position){};

    //切换viewpager
    public void setPosition(int position){
        mContent.setCurrentItem(position,false);
    }

    protected void initViewpagerData(List<Fragment> list, FragmentManager fm){
        viewpagerFragmentAdapter = new ViewpagerFragmentAdapter(fm, list);
        mContent.setAdapter(viewpagerFragmentAdapter);
    };

    protected void setDatas(List<CustomTabAndViewpageBean> mDatas) {
        this.mDatas = mDatas;
    }

    public RecyclerView getTopview(){
        return mTop;
    };

    public RecyclerView getBottomView(){
        return mBottom;
    };

    public LinearLayout getRightView(){
        return mRight;
    };
    public void showTopBg(boolean b){
//        mTopBg.setVisibility(b?VISIBLE:GONE);
    }
}
