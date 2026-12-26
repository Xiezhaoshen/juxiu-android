package com.benben.bean;

import java.util.List;

public class RoomGiftListBean {

    private int code;
    private String msg;
    private List<RecordsBean> rows;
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

    public void setRows(List<RecordsBean> rows) {
        this.rows = rows;
    }
    public List<RecordsBean> getRows() {
        return rows;
    }

    public void setTotal(int total) {
        this.total = total;
    }
    public int getTotal() {
        return total;
    }


    public class RecordsBean {

        private String id;
        private String  type;
        private String image;
        private String imageEffects;
        private String goodsName;
        private String name;
        private int duration;
        private String price;
        private String kindId;
        private int sort;
        private String createTime;
        private String createBy;
        private String updateTime;
        private String updateBy;
        private int delFlag;
        private int genreType;
        private int grade;
        private int isUnlocked;
        private String relationId;
        private String tabId;
        private String tabSort;
        private String lottoGoodsId;
        private int charmNum;
        private int cpDays;
        private int lottoGoodsNum;
        private int lottoGoodsProb;
        private int isMicGift;

        private String goodsNum;

        private String goodsImage;

        public String getGoodsImage() {
            return goodsImage;
        }

        public void setGoodsImage(String goodsImage) {
            this.goodsImage = goodsImage;
        }

        private boolean isSelect;

        private int number = 0;


        public int getNumber() {
            return number;
        }

        public void setNumber(int number) {
            this.number = number;
        }

        public boolean isSelect() {
            return isSelect;
        }

        public void setSelect(boolean select) {
            isSelect = select;
        }


        public String getGoodsNum() {
            return goodsNum;
        }

        public void setGoodsNum(String goodsNum) {
            this.goodsNum = goodsNum;
        }

        public void setId(String id) {
            this.id = id;
        }
        public String getId() {
            return id;
        }

        public void setType(String type) {
            this.type = type;
        }
        public String getType() {
            return type;
        }

        public void setImage(String image) {
            this.image = image;
        }
        public String getImage() {
            return image;
        }

        public void setImageEffects(String imageEffects) {
            this.imageEffects = imageEffects;
        }
        public String getImageEffects() {
            return imageEffects;
        }

        public void setGoodsName(String goodsName) {
            this.goodsName = goodsName;
        }
        public String getGoodsName() {
            return goodsName;
        }

        public void setName(String name) {
            this.name = name;
        }
        public String getName() {
            return name;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }
        public int getDuration() {
            return duration;
        }

        public void setPrice(String price) {
            this.price = price;
        }
        public String getPrice() {
            return price;
        }

        public void setKindId(String kindId) {
            this.kindId = kindId;
        }
        public String getKindId() {
            return kindId;
        }

        public void setSort(int sort) {
            this.sort = sort;
        }
        public int getSort() {
            return sort;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }
        public String getCreateTime() {
            return createTime;
        }

        public void setCreateBy(String createBy) {
            this.createBy = createBy;
        }
        public String getCreateBy() {
            return createBy;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }
        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateBy(String updateBy) {
            this.updateBy = updateBy;
        }
        public String getUpdateBy() {
            return updateBy;
        }

        public void setDelFlag(int delFlag) {
            this.delFlag = delFlag;
        }
        public int getDelFlag() {
            return delFlag;
        }

        public void setGenreType(int genreType) {
            this.genreType = genreType;
        }
        public int getGenreType() {
            return genreType;
        }

        public void setGrade(int grade) {
            this.grade = grade;
        }
        public int getGrade() {
            return grade;
        }

        public void setIsUnlocked(int isUnlocked) {
            this.isUnlocked = isUnlocked;
        }
        public int getIsUnlocked() {
            return isUnlocked;
        }

        public void setRelationId(String relationId) {
            this.relationId = relationId;
        }
        public String getRelationId() {
            return relationId;
        }

        public void setTabId(String tabId) {
            this.tabId = tabId;
        }
        public String getTabId() {
            return tabId;
        }

        public void setTabSort(String tabSort) {
            this.tabSort = tabSort;
        }
        public String getTabSort() {
            return tabSort;
        }

        public void setLottoGoodsId(String lottoGoodsId) {
            this.lottoGoodsId = lottoGoodsId;
        }
        public String getLottoGoodsId() {
            return lottoGoodsId;
        }

        public void setCharmNum(int charmNum) {
            this.charmNum = charmNum;
        }
        public int getCharmNum() {
            return charmNum;
        }

        public void setCpDays(int cpDays) {
            this.cpDays = cpDays;
        }
        public int getCpDays() {
            return cpDays;
        }

        public void setLottoGoodsNum(int lottoGoodsNum) {
            this.lottoGoodsNum = lottoGoodsNum;
        }
        public int getLottoGoodsNum() {
            return lottoGoodsNum;
        }

        public void setLottoGoodsProb(int lottoGoodsProb) {
            this.lottoGoodsProb = lottoGoodsProb;
        }
        public int getLottoGoodsProb() {
            return lottoGoodsProb;
        }

    }
}
