package com.benben.widget.customtabview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.widget.R;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/3/5
 * Time: 16:49
 * 项目名称：RotateLive
 * 类名称：横向tabview
 */
public class CustomTabView extends LinearLayout {

    private int mTabSelectorColor;
    private int mTabColor;
    private int mTabLineColor;
    private Drawable mTabLineDrawable;
    private int mTabBackGround;
    private float width = 0;
    private float height = 0;
    private int mTabBackground;
    private TabAdapter topAdapter;
    private int oldPosition = 0;
    private int mPagerCount = -1;
    private TabConfig mTabConfig;
    private float mTabSize;
    private float mTabSelectorSize;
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
    private int gravity;
    private int mStatusBarHeight;
    private RecyclerView recyclerView;
    private int type;
    private ViewPager mContent;
    private  int currentPosition;
    private ITabSelectorListener listener;

    public void setListener(ITabSelectorListener listener) {
        this.listener = listener;
    }

    public CustomTabView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        initView(attrs);
    }

    public void setContent(ViewPager mContent) {
        if(mContent==null){
            return;
        }
        this.mContent = mContent;
        this.mContent.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
              tabSelector(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }

    public void setCurrentPosition(int pos){
        if(mContent!=null){
            mContent.setCurrentItem(pos);
        }
    }
    private void tabSelector(int position) {

        if(recyclerView!=null&&topAdapter!=null&&topAdapter.getData().size()>position) {
            topAdapter.getData().get(position).setSelector(true);
            topAdapter.notifyItemChanged(position);
            topAdapter.getData().get(currentPosition).setSelector(false);
            topAdapter.notifyItemChanged(currentPosition);
            currentPosition = position;

        }
    }

    public CustomTabView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(attrs);
    }

    public CustomTabView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initView(attrs);
    }


    public void initView(AttributeSet attrs) {
        TypedArray ta = getContext().obtainStyledAttributes(attrs, R.styleable.CustomTabView);
        mTabSelectorColor = ta.getColor(R.styleable.CustomTabView_ct_tab_selector_textColor, mTabSelectorColor);
        mTabColor = ta.getColor(R.styleable.CustomTabView_ct_tab_texColor, mTabColor);
        mTabLineColor = ta.getColor(R.styleable.CustomTabView_ct_tab_line_color, mTabLineColor);
        mTabBackground = ta.getColor(R.styleable.CustomTabView_ct_tab_background, mTabBackGround);
        mTabLineDrawable = ta.getDrawable(R.styleable.CustomTabView_ct_tab_line_drawable);
        width = ta.getDimension(R.styleable.CustomTabView_ct_tab_width, -1);
        height = ta.getDimension(R.styleable.CustomTabView_ct_tab_height, 0);
        mTabSize = ta.getDimension(R.styleable.CustomTabView_ct_tab_texSize, 0);
        mTabSelectorSize = ta.getDimension(R.styleable.CustomTabView_ct_tab_selector_texSize, 0);
        mTabLineHeight = ta.getDimension(R.styleable.CustomTabView_ct_tab_line_height, -1);
        mTabLineWidth = ta.getDimension(R.styleable.CustomTabView_ct_tab_line_width, -1);
        mPagerCount = ta.getInt(R.styleable.CustomTabView_ct_tab_pager_count, -1);
        topMarginBottom = ta.getInt(R.styleable.CustomTabView_ct_top_margin_bottom, 0);
        topMarginTop = ta.getInt(R.styleable.CustomTabView_ct_top_margin_top, 0);
        topMarginLeft = ta.getInt(R.styleable.CustomTabView_ct_top_margin_left, 0);
        topMarginRight = ta.getInt(R.styleable.CustomTabView_ct_top_margin_right, 0);
        toPaddingBottom = ta.getInt(R.styleable.CustomTabView_ct_top_padding_bottom, -1);
        toPaddingLeft = ta.getInt(R.styleable.CustomTabView_ct_top_padding_left, -1);
        toPaddingRight = ta.getInt(R.styleable.CustomTabView_ct_top_padding_right, -1);
        toPaddingTop = ta.getInt(R.styleable.CustomTabView_ct_top_padding_top, -1);
        toPaddingTop = ta.getInt(R.styleable.CustomTabView_ct_top_padding_top, -1);
        gravity = ta.getInt(R.styleable.CustomTabView_ct_gravity, -1);
        type = ta.getInt(R.styleable.CustomTabView_ct_type, -1);
        ta.recycle();
        View view = LayoutInflater.from(getContext()).inflate(R.layout.view_custom_tab, this, true);
        recyclerView = view.findViewById(R.id.tab_rcv);
        mTabConfig = new TabConfig();
        mTabConfig.setLineColor(mTabLineColor);
        mTabConfig.setLineHeight(BigDecimalUtils.getBigDecimal(mTabLineHeight + "").intValue());
        mTabConfig.setLineWidth(BigDecimalUtils.getBigDecimal(mTabLineWidth + "").intValue());
        mTabConfig.setTabColor(mTabColor);
        mTabConfig.setTabSelectorColor(mTabSelectorColor);
        mTabConfig.setTabTextSize(mTabSize);
        mTabConfig.setPdBottom(toPaddingBottom);
        mTabConfig.setPdLeft(toPaddingLeft);
        mTabConfig.setPdRight(toPaddingRight);
        mTabConfig.setPdTop(toPaddingTop);
        mTabConfig.setLineDrawable(mTabLineDrawable);
        if (type == 1  && mPagerCount > 0) {
            if(width==-1) {
                int w = BigDecimalUtils.getBigDecimal(BigDecimalUtils.divide(ScreenUtils.getAppScreenWidth() + "", mPagerCount + "")).intValue();
                mTabConfig.setTabWidth(w);
            }else {
                mTabConfig.setTabWidth(BigDecimalUtils.getBigDecimal(width+"").intValue());
            }
        } else {
            mTabConfig.setTabWidth(BigDecimalUtils.getBigDecimal(width + "").intValue());
        }
        initTopWidthAndHeight();

    }

    public int getStatusBarHeight() {
        if (mStatusBarHeight == 0) {
            mStatusBarHeight = BarUtils.getStatusBarHeight();
        }
        return mStatusBarHeight;
    }

    public static void setMargins(View v, int l, int t, int r, int b) {
        if (v.getLayoutParams() instanceof MarginLayoutParams) {
            MarginLayoutParams p = (MarginLayoutParams) v.getLayoutParams();
            p.setMargins(l, t, r, b);
            v.requestLayout();
        }
    }

    private void initTopWidthAndHeight() {
        setMargins(recyclerView, topMarginLeft, topMarginTop, topMarginRight, topMarginBottom);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) recyclerView.getLayoutParams();
        layoutParams.height = BigDecimalUtils.getBigDecimal(height + "").intValue();
        if (type == 1&&width!=0) {
            layoutParams.matchConstraintDefaultWidth = ConstraintLayout.LayoutParams.MATCH_CONSTRAINT_WRAP;
            layoutParams.horizontalBias = gravity == 2 ? 0.5f : (gravity == 0 ? 0f : 1f);
        }
        if (type == 0) {
            layoutParams.matchConstraintDefaultWidth = ConstraintLayout.LayoutParams.MATCH_CONSTRAINT;
        }
        recyclerView.setLayoutParams(layoutParams);
        topAdapter = new TabAdapter(mTabConfig);
        recyclerView.setAdapter(topAdapter);


        topAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter adapter, @NonNull View view, int position) {
                if (view.getId() == R.id.cl) {
                    if(currentPosition==position){
                        return;
                    }
                    if (mContent != null) mContent.setCurrentItem(position, false);
                    else {
                        tabSelector(position);
                        if(listener!=null){
                            listener.selector(position);
                        }
                    }
                }
            }
        });

    }

    public void setDatas(List<TabBean> mDatas) {
        if (type == 0 || type == 1) {
            if (mDatas == null || mDatas.size() == 0) {
                return;
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(RecyclerView.HORIZONTAL);
            recyclerView.setLayoutManager(linearLayoutManager);
            if (topAdapter != null) {
                topAdapter.addNewData(mDatas);
            }
            if(type == 0){
                mTabConfig.setTabWidth(BigDecimalUtils.divides(getWidth()+"",mDatas.size()+"").intValue());
            }
            for(int i=0;i<mDatas.size();i++){
                if(mDatas.get(i).isSelector()){
                    currentPosition = i;
                }
            }

        }

    }


}
