package com.benben.room.bean;

import java.util.List;

public class RoomRoseDetailsBean {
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


    public class Rows {

        private String createTime;
        private String donateAmount;
        private String goodsId;
        private String goodsImage;
        private String goodsName;
        private int goodsNum;
        private String userAvatar;
        private String userName;
        private String userProvince;
        private int userSex;
        private String isBoundMysterious = "0";//是否是神秘人 1是，0否

        public String getIsBoundMysterious() {
            return isBoundMysterious;
        }

        public void setIsBoundMysterious(String isBoundMysterious) {
            this.isBoundMysterious = isBoundMysterious;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setDonateAmount(String donateAmount) {
            this.donateAmount = donateAmount;
        }

        public String getDonateAmount() {
            return donateAmount;
        }

        public void setGoodsId(String goodsId) {
            this.goodsId = goodsId;
        }

        public String getGoodsId() {
            return goodsId;
        }

        public void setGoodsImage(String goodsImage) {
            this.goodsImage = goodsImage;
        }

        public String getGoodsImage() {
            return goodsImage;
        }

        public void setGoodsName(String goodsName) {
            this.goodsName = goodsName;
        }

        public String getGoodsName() {
            return goodsName;
        }

        public void setGoodsNum(int goodsNum) {
            this.goodsNum = goodsNum;
        }

        public int getGoodsNum() {
            return goodsNum;
        }

        public void setUserAvatar(String userAvatar) {
            this.userAvatar = userAvatar;
        }

        public String getUserAvatar() {
            return userAvatar;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getUserName() {
            return "1".equals(isBoundMysterious) ? "神秘人" : userName;
        }

        public void setUserProvince(String userProvince) {
            this.userProvince = userProvince;
        }

        public String getUserProvince() {
            return userProvince;
        }

        public void setUserSex(int userSex) {
            this.userSex = userSex;
        }

        public int getUserSex() {
            return userSex;
        }

    }

}
