package com.phyl.app.frame.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.ArrayList;
import java.util.List;

public class HomeListBean<T> implements MultiItemEntity {
    private int itemType;
    private String title;
    private List<T> data;
    /** TYPE_BANNER_2 右侧 iv_1 轮播数据 */
    private List<T> data2;
    /**
     * 最近一次 addAllItem 新增的数据片段，用于 Adapter 增量刷新。
     * transient 避免序列化。
     */
    private transient List<T> lastAddedData;

    public HomeListBean() {
        this.data = new ArrayList<>();
    }

    public HomeListBean(int itemType) {
        this.itemType = itemType;
        this.data = new ArrayList<>();
    }

    public HomeListBean(int itemType, List<T> data) {
        this.itemType = itemType;
        this.data = data != null ? data : new ArrayList<>();
    }

    public HomeListBean(int itemType, String title, List<T> data) {
        this.itemType = itemType;
        this.title = title;
        this.data = data != null ? data : new ArrayList<>();
    }

    @Override
    public int getItemType() {
        return itemType;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data != null ? data : new ArrayList<>();
    }

    public List<T> getData2() {
        return data2;
    }

    public void setData2(List<T> data2) {
        this.data2 = data2 != null ? data2 : new ArrayList<>();
    }

    public int addAllItem(List<T> item) {
        if (this.data == null) {
            this.data = new ArrayList<>();
        }
        List<T> safeItem = item != null ? item : new ArrayList<>();
        this.lastAddedData = new ArrayList<>(safeItem);
        this.data.addAll(safeItem);
        return safeItem.isEmpty() ? -1 : data.indexOf(safeItem.get(0));
    }

    public List<T> getLastAddedData() {
        return lastAddedData;
    }

    public void clearLastAddedData() {
        this.lastAddedData = null;
    }

    public void addItem(T item) {
        if (this.data == null) {
            this.data = new ArrayList<>();
        }
        this.data.add(item);
    }

    public void clearData() {
        if (this.data != null) {
            this.data.clear();
        }
    }

    public boolean isEmpty() {
        return this.data == null || this.data.isEmpty();
    }

    public int getDataSize() {
        return this.data != null ? this.data.size() : 0;
    }
}

