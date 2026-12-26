package com.benben.widget.tabandviewpage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.widget.R;
import com.benben.widget.tabandviewpage.model.CustomTabAndViewpageBean;
import com.benben.widget.tabandviewpage.model.TabConfig;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/6/21
 * Time: 17:31
 * 项目名称：BaseFramework
 * 类名称：BaseTopTabView
 * 顶部tab处理
 * 底部tab处理
 */
public abstract class BaseTopTabTabAndViewpagerView extends BottomTabAndViewpagerView {

    private int mTabSelectorColor;
    private int mTabColor;
    private int mTabLineColor;
    private int mTabBackGround;
    private float width = -1;
    private float height = 0;
    private List<CustomTabAndViewpageBean> mCustomTabAndViewpageBeans;
    private int mTabBackground;
    private TopAdapter topAdapter;
    private int oldPosition = -1;
    private int mPagerCount = -1;
    private TabConfig mTabConfig;
    private float mTabSize;
    private float mTabLineHeight;
    private float mTabLineWidth;
    private int topMarginLeft;
    private int topMarginRight;
    private int topMarginTop;
    private int topMarginBottom;
    private int toPaddingLeft;
    private int toPaddingRight;
    private int toPaddingTop;
    private int toPaddingBottom;
    private int tabLineBottom;
    private boolean isShowBar;
    private int mStatusBarHeight;

    public BaseTopTabTabAndViewpagerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public BaseTopTabTabAndViewpagerView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public BaseTopTabTabAndViewpagerView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    public void initView(AttributeSet attrs) {
        super.initView(attrs);
        TypedArray ta = getContext().obtainStyledAttributes(attrs, R.styleable.BaseTabAndViewpagerView);
        mTabSelectorColor = ta.getColor(R.styleable.BaseTabAndViewpagerView_tab_selector_textColor, mTabSelectorColor);
        mTabColor = ta.getColor(R.styleable.BaseTabAndViewpagerView_tab_texColor, mTabColor);
        mTabLineColor = ta.getColor(R.styleable.BaseTabAndViewpagerView_tab_line_color, mTabLineColor);
        mTabBackground = ta.getColor(R.styleable.BaseTabAndViewpagerView_tab_background, mTabBackGround);
        width = ta.getDimension(R.styleable.BaseTabAndViewpagerView_tab_width, -1);
        height = ta.getDimension(R.styleable.BaseTabAndViewpagerView_tab_height, 0);
        mTabSize = ta.getDimension(R.styleable.BaseTabAndViewpagerView_tab_texSize, 0);
        mTabLineHeight = ta.getDimension(R.styleable.BaseTabAndViewpagerView_tab_line_height, -1);
        mTabLineWidth = ta.getDimension(R.styleable.BaseTabAndViewpagerView_tab_line_width, -1);
        mPagerCount = ta.getInt(R.styleable.BaseTabAndViewpagerView_tab_pager_count, -1);
        topMarginBottom = ta.getInt(R.styleable.BaseTabAndViewpagerView_top_margin_bottom, 0);
        topMarginTop = ta.getInt(R.styleable.BaseTabAndViewpagerView_top_margin_top, 0);
        topMarginLeft = ta.getInt(R.styleable.BaseTabAndViewpagerView_top_margin_left, 0);
        topMarginRight = ta.getInt(R.styleable.BaseTabAndViewpagerView_top_margin_right, 0);
        toPaddingBottom = ta.getInt(R.styleable.BaseTabAndViewpagerView_top_padding_bottom, -1);
        toPaddingLeft = ta.getInt(R.styleable.BaseTabAndViewpagerView_top_padding_left, -1);
        toPaddingRight = ta.getInt(R.styleable.BaseTabAndViewpagerView_top_padding_right, -1);
        toPaddingTop = ta.getInt(R.styleable.BaseTabAndViewpagerView_top_padding_top, -1);
        tabLineBottom = ta.getInt(R.styleable.BaseTabAndViewpagerView_tab_line_bottom, -1);
        isShowBar = ta.getBoolean(R.styleable.BaseTabAndViewpagerView_isShowBar, false);
        ta.recycle();

        if (type == 0 || type == 1) {
            mBottom.setVisibility(GONE);
            mBottomView.setVisibility(GONE);
            mTabConfig = new TabConfig();
            mTabConfig.setLineColor(mTabLineColor);
            mTabConfig.setLineHeight(BigDecimalUtils.getBigDecimal(mTabLineHeight+"").intValue());
            mTabConfig.setLineWidth(BigDecimalUtils.getBigDecimal(mTabLineWidth+"").intValue());
            mTabConfig.setTabColor(mTabColor);
            mTabConfig.setTabSelectorColor(mTabSelectorColor);
            mTabConfig.setTabTextSize(mTabSize);
            mTabConfig.setPdBottom(toPaddingBottom);
            mTabConfig.setPdLeft(toPaddingLeft);
            mTabConfig.setPdRight(toPaddingRight);
            mTabConfig.setPdTop(toPaddingTop);
            mTabConfig.setLineBottom(tabLineBottom);
            if(type==1){
                if(width==-1) {
                    if(mPagerCount>0) {
                        int w = BigDecimalUtils.getBigDecimal(BigDecimalUtils.divide(ScreenUtils.getAppScreenWidth() + "", mPagerCount + "")).intValue();
                        mTabConfig.setTabWidth(w);
                    }
                }else {
                    mTabConfig.setTabWidth(BigDecimalUtils.getBigDecimal(width+"").intValue());
                }
            }
            topMarginTop = topMarginTop+(isShowBar?getStatusBarHeight():0);
            initTopWidthAndHeight();
        }

    }
    public int getStatusBarHeight() {
        if (mStatusBarHeight == 0) {
            mStatusBarHeight = BarUtils.getStatusBarHeight();
        }
        return mStatusBarHeight;
    }
    public static void setMargins (View v, int l, int t, int r, int b) {
        if (v.getLayoutParams() instanceof MarginLayoutParams) {
            MarginLayoutParams p = (MarginLayoutParams) v.getLayoutParams();
            p.setMargins(l, t, r, b);
            v.requestLayout();
        }
    }
    private void initTopWidthAndHeight() {
        setMargins(mTop,topMarginLeft,topMarginTop,topMarginRight,topMarginBottom);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) mTop.getLayoutParams();
        layoutParams.height = BigDecimalUtils.getBigDecimal(height+"").intValue();
        if(type ==1){
            layoutParams.matchConstraintDefaultWidth = ConstraintLayout.LayoutParams.MATCH_CONSTRAINT_WRAP;
            layoutParams.horizontalBias = getGravity() == 2?0.5f:(getGravity()==0?0f:1f);
        }
        if(type == 0){
            layoutParams.matchConstraintDefaultWidth = ConstraintLayout.LayoutParams.MATCH_CONSTRAINT;
        }
        mTop.setLayoutParams(layoutParams);
        topAdapter = new TopAdapter(mTabConfig);
        mTop.setAdapter(topAdapter);


        topAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter adapter, @NonNull View view, int position) {
                if (view.getId() == R.id.cl) {
                    mContent.setCurrentItem(position, false);
                }
            }
        });

    }

    @Override
    public void setDatas(List<CustomTabAndViewpageBean> mDatas) {
        super.setDatas(mDatas);
        if(type == 0 || type == 1){
            if (mDatas == null || mDatas.size() == 0) {
                return;
            }
            if (type == 0) {
                mTop.setLayoutManager(new GridLayoutManager(getContext(), this.mDatas.size()));
            }
            if (type == 1) {
                mTop.setLayoutManager(new LinearLayoutManager(getContext(),RecyclerView.HORIZONTAL,false));
            }
            if(topAdapter!=null){
                topAdapter.addNewData(mDatas);
            }
            setCurrentPosition(0);
        }

    }

    @Override
    public void scrollSelector(int position) {
        super.scrollSelector(position);
        if(mDatas==null){
            return;
        }
        if (type == 0 || type == 1) {
            mDatas.get(position).setSelector(true);
            if(oldPosition!=-1) {
                mDatas.get(oldPosition).setSelector(false);
            }
            mTopView.setVisibility(mDatas.get(position).isFullScreen()?GONE:VISIBLE);
            topAdapter.notifyItemChanged(position);
            topAdapter.notifyItemChanged(oldPosition);
            oldPosition = position;
        }
    }

    private void setCurrentPosition(int position){
        if(mDatas==null|| mDatas.size()==0){
            return;
        }
        mDatas.get(position).setSelector(true);
        topAdapter.notifyItemChanged(position);
        if(oldPosition!=-1&&oldPosition!=position) {
            mDatas.get(oldPosition).setSelector(false);
            topAdapter.notifyItemChanged(oldPosition);
        }

        oldPosition = position;
    }
}
