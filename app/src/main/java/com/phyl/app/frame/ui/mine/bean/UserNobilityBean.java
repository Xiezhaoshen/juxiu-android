package com.phyl.app.frame.ui.mine.bean;

import java.io.Serializable;
import java.util.List;

/**
 * 创建日期   2025/3/26 16:13
 *
 * @author bcai
 * @类说明
 */
public class UserNobilityBean implements Serializable {
    private String                createTime;
    private int                   delFlag;
    private List<EquitieListBean> equitieList;
    private Object                expireTime;
    private String                id;
    private String                image;
    private String                imageEffects;
    private int                   isBuy;
    private String                name;
    private String                price;
    private int                   sort;
    private String                userAvatar;
    private String                userId;
    private String                userName;

    private String onePeerageMonth;
    private String onePeerageRatio;
    private String twoPeerageRatio;
    private int isKing;   //是否有称号权限（0.否，1.是）

    private int kingDegreeNum;  //	剩余修改国王名称次数

    public int getKingDegreeNum() {
        return kingDegreeNum;
    }

    public void setKingDegreeNum(int kingDegreeNum) {
        this.kingDegreeNum = kingDegreeNum;
    }

    public int getIsKing() {
        return isKing;
    }

    public void setIsKing(int isKing) {
        this.isKing = isKing;
    }

    public String getOnePeerageMonth() {
        return onePeerageMonth;
    }

    public void setOnePeerageMonth(String onePeerageMonth) {
        this.onePeerageMonth = onePeerageMonth;
    }

    public String getOnePeerageRatio() {
        return onePeerageRatio;
    }

    public void setOnePeerageRatio(String onePeerageRatio) {
        this.onePeerageRatio = onePeerageRatio;
    }

    public String getTwoPeerageRatio() {
        return twoPeerageRatio;
    }

    public void setTwoPeerageRatio(String twoPeerageRatio) {
        this.twoPeerageRatio = twoPeerageRatio;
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

    public List<EquitieListBean> getEquitieList() {
        return equitieList;
    }

    public void setEquitieList(List<EquitieListBean> equitieList) {
        this.equitieList = equitieList;
    }

    public Object getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(Object expireTime) {
        this.expireTime = expireTime;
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

    public int getIsBuy() {
        return isBuy;
    }

    public void setIsBuy(int isBuy) {
        this.isBuy = isBuy;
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

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public static class EquitieListBean implements Serializable{
        private String boundImage;
        private String boundImageEffects;
        private Object createTime;
        private int    delFlag;
        private String detail;
        private int    duration;
        private int    equityType;
        private int    goodsDressType;
        private String goodsIds;
        private int    goodsType;
        private String id;
        private String image;
        private String message;
        private String resourceId;
        private int    sort;
        private String title;
        private int    type;

        public String getBoundImage() {
            return boundImage;
        }

        public void setBoundImage(String boundImage) {
            this.boundImage = boundImage;
        }

        public String getBoundImageEffects() {
            return boundImageEffects;
        }

        public void setBoundImageEffects(String boundImageEffects) {
            this.boundImageEffects = boundImageEffects;
        }

        public Object getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Object createTime) {
            this.createTime = createTime;
        }

        public int getDelFlag() {
            return delFlag;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }

        public int getDuration() {
            return duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public int getEquityType() {
            return equityType;
        }

        public void setEquityType(int equityType) {
            this.equityType = equityType;
        }

        public int getGoodsDressType() {
            return goodsDressType;
        }

        public void setGoodsDressType(int goodsDressType) {
            this.goodsDressType = goodsDressType;
        }

        public String getGoodsIds() {
            return goodsIds;
        }

        public void setGoodsIds(String goodsIds) {
            this.goodsIds = goodsIds;
        }

        public int getGoodsType() {
            return goodsType;
        }

        public void setGoodsType(int goodsType) {
            this.goodsType = goodsType;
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

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getResourceId() {
            return resourceId;
        }

        public void setResourceId(String resourceId) {
            this.resourceId = resourceId;
        }

        public int getSort() {
            return sort;
        }

        public void setSort(int sort) {
            this.sort = sort;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public int getType() {
            return type;
        }

        public void setType(int type) {
            this.type = type;
        }
    }
}
