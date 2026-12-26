package com.benben.bean;

import android.text.SpannableString;

import com.benben.widget.R;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/24
 * Time: 14:00
 * 项目名称：base-demo
 * 类名称：SelectorStringConfig
 */
public class SelectorStringConfig {
    public String  titleLeft = "";
    public String  titleRight = "";
    public SpannableString tiltle;
    public boolean isItemShowLine;
    public int itemSelectorColor;
    public int lineColor;
    public float itemTextSelectorSize =16f;
    public float itemTextSize =16f;
    public int itemColor;
    public int dialogBgColor = R.color.dialog_bg;
    public int dialogBgDrawable = -1 ;
    public int titleLeftColor = R.color.color_333333 ;
    public int titleRightColor = R.color.color_red ;
    public boolean isSingleSelector = true;

}
