package com.benben.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.benben.basecommon.widget.StatusBarView;
import com.blankj.utilcode.util.SizeUtils;


/**
 * Created by $(yzhg) on 2018/4/4 0004.
 * 用一句话描述()
 */

public class ToolBarView extends LinearLayout {

    /*上下文*/
    private Context context;
    /*标题大小*/
    private int titleSize;
    /*标题颜色*/
    private int titleColor;
    /*左侧标题颜色*/
    private int leftTextColor;
    /*右侧标题颜色*/
    private int rightTextColor;
    /*设置左边字体大小*/
    private int leftSize;
    /*设置右边字体大小*/
    private int rightSize;
    /*设置标题*/
    private String titleText;
    /*设置左侧标题*/
    private String leftText;
    /*设置右侧的标题*/
    private String rightText;
    /*设置背景图片*/
    private int bgImage;
    /*背景颜色*/
    private int bgColor;
    /*是否显示左侧箭头,默认为true*/
    private boolean isShowLeft;
    /*是否显示左侧的文本,默认false不显示*/
    private boolean isShowLeftText = false;
    /*是否显示右侧的文本 默认false不显示*/
    private boolean isShowRightText = false;
    /*是否显示右侧的放大镜*/
    private boolean isShowMagnifyingGlass;
    /*是否显示中间的文本*/
    private boolean isShowTitle;
    /*设置返回按钮图片*/
    private int backImage;
    /*设置放大镜图片*/
    private int rightImage;
    private ImageButton tvbacktoolbar;
    private TextView imbacktoolbar;
    private TextView tvtitletoolbar;
    private TextView tvcleartoolbar;
    private ImageView ivRightIcon;
    private LinearLayout rltoolbartitle;
    private LinearLayout llRightIconText;
    private ImageButton butRightIconAll;
    private TextView tvRightTextAll;
    private StatusBarView barView;
    private final int DEFAULT_SIZE = SizeUtils.dp2px(18);
    private boolean isShowRightAllSelect;
    private boolean isShowSearchIconText;
    //右侧标题加粗
    private boolean isBoldRightTitle;
    private boolean isShowBar;
    private boolean isShowBottomView;
    private int barBgColor;

    public ToolBarView(Context context) {
        super(context);
        this.context = context;
    }

    public ToolBarView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.context = context;
        setOrientation(LinearLayout.VERTICAL);
        initAttributes(context, attrs);
        initView(context);
    }

    public ToolBarView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.context = context;
        setOrientation(LinearLayout.VERTICAL);
        initAttributes(context, attrs);
        initView(context);
    }

    private void initAttributes(Context context, AttributeSet attrs) {
        TypedArray toolbarArray = context.obtainStyledAttributes(attrs, R.styleable.ToolBarView);
        titleSize = toolbarArray.getDimensionPixelSize(R.styleable.ToolBarView_setTitleSize, DEFAULT_SIZE);
        rightTextColor = toolbarArray.getColor(R.styleable.ToolBarView_setRightTextColor, ContextCompat.getColor(context, R.color.future_text_primary));
        leftTextColor = toolbarArray.getColor(R.styleable.ToolBarView_setLeftTextColor, ContextCompat.getColor(context, R.color.future_text_primary));
        titleColor = toolbarArray.getColor(R.styleable.ToolBarView_setTitleColor, ContextCompat.getColor(context, R.color.color_DBDBDB));
        leftSize = toolbarArray.getDimensionPixelSize(R.styleable.ToolBarView_setLeftSize, DEFAULT_SIZE);
        rightSize = toolbarArray.getDimensionPixelSize(R.styleable.ToolBarView_setRightSize, DEFAULT_SIZE);
        titleText = toolbarArray.getString(R.styleable.ToolBarView_setTitleText);
        leftText = toolbarArray.getString(R.styleable.ToolBarView_setLeftText);
        rightText = toolbarArray.getString(R.styleable.ToolBarView_setRightText);
        bgImage = toolbarArray.getResourceId(R.styleable.ToolBarView_setBgImage, ContextCompat.getColor(context, R.color.color_FFFFFF));
        bgColor = toolbarArray.getColor(R.styleable.ToolBarView_setBgColor, ContextCompat.getColor(context, R.color.future_surface));

        isShowLeft = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowLeft, true);
        isShowLeftText = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowLeftText, false);
        isShowRightText = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowRightText, false);
        isShowMagnifyingGlass = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowMagnifyingGlass, false);
        isShowMagnifyingGlass = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowRightIcon, false);
        isShowTitle = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowTitle, true);
        backImage = toolbarArray.getResourceId(R.styleable.ToolBarView_setLeftBackImage, R.mipmap.ic_back_white);
        rightImage = toolbarArray.getResourceId(R.styleable.ToolBarView_setRightImage, -1);
        isShowRightAllSelect = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowRightAllSelect, false);
        isShowSearchIconText = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowSearchIconText, false);
        isBoldRightTitle = toolbarArray.getBoolean(R.styleable.ToolBarView_setRightTitleBold, false);
        isShowBar = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowTitleBar, true);
        isShowBottomView = toolbarArray.getBoolean(R.styleable.ToolBarView_isShowBottomView, true);
        barBgColor = toolbarArray.getColor(R.styleable.ToolBarView_setBarColor, ContextCompat.getColor(context, R.color.future_surface));


        toolbarArray.recycle();
    }

    public ImageButton getBackView() {
        return tvbacktoolbar;
    }

    /**
     * private LinearLayout llRightIconText;
     * private ImageButton butRightIconAll;
     * private TextView tvRightTextAll;
     *
     * @param context
     */
    private void initView(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.custom_toolbar_layout, null);
        this.rltoolbartitle = inflate.findViewById(R.id.rl_toolbar_title);
        this.ivRightIcon = inflate.findViewById(R.id.iv_right_icon);
        this.llRightIconText = inflate.findViewById(R.id.ll_right_icon_text);
        this.butRightIconAll = inflate.findViewById(R.id.but_right_icon_all);
        this.tvRightTextAll = inflate.findViewById(R.id.tv_right_text_all);
        this.tvcleartoolbar = inflate.findViewById(R.id.tv_clear_toolbar);
        this.tvtitletoolbar = inflate.findViewById(R.id.tv_title_toolbar);
        this.imbacktoolbar = inflate.findViewById(R.id.im_back_toolbar);
        this.tvbacktoolbar = inflate.findViewById(R.id.tv_back_toolbar);
        this.barView = inflate.findViewById(R.id.bar);
        View view = inflate.findViewById(R.id.view);
        //this.dctSearchIcon = inflate.findViewById(R.id.dct_search_icon);

        barView.setVisibility(isShowBar ? VISIBLE : GONE);
        view.setVisibility(GONE);
        barView.setBackgroundColor(barBgColor);

        rltoolbartitle.setBackgroundColor(bgColor);
        //    rltoolbartitle.setBackgroundResource(bgImage);

        //点击返回
        tvbacktoolbar.setVisibility(getVisible(isShowLeft));  //设置是否显示左侧的箭头
        tvbacktoolbar.setImageResource(backImage);  //设置返回箭头

        imbacktoolbar.setOnClickListener(v -> ((Activity) context).finish());  //点击返回
        imbacktoolbar.setVisibility(getVisible(isShowLeftText));  //设置是否显示左侧的文本,默认不显示
        imbacktoolbar.setText(leftText);  //设置左侧的文字
        imbacktoolbar.setTextSize(px2dip(leftSize));  //设置左侧文字的大小
        imbacktoolbar.setTextColor(leftTextColor);

        tvtitletoolbar.setVisibility(getVisible(isShowTitle)); //是否显示标题
        tvtitletoolbar.setText(titleText);  //设置标题的文本
        tvtitletoolbar.setTextColor(titleColor);  //设置标题的文本
        tvtitletoolbar.setTextSize(px2dip(titleSize));  //设置标题的大小


        tvcleartoolbar.setVisibility(getVisible(isShowRightText));
        tvcleartoolbar.setText(rightText);

        tvcleartoolbar.setTextSize(px2dip(rightSize));
        tvcleartoolbar.setTextColor(rightTextColor);
        tvcleartoolbar.setOnClickListener(v -> {
            if (rightClick != null) {
                rightClick.rightClick();
            }
        });
        tvbacktoolbar.setOnClickListener(v -> {
            if (backClick != null) {
                backClick.backClick();
            } else {
                ((Activity) context).finish();
            }
        });
        if (isBoldRightTitle) {
            tvcleartoolbar.setTypeface(null, Typeface.BOLD);
            tvRightTextAll.setTypeface(null, Typeface.BOLD);
        } else {
            tvcleartoolbar.setTypeface(null, Typeface.NORMAL);
            tvRightTextAll.setTypeface(null, Typeface.NORMAL);
        }

        tvtitletoolbar.setTypeface(null, Typeface.BOLD);
        ivRightIcon.setVisibility(getVisible(isShowMagnifyingGlass));
        if (rightImage != -1) ivRightIcon.setImageResource(rightImage);  //设置放大镜图片
        ivRightIcon.setOnClickListener(v -> {
            if (rightClick != null) {
                rightClick.rightClick();
            }
        });

        llRightIconText.setVisibility(getVisible(isShowSearchIconText));
        if (rightImage != -1) butRightIconAll.setImageResource(rightImage);  //设置放大镜图片
        tvRightTextAll.setText(rightText);
        tvRightTextAll.setTextSize(px2dip(rightSize));
        tvRightTextAll.setTextColor(rightTextColor);
        llRightIconText.setOnClickListener(v -> {
            if (rightClick != null) {
                rightClick.rightClick();
            }
        });

       /* dctSearchIcon.setVisibility(getVisible(isShowSearchIconText));  //设置是否显示左侧的箭头
        dctSearchIcon.setOnClickListener(view -> {
            if (searchClickListener != null) {
                searchClickListener.mgClick();
            }
        });*/

        addView(inflate);
    }

    /**
     * 设置隐藏 右侧搜索按钮（有放大镜的View）
     */
    public void setShowSearchIcon(Boolean isShowSearchIconText) {
        this.isShowSearchIconText = isShowSearchIconText;
        // dctSearchIcon.setVisibility(getVisible(isShowSearchIconText));  //设置是否显示左侧的箭头
        llRightIconText.setVisibility(getVisible(isShowSearchIconText));
    }


    /**
     * 设置是否显示右侧文字
     */
    public void isShowRightText(boolean showRightText) {
        tvcleartoolbar.setVisibility(getVisible(showRightText));
    }

    /**
     * 设置Toolbar是否隐藏,此属性不在XML中设置
     *
     * @param visible
     */
    public void setToolbarHide(boolean visible) {
        rltoolbartitle.setVisibility(getVisible(visible));
    }


    //隐藏右侧图片
    public void setRightIconHide(boolean visible) {
        ivRightIcon.setVisibility(getVisible(visible));
    }

    /**
     * 设置TextVIew LeftImage 的图片资源
     *
     * @param imageID
     */
    public void setRightAllSelect(int imageID) {
        @SuppressLint("UseCompatLoadingForDrawables") Drawable drawableLeft = getResources().getDrawable(imageID);
    }

    /**
     * 设置标题的字体,在java文件中动态设置
     *
     * @param resourceId
     */
    public void setTitleText(int resourceId) {
        tvtitletoolbar.setText(getStirng(resourceId));
    }

    public void setTitleText(String resourceId) {
        tvtitletoolbar.setText(resourceId);
    }

    public void setBarBackgroundColor(int color) {
        barBgColor = color;
        barView.setBackgroundColor(color);
        rltoolbartitle.setBackgroundColor(color);
    }

    public void setRightTitle(String resourceId) {
        tvcleartoolbar.setText(resourceId);
    }

    public void setRightTitle(int resourceId) {
        tvcleartoolbar.setText(getStirng(resourceId));
    }
    public void setRightImage(int resourceId) {
        ivRightIcon.setImageResource(resourceId);
    }
    public void setRightShow(boolean isShow) {
        tvcleartoolbar.setVisibility(getVisible(isShow));
    }

    public void setRightImageShow(boolean isShow) {
        ivRightIcon.setVisibility(getVisible(isShow));
    }

    public void setVisibleRight(boolean isShow) {
        tvcleartoolbar.setVisibility(getVisible(isShow));
    }

    public void setVisibleTitle(boolean isShow) {
        tvtitletoolbar.setVisibility(isShow ? View.VISIBLE : View.INVISIBLE);
    }

    private int getVisible(boolean isShow) {
        return isShow ? View.VISIBLE : View.GONE;
    }

    public int dip2px(float dip) {
        float density = context.getResources().getDisplayMetrics().density;
        return (int) (dip * density + 0.5f);
    }

    public float px2dip(float px) {
        float density = context.getResources().getDisplayMetrics().density;
        return px / density;
    }

    private OnToolBarClick rightClick;
    private onBackClick backClick;

    public void setOnRightClick(OnToolBarClick rightClick) {
        this.rightClick = rightClick;
    }

    public void setOnBackClick(onBackClick backClick) {
        this.backClick = backClick;
    }

    public interface OnToolBarClick {
        void rightClick();
    }

    public interface onBackClick {
        void backClick();
    }

   /* private SearchClickListener searchClickListener;

    public void setSearchClickListener(SearchClickListener searchClickListener) {
        this.searchClickListener = searchClickListener;
    }*/

    /*public interface SearchClickListener {
        void mgClick();
    }*/

    public ImageView getRightImage() {
        return this.ivRightIcon;
    }

    /**
     * 获取右侧的图片
     */

    /**
     * 获取字符串
     */
    public String getStirng(int id) {
        return context.getResources().getString(id);
    }

}
