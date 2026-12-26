package com.benben.widget.customtabview;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/3/5
 * Time: 16:54
 * 项目名称：RotateLive
 * 类名称：TabBean
 */
public abstract class TabBean {
    public abstract String getContent();//显示的内容
    private boolean isSelector;//是否被选中
    private boolean isShowRed;


    public boolean isSelector() {
        return isSelector;
    }

    public void setSelector(boolean selector) {
        isSelector = selector;
    }

    public boolean isShowRed() {
        return isShowRed;
    }

    public void setShowRed(boolean showRed) {
        isShowRed = showRed;
    }
}
