package com.benben.widget.tabandviewpage.model;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/7/19
 * Time: 17:06
 * 项目名称：BaseFramework
 * 类名称：BottomConfig
 */
public class BottomConfig {
    private int selectorTextColor;
    private int textColor;
    private int liveHeight;
    private int liveWidth;
    private int imageWidth;
    private int imageHeight;
    private int marginLeft;
    private int marginRight;
    private int marginBottom;
    private int marginLogoBottom;
    private float textSize;

    public int getMarginLogoBottom() {
        return marginLogoBottom;
    }

    public void setMarginLogoBottom(int marginLogoBottom) {
        this.marginLogoBottom = marginLogoBottom;
    }

    public int getImageWidth() {
        return imageWidth;
    }

    public void setImageWidth(int imageWidth) {
        this.imageWidth = imageWidth;
    }

    public int getImageHeight() {
        return imageHeight;
    }

    public void setImageHeight(int imageHeight) {
        this.imageHeight = imageHeight;
    }

    public int getSelectorTextColor() {
        return selectorTextColor;
    }

    public void setSelectorTextColor(int selectorTextColor) {
        this.selectorTextColor = selectorTextColor;
    }

    public int getTextColor() {
        return textColor;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }

    public int getLiveHeight() {
        return liveHeight;
    }

    public void setLiveHeight(int liveHeight) {
        this.liveHeight = liveHeight;
    }

    public int getLiveWidth() {
        return liveWidth;
    }

    public void setLiveWidth(int liveWidth) {
        this.liveWidth = liveWidth;
    }

    public int getMarginLeft() {
        return marginLeft;
    }

    public void setMarginLeft(int marginLeft) {
        this.marginLeft = marginLeft;
    }

    public int getMarginRight() {
        return marginRight;
    }

    public void setMarginRight(int marginRight) {
        this.marginRight = marginRight;
    }

    public int getMarginBottom() {
        return marginBottom;
    }

    public void setMarginBottom(int marginBottom) {
        this.marginBottom = marginBottom;
    }

    public float getTextSize() {
        return textSize;
    }

    public void setTextSize(float textSize) {
        this.textSize = textSize;
    }

    public int getColor(boolean isSelector) {
        return isSelector ? selectorTextColor : textColor;
    }
}
