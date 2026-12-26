package com.benben.room.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;

public class WishListBean implements MultiItemEntity {

    public static final int TYPE_EMPTY = 1;
    public static final int TYPE_NORMAL = 2;
    private String id;
    private String image;
    private String name;
    private String nowNum;
    private String price;
    private String wishNum;
    private String goodsId;

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
    }

    @Override
    public int getItemType() {
        if ("-1".equals(id)) {
            return TYPE_EMPTY;
        }
        return TYPE_NORMAL;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNowNum() {
        return nowNum;
    }

    public void setNowNum(String nowNum) {
        this.nowNum = nowNum;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getWishNum() {
        return wishNum;
    }

    public void setWishNum(String wishNum) {
        this.wishNum = wishNum;
    }
}
