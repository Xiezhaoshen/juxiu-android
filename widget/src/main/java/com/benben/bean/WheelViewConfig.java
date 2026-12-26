package com.benben.bean;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/7/15
 * Time: 18:14
 * 项目名称：基础框架
 * 类名称：WheelViewConfig
 */
public class WheelViewConfig {
    private String title;
    private String cancel;
    private String sure;
    private boolean isShowLeft = true;
    private List<WheelBaseBean> datas;
    private int selectColor = -1;
    private int textColor = -1;

    public String getTitle() {
        return title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public String getCancel() {
        return cancel == null ? "" : cancel;
    }

    public void setCancel(String cancel) {
        this.cancel = cancel == null ? "" : cancel;
    }

    public String getSure() {
        return sure == null ? "" : sure;
    }

    public void setSure(String sure) {
        this.sure = sure == null ? "" : sure;
    }

    public boolean isShowLeft() {
        return isShowLeft;
    }

    public void setShowLeft(boolean showLeft) {
        isShowLeft = showLeft;
    }

    public List<WheelBaseBean> getDatas() {
        if (datas == null) {
            return new ArrayList<>();
        }
        return datas;
    }

    public void setDatas(List<WheelBaseBean> datas) {
        this.datas = datas;
    }

    public int getSelectColor() {
        return selectColor;
    }

    public void setSelectColor(int selectColor) {
        this.selectColor = selectColor;
    }

    public int getTextColor() {
        return textColor;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }
}
