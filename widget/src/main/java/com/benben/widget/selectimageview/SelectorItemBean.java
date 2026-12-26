package com.benben.widget.selectimageview;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/8
 * Time: 14:43
 * 项目名称：基础框架
 * 类名称：SelectorItemBean
 */
public class SelectorItemBean {
    public boolean isSelectorMode;
    public boolean isShowDelete;
    public int  srcAdd;
    public int  srcDelete;
    public float cornerRadius;

    public SelectorItemBean(boolean isSelectorMode, int srcAdd, int srcDelete, float cornerRadius,boolean isShowDelete) {
        this.isSelectorMode = isSelectorMode;
        this.srcAdd = srcAdd;
        this.srcDelete = srcDelete;
        this.cornerRadius = cornerRadius;
        this.isShowDelete = isShowDelete;
    }
}
