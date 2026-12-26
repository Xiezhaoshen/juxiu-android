package com.benben.frame.base.bean;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SendGiftBean {
    private String current;
    private List<String> orders;
    private String pages;

    @SerializedName("rows")
    private List<Records> records;
    private boolean searchCount;
    private String size;
    private String total;
    public void setCurrent(String current) {
        this.current = current;
    }
    public String getCurrent() {
        return current;
    }

    public void setOrders(List<String> orders) {
        this.orders = orders;
    }
    public List<String> getOrders() {
        return orders;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }
    public String getPages() {
        return pages;
    }

    public void setRecords(List<Records> records) {
        this.records = records;
    }
    public List<Records> getRecords() {
        return records;
    }

    public void setSearchCount(boolean searchCount) {
        this.searchCount = searchCount;
    }
    public boolean getSearchCount() {
        return searchCount;
    }

    public void setSize(String size) {
        this.size = size;
    }
    public String getSize() {
        return size;
    }

    public void setTotal(String total) {
        this.total = total;
    }
    public String getTotal() {
        return total;
    }


    public class Records {

        private String createBy;
        private String createTime;
        private int delFlag;

        private String gifsUrl;

        @SerializedName("goodsName")
        private String giftName;
        @SerializedName("price")
        private String giftPrice;
        @SerializedName("goodsImage")
        private String giftUrl;
        private String id;
        private String updateBy;
        private String updateTime;

        private boolean isChecked;

        private String number;

        public String getNumber() {
            return number;
        }

        public void setNumber(String number) {
            this.number = number;
        }

        public boolean isChecked() {
            return isChecked;
        }

        public void setChecked(boolean checked) {
            isChecked = checked;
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

        public void setGifsUrl(String gifsUrl) {
            this.gifsUrl = gifsUrl;
        }
        public String getGifsUrl() {
            return gifsUrl;
        }

        public void setGiftName(String giftName) {
            this.giftName = giftName;
        }
        public String getGiftName() {
            return giftName;
        }

        public void setGiftPrice(String giftPrice) {
            this.giftPrice = giftPrice;
        }
        public String getGiftPrice() {
            return giftPrice;
        }

        public void setGiftUrl(String giftUrl) {
            this.giftUrl = giftUrl;
        }
        public String getGiftUrl() {
            return giftUrl;
        }

        public void setId(String id) {
            this.id = id;
        }
        public String getId() {
            return id;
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
