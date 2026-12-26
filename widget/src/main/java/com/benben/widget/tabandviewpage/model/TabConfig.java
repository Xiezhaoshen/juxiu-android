package com.benben.widget.tabandviewpage.model;

import android.graphics.drawable.Drawable;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/6/24
 * Time: 16:23
 * 项目名称：BaseFramework
 * 类名称：TabConfig
 */
public class TabConfig {
    private int tabColor;
    private int tabSelectorColor;
    private float tabTextSize;
    private int lineColor;
    private Drawable lineDrawable;
    private int lineWidth = -1;
    private int lineHeight = -1;
    private int tabWidth = -1;
    private int pdLeft = -1;
    private int pdRight = -1;
    private int pdTop = -1;
    private int pdBottom = -1;
    private int lineBottom = -1;

    public int getLineBottom() {
        return lineBottom;
    }

    public void setLineBottom(int lineBottom) {
        this.lineBottom = lineBottom;
    }

    public Drawable getLineDrawable() {
        return lineDrawable;
    }

    public void setLineDrawable(Drawable lineDrawable) {
        this.lineDrawable = lineDrawable;
    }

    public int getPdLeft() {
        return pdLeft;
    }

    public void setPdLeft(int pdLeft) {
        this.pdLeft = pdLeft;
    }

    public int getPdRight() {
        return pdRight;
    }

    public void setPdRight(int pdRight) {
        this.pdRight = pdRight;
    }

    public int getPdTop() {
        return pdTop;
    }

    public void setPdTop(int pdTop) {
        this.pdTop = pdTop;
    }

    public int getPdBottom() {
        return pdBottom;
    }

    public void setPdBottom(int pdBottom) {
        this.pdBottom = pdBottom;
    }

    public int getTabWidth() {
        return tabWidth;
    }

    public void setTabWidth(int tabWidth) {
        this.tabWidth = tabWidth;
    }

    public int getTabColor() {
        return tabColor;
    }

    public void setTabColor(int tabColor) {
        this.tabColor = tabColor;
    }

    public int getTabSelectorColor() {
        return tabSelectorColor;
    }

    public void setTabSelectorColor(int tabSelectorColor) {
        this.tabSelectorColor = tabSelectorColor;
    }

    public float getTabTextSize() {
        return tabTextSize;
    }

    public void setTabTextSize(float tabTextSize) {
        this.tabTextSize = tabTextSize;
    }

    public int getLineColor() {
        return lineColor;
    }

    public void setLineColor(int lineColor) {
        this.lineColor = lineColor;
    }

    public int getLineWidth() {
        return lineWidth;
    }

    public void setLineWidth(int lineWidth) {
        this.lineWidth = lineWidth;
    }

    public int getLineHeight() {
        return lineHeight;
    }

    public void setLineHeight(int lineHeight) {
        this.lineHeight = lineHeight;
    }

    public int getColor(boolean isSelector){
        return isSelector?tabSelectorColor:tabColor;
    }
}
