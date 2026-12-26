package com.phyl.app.frame.ui.mine.bean;

import java.util.List;

public class DressListBean {


    private int charmNum;
    private String createBy;
    private String createTime;
    private int delFlag;
    private int dressType;
    private int giftType;
    private String id;
    private String image;
    private String imageEffects;
    private String effectsMd5;
    private int isBb;
    private int isCycle;
    private String name;
    private String namingName;
    private String price;
    private List<PriceList> priceList;
    private String showId;
    private int sort;
    private int status;
    private int type;
    private String updateBy;
    private String updateTime;

    private int isAttired;

    public String getEffectsMd5() {
        return effectsMd5;
    }

    public void setEffectsMd5(String effectsMd5) {
        this.effectsMd5 = effectsMd5;
    }

    public int getIsAttired() {
        return isAttired;
    }

    public void setIsAttired(int isAttired) {
        this.isAttired = isAttired;
    }

    public int getCharmNum() {
        return charmNum;
    }

    public void setCharmNum(int charmNum) {
        this.charmNum = charmNum;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public int getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(int delFlag) {
        this.delFlag = delFlag;
    }

    public int getDressType() {
        return dressType;
    }

    public void setDressType(int dressType) {
        this.dressType = dressType;
    }

    public int getGiftType() {
        return giftType;
    }

    public void setGiftType(int giftType) {
        this.giftType = giftType;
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

    public String getImageEffects() {
        return imageEffects;
    }

    public void setImageEffects(String imageEffects) {
        this.imageEffects = imageEffects;
    }

    public int getIsBb() {
        return isBb;
    }

    public void setIsBb(int isBb) {
        this.isBb = isBb;
    }

    public int getIsCycle() {
        return isCycle;
    }

    public void setIsCycle(int isCycle) {
        this.isCycle = isCycle;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNamingName() {
        return namingName;
    }

    public void setNamingName(String namingName) {
        this.namingName = namingName;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public List<PriceList> getPriceList() {
        return priceList;
    }

    public void setPriceList(List<PriceList> priceList) {
        this.priceList = priceList;
    }

    public String getShowId() {
        return showId;
    }

    public void setShowId(String showId) {
        this.showId = showId;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public class PriceList {

        private String createBy;
        private String createTime;
        private int delFlag;
        private String duration;
        private String goodId;
        private String id;
        private String oldPrice;
        private String price;
        private int sort;
        private String updateBy;
        private String updateTime;
        private boolean isSelect;

        public boolean isSelect() {
            return isSelect;
        }

        public void setSelect(boolean select) {
            isSelect = select;
        }

        public void setCreateBy(String createBy) {
            this.createBy = createBy;
        }
        public String getCreateBy() {
            return createBy;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }
        public String getCreateTime() {
            return createTime;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }
        public int getDelFlag() {
            return delFlag;
        }

        public void setDuration(String duration) {
            this.duration = duration;
        }
        public String getDuration() {
            return duration;
        }

        public void setGoodId(String goodId) {
            this.goodId = goodId;
        }
        public String getGoodId() {
            return goodId;
        }

        public void setId(String id) {
            this.id = id;
        }
        public String getId() {
            return id;
        }

        public void setOldPrice(String oldPrice) {
            this.oldPrice = oldPrice;
        }
        public String getOldPrice() {
            return oldPrice;
        }

        public void setPrice(String price) {
            this.price = price;
        }
        public String getPrice() {
            return price;
        }

        public void setSort(int sort) {
            this.sort = sort;
        }
        public int getSort() {
            return sort;
        }

        public void setUpdateBy(String updateBy) {
            this.updateBy = updateBy;
        }
        public String getUpdateBy() {
            return updateBy;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }
        public String getUpdateTime() {
            return updateTime;
        }

    }
}
