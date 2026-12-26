package com.phyl.app.frame.bean;

import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

public class DressHomeMultiBean implements MultiItemEntity {
    private List<DressHomeListBean> classList;
    private int itemType;//1:分类列表 2:装扮列表
    private String typeImage;
    private String typeName;
    private String dressType;
    private String type;
    private List<DressListBean> goods;
    private List<com.benben.bean.BannerItemBean> bannerList;

    public List<com.benben.bean.BannerItemBean> getBannerList() {
        return bannerList;
    }

    public void setBannerList(List<com.benben.bean.BannerItemBean> bannerList) {
        this.bannerList = bannerList;
    }

    public List<DressHomeListBean> getClassList() {
        return classList;
    }

    public void setClassList(List<DressHomeListBean> classList) {
        this.classList = classList;
    }

    public List<DressListBean> getGoods() {
        return goods;
    }

    public void setGoods(List<DressListBean> goods) {
        this.goods = goods;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getTypeImage() {
        return typeImage;
    }

    public void setTypeImage(String typeImage) {
        this.typeImage = typeImage;
    }

    public String getDressType() {
        return dressType;
    }

    public void setDressType(String dressType) {
        this.dressType = dressType;
    }

    @Override
    public int getItemType() {
        return itemType;
    }
    public void setItemType(int itemType) {
        this.itemType = itemType;
    }
}
