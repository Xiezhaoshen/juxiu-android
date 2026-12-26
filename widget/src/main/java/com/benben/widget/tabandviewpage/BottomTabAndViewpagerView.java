package com.benben.widget.tabandviewpage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.benben.basecommon.common.BigDecimalUtils;
import com.benben.widget.R;
import com.benben.widget.tabandviewpage.model.BottomConfig;
import com.benben.widget.tabandviewpage.model.CustomTabAndViewpageBean;
import com.blankj.utilcode.util.SizeUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/6/21
 * Time: 19:14
 * 项目名称：BaseFramework
 * 类名称：BasebottomView
 */
public abstract class BottomTabAndViewpagerView extends BaseTabAndViewpagerView {
    private float bottomHeight = SizeUtils.dp2px(50);
    private float bottomLiveWidth = 0;
    private float bottomLiveHeight = 0;
    private float bottomLiveMarginLeft;
    private float bottomLiveMarginRight;
    private float bottomLiveMarginBottom;
    private int bottomSelectorColor;
    private int bottomColor;
    private int bottomBackground;
    private int bottomFullScreenBackground;
    private float bottomImageHeight;
    private float bottomImageWidth;
    private float bottomImageMarginBottom;
    private float bottomTextSize;
    private boolean isBottomFUllScreen;
    private int bottomNumber;
    private boolean isShowNumber;
    private BottomConfig bottomConfig;

    private BottomAdapter mBottomAdapter;
    private BottomLiveListener bottomLiveListener;

    private int oldPosition = -1;
    private int mPagerCount = -1;
    private int mLivePosition = -1;
    private BottomTabOnClickListener bottomTabOnClickListener;

    private boolean isFUll = false;

    public void setBottomTabOnClickListener(BottomTabOnClickListener bottomTabOnClickListener) {
        this.bottomTabOnClickListener = bottomTabOnClickListener;
    }

    public void setLivePosition(int mLivePosition) {
        this.mLivePosition = mLivePosition;
    }

    public void setBottomLiveListener(BottomLiveListener bottomLiveListener) {
        this.bottomLiveListener = bottomLiveListener;
    }

    public BottomTabAndViewpagerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public BottomTabAndViewpagerView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public BottomTabAndViewpagerView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    public void initView(AttributeSet attrs) {
        super.initView(attrs);
        if (type == 0 || type == 1) {
            return;
        }
        TypedArray ta = getContext().obtainStyledAttributes(attrs, R.styleable.BaseTabAndViewpagerView);
        bottomHeight = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_height, bottomHeight);
        bottomLiveWidth = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_live_width, bottomLiveWidth);
        bottomLiveHeight = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_live_height, bottomLiveHeight);
        bottomLiveMarginLeft = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_live_marginLeft, bottomLiveMarginLeft);
        bottomLiveMarginRight = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_live_marginRight, bottomLiveMarginRight);
        bottomLiveMarginBottom = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_live_marginBottom, bottomLiveMarginBottom);
        bottomImageWidth = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_img_width, bottomImageWidth);
        bottomImageHeight = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_img_height, bottomImageHeight);
        bottomTextSize = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_textSize, 0);
        bottomImageMarginBottom = ta.getDimension(R.styleable.BaseTabAndViewpagerView_bottom_img_marginBottom, 0);
        bottomSelectorColor = ta.getColor(R.styleable.BaseTabAndViewpagerView_bottom_selector_textColor, bottomSelectorColor);
        bottomColor = ta.getColor(R.styleable.BaseTabAndViewpagerView_bottom_textColor, bottomColor);
        bottomFullScreenBackground = ta.getColor(R.styleable.BaseTabAndViewpagerView_bottom_background_full_screen, 0);
        bottomBackground = ta.getColor(R.styleable.BaseTabAndViewpagerView_bottom_background, 0);
        isBottomFUllScreen = ta.getBoolean(R.styleable.BaseTabAndViewpagerView_isBottomFulScreen, false);
        ta.recycle();

        mTop.setVisibility(GONE);
        mTopView.setVisibility(GONE);
        initBottomHeight();
    }

    /**
     * 设置底部高度
     */
    private void initBottomHeight() {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) mBottom.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParamsBottom = (ConstraintLayout.LayoutParams) mBottomView.getLayoutParams();
        //直播类型
        float height = 0;
        if (type == 2) {
            float livHeight = bottomLiveMarginBottom + bottomLiveHeight;
            height = livHeight > bottomHeight ? livHeight : bottomHeight;
        } else {
            height = bottomHeight;
        }
        //设置底部高度
        layoutParamsBottom.height = BigDecimalUtils.getBigDecimal(bottomHeight + "").intValue();
        layoutParams.height = BigDecimalUtils.getBigDecimal(height + "").intValue();
        layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT;
        mBottomView.setBackgroundColor(bottomBackground);


        //初始化底部参数设置
        bottomConfig = new BottomConfig();
        bottomConfig.setImageHeight(BigDecimalUtils.getBigDecimal(bottomImageHeight + "").intValue());
        bottomConfig.setImageWidth(BigDecimalUtils.getBigDecimal(bottomImageWidth + "").intValue());
        bottomConfig.setLiveHeight(BigDecimalUtils.getBigDecimal(bottomLiveHeight + "").intValue());
        bottomConfig.setLiveWidth(BigDecimalUtils.getBigDecimal(bottomLiveWidth + "").intValue());
        bottomConfig.setMarginBottom(SizeUtils.px2dp(bottomLiveMarginBottom));
        bottomConfig.setMarginLeft(SizeUtils.px2dp(bottomLiveMarginLeft));
        bottomConfig.setMarginRight(SizeUtils.px2dp(bottomLiveMarginRight));
        bottomConfig.setMarginLogoBottom(SizeUtils.px2dp(bottomImageMarginBottom));
        bottomConfig.setSelectorTextColor(bottomSelectorColor);
        bottomConfig.setTextColor(bottomColor);
        bottomConfig.setTextSize(bottomTextSize);

        initBottomAdapter();
    }

    /**
     * 初始化底部布局
     */
    private void initBottomAdapter() {
        mBottomAdapter = new BottomAdapter(bottomConfig);
        mBottom.setAdapter(mBottomAdapter);
        mBottom.getItemAnimator().setChangeDuration(0);
        ((SimpleItemAnimator) mBottom.getItemAnimator()).setSupportsChangeAnimations(false);
        mBottomAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (bottomTabOnClickListener != null &&
                        !bottomTabOnClickListener.onCLickListener(position)) {
                    return;
                }

                CustomTabAndViewpageBean bean = mBottomAdapter.getData().get(position);

                if (view.getId() == R.id.item) {
                    if (!bean.isLive()) {
                        if (type == 2) {
                            //直播类型要处理直播按键没有对应页面问题
                            setCurrentLiveItem(position);
                        } else {
                            mContent.setCurrentItem(position, false);
                        }
                    } else {
                        if (bottomLiveListener != null) {
                            bottomLiveListener.onCLickLive();
                        }
                    }
                }
            }
        });
    }

    @Override
    protected void setDatas(List<CustomTabAndViewpageBean> mDatas) {
        super.setDatas(mDatas);
        if (type == 0 || type == 1) {
            return;
        }
        if (mDatas == null || mDatas.size() == 0) {
            return;
        }

        mBottom.setLayoutManager(new GridLayoutManager(getContext(), this.mDatas.size()));
        if (mBottomAdapter != null) {
            mBottomAdapter.addNewData(mDatas);
        }
        setCurrentPosition(0);
    }

    public void refreshMessageNum(int position, int number) {
        if (position >= (mBottomAdapter.getData().size() - 1)) {
            return;
        }
        List<CustomTabAndViewpageBean> data = mBottomAdapter.getData();


        data.get(position).setNumber(number);
        mBottomAdapter.notifyItemChanged(position);
    }

    public void refreshBottomSelector(int position, boolean isSelector) {
        if (position >= (mBottomAdapter.getData().size() - 1)) {
            return;
        }
        List<CustomTabAndViewpageBean> data = mBottomAdapter.getData();
        if (oldPosition != -1 && oldPosition != position) {
            data.get(oldPosition).setSelector(false);
            mBottomAdapter.notifyItemChanged(oldPosition);
            oldPosition = position;
        }

        data.get(position).setSelector(isSelector);
        mBottomAdapter.notifyItemChanged(position);
    }

    @Override
    public void scrollSelector(int position) {
        super.scrollSelector(position);
        if (type == 0 || type == 1) {
            return;
        }
        if (type == 2) {
            //处理直播中位置
            if (mLivePosition != -1 && position >= mLivePosition) {
                position = position + 1;
            }
        }

        mDatas.get(position).setSelector(true);
        if (oldPosition != -1&&position!=oldPosition) {
            mDatas.get(oldPosition).setSelector(false);
        }
        mBottomView.setVisibility(mDatas.get(position).isFullScreen() ? GONE : VISIBLE);
        mBottomAdapter.notifyItemChanged(position);
        mBottomAdapter.notifyItemChanged(oldPosition);
        oldPosition = position;
    }

    private void setCurrentPosition(int position) {
        if (mDatas == null || mDatas.size() == 0) {
            return;
        }
        mDatas.get(position).setSelector(true);
        mBottomAdapter.notifyItemChanged(position);
        if (oldPosition != -1 && oldPosition != position) {
            mDatas.get(oldPosition).setSelector(false);
            mBottomAdapter.notifyItemChanged(oldPosition);
        }
        oldPosition = position;
    }

    /**
     * 设置是否全屏
     *
     * @param b
     */
    public void setBottomFullScreen(boolean b, int position) {
        mBottomView.setVisibility(b ? GONE : VISIBLE);
        mBottom.setBackgroundColor(b ? bottomFullScreenBackground : ContextCompat.getColor(getContext(),
                R.color.transparent));
        mDatas.get(position).setFullScreen(b);
    }

    /**
     * 直播设置页面滚动
     */
    public void setCurrentLiveItem(int position) {
        if (mLivePosition != -1 && position >= mLivePosition) {
            position = position - 1;

        }

       if(getCurrentlySelectedPosition()==position) {
           scrollSelector(position);
       }
           mContent.setCurrentItem(position, false);

    }
}
