package com.phyl.app.frame.bean;

import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class DressHomeListBean{

    @SerializedName("goodsList")
    private List<DressListBean> goodsList;
    @SerializedName("type")
    private String type;
    @SerializedName("typeImage")
    private String typeImage;
    @SerializedName("typeName")
    private String typeName;
    @SerializedName("dressType")
    private String dressType;

    public List<DressListBean> getGoodsList() {
        return goodsList;
    }

    public void setGoodsList(List<DressListBean> goodsList) {
        this.goodsList = goodsList;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTypeImage() {
        return typeImage;
    }

    public void setTypeImage(String typeImage) {
        this.typeImage = typeImage;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getDressType() {
        return dressType;
    }

    public void setDressType(String dressType) {
        this.dressType = dressType;
    }

    public static class GoodsListDTO {
        @SerializedName("id")
        private String id;
        @SerializedName("priceList")
        private List<PriceListDTO> priceList;
        @SerializedName("type")
        private String type;
        @SerializedName("image")
        private String image;
        @SerializedName("imageEffects")
        private String imageEffects;
        @SerializedName("name")
        private String name;
        @SerializedName("namingName")
        private String namingName;
        @SerializedName("showId")
        private String showId;
        @SerializedName("price")
        private String price;
        @SerializedName("peerageId")
        private String peerageId;
        @SerializedName("sort")
        private String sort;
        @SerializedName("status")
        private String status;
        @SerializedName("wishMaxNum")
        private String wishMaxNum;
        @SerializedName("createTime")
        private String createTime;
        @SerializedName("cycleTime")
        private String cycleTime;
        @SerializedName("createBy")
        private String createBy;
        @SerializedName("updateTime")
        private String updateTime;
        @SerializedName("effectsMd5")
        private String effectsMd5;
        @SerializedName("updateBy")
        private String updateBy;
        @SerializedName("delFlag")
        private String delFlag;
        @SerializedName("isDiy")
        private String isDiy;
        @SerializedName("charmNum")
        private String charmNum;
        @SerializedName("isBb")
        private String isBb;
        @SerializedName("dressType")
        private String dressType;
        @SerializedName("giftType")
        private String giftType;
        @SerializedName("isCycle")
        private String isCycle;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public List<PriceListDTO> getPriceList() {
            return priceList;
        }

        public void setPriceList(List<PriceListDTO> priceList) {
            this.priceList = priceList;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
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

        public String getShowId() {
            return showId;
        }

        public void setShowId(String showId) {
            this.showId = showId;
        }

        public String getPrice() {
            return price;
        }

        public void setPrice(String price) {
            this.price = price;
        }

        public String getPeerageId() {
            return peerageId;
        }

        public void setPeerageId(String peerageId) {
            this.peerageId = peerageId;
        }

        public String getSort() {
            return sort;
        }

        public void setSort(String sort) {
            this.sort = sort;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getWishMaxNum() {
            return wishMaxNum;
        }

        public void setWishMaxNum(String wishMaxNum) {
            this.wishMaxNum = wishMaxNum;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getCycleTime() {
            return cycleTime;
        }

        public void setCycleTime(String cycleTime) {
            this.cycleTime = cycleTime;
        }

        public String getCreateBy() {
            return createBy;
        }

        public void setCreateBy(String createBy) {
            this.createBy = createBy;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public String getEffectsMd5() {
            return effectsMd5;
        }

        public void setEffectsMd5(String effectsMd5) {
            this.effectsMd5 = effectsMd5;
        }

        public String getUpdateBy() {
            return updateBy;
        }

        public void setUpdateBy(String updateBy) {
            this.updateBy = updateBy;
        }

        public String getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(String delFlag) {
            this.delFlag = delFlag;
        }

        public String getIsDiy() {
            return isDiy;
        }

        public void setIsDiy(String isDiy) {
            this.isDiy = isDiy;
        }

        public String getCharmNum() {
            return charmNum;
        }

        public void setCharmNum(String charmNum) {
            this.charmNum = charmNum;
        }

        public String getIsBb() {
            return isBb;
        }

        public void setIsBb(String isBb) {
            this.isBb = isBb;
        }

        public String getDressType() {
            return dressType;
        }

        public void setDressType(String dressType) {
            this.dressType = dressType;
        }

        public String getGiftType() {
            return giftType;
        }

        public void setGiftType(String giftType) {
            this.giftType = giftType;
        }

        public String getIsCycle() {
            return isCycle;
        }

        public void setIsCycle(String isCycle) {
            this.isCycle = isCycle;
        }

        public static class PriceListDTO {
            @SerializedName("id")
            private String id;
            @SerializedName("goodsId")
            private String goodsId;
            @SerializedName("duration")
            private String duration;
            @SerializedName("oldPrice")
            private String oldPrice;
            @SerializedName("poStringNum")
            private String poStringNum;
            @SerializedName("price")
            private String price;
            @SerializedName("sort")
            private String sort;
            @SerializedName("createTime")
            private String createTime;
            @SerializedName("createBy")
            private String createBy;
            @SerializedName("updateTime")
            private String updateTime;
            @SerializedName("updateBy")
            private String updateBy;
            @SerializedName("delFlag")
            private String delFlag;

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getGoodsId() {
                return goodsId;
            }

            public void setGoodsId(String goodsId) {
                this.goodsId = goodsId;
            }

            public String getDuration() {
                return duration;
            }

            public void setDuration(String duration) {
                this.duration = duration;
            }

            public String getOldPrice() {
                return oldPrice;
            }

            public void setOldPrice(String oldPrice) {
                this.oldPrice = oldPrice;
            }

            public String getPoStringNum() {
                return poStringNum;
            }

            public void setPoStringNum(String poStringNum) {
                this.poStringNum = poStringNum;
            }

            public String getPrice() {
                return price;
            }

            public void setPrice(String price) {
                this.price = price;
            }

            public String getSort() {
                return sort;
            }

            public void setSort(String sort) {
                this.sort = sort;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getCreateBy() {
                return createBy;
            }

            public void setCreateBy(String createBy) {
                this.createBy = createBy;
            }

            public String getUpdateTime() {
                return updateTime;
            }

            public void setUpdateTime(String updateTime) {
                this.updateTime = updateTime;
            }

            public String getUpdateBy() {
                return updateBy;
            }

            public void setUpdateBy(String updateBy) {
                this.updateBy = updateBy;
            }

            public String getDelFlag() {
                return delFlag;
            }

            public void setDelFlag(String delFlag) {
                this.delFlag = delFlag;
            }
        }
    }
}
