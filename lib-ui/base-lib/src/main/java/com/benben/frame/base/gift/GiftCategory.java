package com.benben.frame.base.gift;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class GiftCategory implements Parcelable {
    public final String categoryName;
    public List<GiftItem> gifts;
    private String categoryId; // 唯一标识
    private GiftItem selectedItem; // 当前分类选中项
    private String directId;

    public GiftCategory(String categoryName, String directId, String categoryId, List<GiftItem> gifts) {
        this.categoryName = categoryName;
        this.categoryId = categoryId;
        this.directId = directId;
        this.gifts = gifts;
    }

    protected GiftCategory(Parcel in) {
        categoryName = in.readString();
        categoryId = in.readString();
        directId = in.readString();
        gifts = in.createTypedArrayList(GiftItem.CREATOR);
    }

    public static final Creator<GiftCategory> CREATOR = new Creator<GiftCategory>() {
        @Override
        public GiftCategory createFromParcel(Parcel in) {
            return new GiftCategory(in);
        }

        @Override
        public GiftCategory[] newArray(int size) {
            return new GiftCategory[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(categoryName);
        dest.writeString(categoryId);
        dest.writeString(directId);
        dest.writeTypedList(gifts);
    }

    public String getDirectId() {
        return directId;
    }

    public void setDirectId(String directId) {
        this.directId = directId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setGifts(List<GiftItem> gifts) {
        this.gifts = gifts;
    }

    public List<GiftItem> getGifts() {
        return gifts;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public void setSelectedItem(GiftItem item) {
        if (selectedItem != null) {
            selectedItem.setSelect(false);
        }
        if (item != null) {
            item.setSelect(true);
        }
        selectedItem = item;
    }

    public static class GiftItem implements Parcelable {


        private String giftType;
        private String id;
        private String image;
        private String imageEffects;
        private String name;
        private String price;
        private String count = "1";
        private boolean isSelect;
        private int isBb;
        private int isCycle;
        private String categoryId;
        private int type;
        private String namingName;
        private String showId;
        private String peerageId;
        private int sort;
        private int status;
        private int wishMaxNum;
        private String createTime;
        private String createBy;
        private String updateTime;
        private String effectsMd5;
        private String updateBy;
        private int delFlag;
        private int isDiy;
        private int dressType;
        private int isSend;//是否有权赠送（贵族礼物专用）(0.否，1.是)
        private String goodsNum = "0";
        private String knapsackId;
        private boolean isBackPack;

        public String getKnapsackId() {
            return knapsackId;
        }

        public void setKnapsackId(String knapsackId) {
            this.knapsackId = knapsackId;
        }

        public boolean isBackPack() {
            return isBackPack;
        }

        public void setBackPack(boolean backPack) {
            isBackPack = backPack;
        }

        public String getGoodsNum() {
            return goodsNum;
        }

        public void setGoodsNum(String goodsNum) {
            this.goodsNum = goodsNum;
        }

        public int getIsSend() {
            return isSend;
        }

        public void setIsSend(int isSend) {
            this.isSend = isSend;
        }

        public String getCategoryId() {
            return categoryId;
        }

        public void setCategoryId(String categoryId) {
            this.categoryId = categoryId;
        }

        public boolean isSelect() {
            return isSelect;
        }

        public void setSelect(boolean select) {
            isSelect = select;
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

        protected GiftItem(Parcel in) {
            id = in.readString();
            name = in.readString();
            image = in.readString();
            imageEffects = in.readString();
            goodsNum = in.readString();
            price = in.readString();
            count = in.readString();
            effectsMd5 = in.readString();
            isBb = in.readInt();
            isCycle = in.readInt();
            isDiy = in.readInt();
            isSend = in.readInt();
            isSelect = in.readInt() != 0;
            namingName = in.readString();
        }

        public static final Creator<GiftItem> CREATOR = new Creator<GiftItem>() {
            @Override
            public GiftItem createFromParcel(Parcel in) {
                return new GiftItem(in);
            }

            @Override
            public GiftItem[] newArray(int size) {
                return new GiftItem[size];
            }
        };

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(id);
            dest.writeString(name);
            dest.writeString(image);
            dest.writeString(imageEffects);
            dest.writeString(price);
            dest.writeString(count);
            dest.writeString(namingName);
            dest.writeString(effectsMd5);
            dest.writeString(goodsNum);
            dest.writeInt(isBb);
            dest.writeInt(isDiy);
            dest.writeInt(isCycle);
            dest.writeInt(isSend);
            dest.writeByte((byte) (isSelect ? 1 : 0));
        }

        public String getGiftType() {
            return giftType;
        }

        public void setGiftType(String giftType) {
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

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPrice() {
            return price;
        }

        public void setPrice(String price) {
            this.price = price;
        }

        public String getCount() {
            return count;
        }

        public void setCount(String count) {
            this.count = count;
        }

        public int getType() {
            return type;
        }

        public void setType(int type) {
            this.type = type;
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

        public String getPeerageId() {
            return peerageId;
        }

        public void setPeerageId(String peerageId) {
            this.peerageId = peerageId;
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

        public int getWishMaxNum() {
            return wishMaxNum;
        }

        public void setWishMaxNum(int wishMaxNum) {
            this.wishMaxNum = wishMaxNum;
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

        public int getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }

        public int getIsDiy() {
            return isDiy;
        }

        public void setIsDiy(int isDiy) {
            this.isDiy = isDiy;
        }

        public int getDressType() {
            return dressType;
        }

        public void setDressType(int dressType) {
            this.dressType = dressType;
        }
    }

}
