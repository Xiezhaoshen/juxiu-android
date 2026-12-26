package com.benben.bean;

import java.io.Serializable;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/4/6
 * Time: 14:19
 * 项目名称：base-demo
 * 类名称：TabBean
 */
public class TabBean extends BaseSelectorStringBean implements Serializable {

    /**
     * createTime : null
     * deleteFlag : 0
     * id : 41241231213
     * sort : 10
     * tag : 英语
     */

    private Object createTime;
    private int deleteFlag;
    private String id;
    private String sort;
    private String tag;

    public TabBean(boolean isSelector, String id, String tag) {
        super(isSelector);
        this.id = id;
        this.tag = tag;
    }
    public TabBean(String id, String tag) {
        super(false);
        this.id = id;
        this.tag = tag;
    }
    public TabBean(String tag) {
        super(false);
        this.tag = tag;
    }


    public Object getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Object createTime) {
        this.createTime = createTime;
    }

    public int getDeleteFlag() {
        return deleteFlag;
    }

    public void setDeleteFlag(int deleteFlag) {
        this.deleteFlag = deleteFlag;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getSort() {
        return sort == null ? "" : sort;
    }

    public void setSort(String sort) {
        this.sort = sort == null ? "" : sort;
    }

    public String getTag() {
        return tag == null ? "" : tag;
    }

    public void setTag(String tag) {
        this.tag = tag == null ? "" : tag;
    }

    @Override
    public String stringName() {
        return getTag();
    }

    @Override
    public String stringID() {
        return getId();
    }
}
