package com.benben.room.bean;

import java.util.List;

public class SaleListBean {

    private int code;
    private String msg;
    private List<Rows> rows;
    private int total;
    public void setCode(int code) {
        this.code = code;
    }
    public int getCode() {
        return code;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
    public String getMsg() {
        return msg;
    }

    public void setRows(List<Rows> rows) {
        this.rows = rows;
    }
    public List<Rows> getRows() {
        return rows;
    }

    public void setTotal(int total) {
        this.total = total;
    }
    public int getTotal() {
        return total;
    }

    public static class Rows {
        private int auctionMaxNum;
        private String createBy;
        private String  createTime;
        private String dayId;
        private int delFlag;
        private String directId;
        private String giftId;
        private String giftPrice;
        private String goodsImage;
        private String goodsImageEffects;
        private String goodsName;
        private String id;
        private String maxGiftId;
        private int maxGiftPrice;
        private String maxGoodsImage;
        private String maxGoodsImageEffects;
        private String maxGoodsName;
        private int patDayNum;
        private String patUserId;
        private String relationId;
        private String relationName;
        private int status;
        private String updateBy;
        private String updateTime;
        private String userId;
        private String userPatId;
        private String patUserName;
        private String isBoundMysterious="0";

        public String getIsBoundMysterious() {
            return isBoundMysterious;
        }

        public void setIsBoundMysterious(String isBoundMysterious) {
            this.isBoundMysterious = isBoundMysterious;
        }

        public String getPatUserName() {
            return patUserName;
        }

        public void setPatUserName(String patUserName) {
            this.patUserName = patUserName;
        }

        public void setAuctionMaxNum(int auctionMaxNum) {
            this.auctionMaxNum = auctionMaxNum;
        }
        public int getAuctionMaxNum() {
            return auctionMaxNum;
        }

        public void setCreateBy(String createBy) {
            this.createBy = createBy;
        }
        public String getCreateBy() {
            return createBy;
        }

        public void setCreateTime(String  createTime) {
            this.createTime = createTime;
        }
        public String getCreateTime() {
            return createTime;
        }

        public void setDayId(String dayId) {
            this.dayId = dayId;
        }
        public String getDayId() {
            return dayId;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }
        public int getDelFlag() {
            return delFlag;
        }

        public void setDirectId(String directId) {
            this.directId = directId;
        }
        public String getDirectId() {
            return directId;
        }

        public void setGiftId(String giftId) {
            this.giftId = giftId;
        }
        public String getGiftId() {
            return giftId;
        }

        public void setGiftPrice(String giftPrice) {
            this.giftPrice = giftPrice;
        }
        public String getGiftPrice() {
            return giftPrice;
        }

        public void setGoodsImage(String goodsImage) {
            this.goodsImage = goodsImage;
        }
        public String getGoodsImage() {
            return goodsImage;
        }

        public void setGoodsImageEffects(String goodsImageEffects) {
            this.goodsImageEffects = goodsImageEffects;
        }
        public String getGoodsImageEffects() {
            return goodsImageEffects;
        }

        public void setGoodsName(String goodsName) {
            this.goodsName = goodsName;
        }
        public String getGoodsName() {
            return goodsName;
        }

        public void setId(String id) {
            this.id = id;
        }
        public String getId() {
            return id;
        }

        public void setMaxGiftId(String maxGiftId) {
            this.maxGiftId = maxGiftId;
        }
        public String getMaxGiftId() {
            return maxGiftId;
        }

        public void setMaxGiftPrice(int maxGiftPrice) {
            this.maxGiftPrice = maxGiftPrice;
        }
        public int getMaxGiftPrice() {
            return maxGiftPrice;
        }

        public void setMaxGoodsImage(String maxGoodsImage) {
            this.maxGoodsImage = maxGoodsImage;
        }
        public String getMaxGoodsImage() {
            return maxGoodsImage;
        }

        public void setMaxGoodsImageEffects(String maxGoodsImageEffects) {
            this.maxGoodsImageEffects = maxGoodsImageEffects;
        }
        public String getMaxGoodsImageEffects() {
            return maxGoodsImageEffects;
        }

        public void setMaxGoodsName(String maxGoodsName) {
            this.maxGoodsName = maxGoodsName;
        }
        public String getMaxGoodsName() {
            return maxGoodsName;
        }

        public void setPatDayNum(int patDayNum) {
            this.patDayNum = patDayNum;
        }
        public int getPatDayNum() {
            return patDayNum;
        }

        public void setPatUserId(String patUserId) {
            this.patUserId = patUserId;
        }
        public String getPatUserId() {
            return patUserId;
        }

        public void setRelationId(String relationId) {
            this.relationId = relationId;
        }
        public String getRelationId() {
            return relationId;
        }

        public void setRelationName(String relationName) {
            this.relationName = relationName;
        }
        public String getRelationName() {
            return relationName;
        }

        public void setStatus(int status) {
            this.status = status;
        }
        public int getStatus() {
            return status;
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

        public void setUserId(String userId) {
            this.userId = userId;
        }
        public String getUserId() {
            return userId;
        }

        public void setUserPatId(String userPatId) {
            this.userPatId = userPatId;
        }
        public String getUserPatId() {
            return userPatId;
        }
    }


}
