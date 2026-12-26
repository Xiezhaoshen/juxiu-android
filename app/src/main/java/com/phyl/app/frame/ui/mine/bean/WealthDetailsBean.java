package com.phyl.app.frame.ui.mine.bean;

import java.util.List;

public class WealthDetailsBean {

    private int consumeLevel;
    private String consumeNum;
    private String countNum;
    private List<EquitiesListDTO> equitieList;
    private String introduce;
    private int isNow;
    private int needNum;
    private int nextLevel;
    private String nextName;
    private int startNum;
    private String background;
    private String image;
    private String medalImage;
    private String name;

    private int wealthNum;
    private int gapMaxMum;

    private int minMum;

    private int maxMum;

    private int charmNum;

    public String getNextName() {
        return nextName;
    }

    public void setNextName(String nextName) {
        this.nextName = nextName;
    }

    public int getCharmNum() {
        return charmNum;
    }

    public void setCharmNum(int charmNum) {
        this.charmNum = charmNum;
    }

    public int getWealthNum() {
        return wealthNum;
    }

    public void setWealthNum(int wealthNum) {
        this.wealthNum = wealthNum;
    }

    public int getGapMaxMum() {
        return gapMaxMum;
    }

    public void setGapMaxMum(int gapMaxMum) {
        this.gapMaxMum = gapMaxMum;
    }

    public int getMinMum() {
        return minMum;
    }

    public void setMinMum(int minMum) {
        this.minMum = minMum;
    }

    public int getMaxMum() {
        return maxMum;
    }

    public void setMaxMum(int maxMum) {
        this.maxMum = maxMum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getConsumeLevel() {
        return consumeLevel;
    }

    public void setConsumeLevel(int consumeLevel) {
        this.consumeLevel = consumeLevel;
    }

    public String getConsumeNum() {
        return consumeNum;
    }

    public void setConsumeNum(String consumeNum) {
        this.consumeNum = consumeNum;
    }

    public String getCountNum() {
        return countNum;
    }

    public void setCountNum(String countNum) {
        this.countNum = countNum;
    }

    public List<EquitiesListDTO> getEquitieList() {
        return equitieList;
    }

    public void setEquitieList(List<EquitiesListDTO> equitieList) {
        this.equitieList = equitieList;
    }

    public String getIntroduce() {
        return introduce;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public int getIsNow() {
        return isNow;
    }

    public void setIsNow(int isNow) {
        this.isNow = isNow;
    }

    public int getNeedNum() {
        return needNum;
    }

    public void setNeedNum(int needNum) {
        this.needNum = needNum;
    }

    public int getNextLevel() {
        return nextLevel;
    }

    public void setNextLevel(int nextLevel) {
        this.nextLevel = nextLevel;
    }

    public int getStartNum() {
        return startNum;
    }

    public void setStartNum(int startNum) {
        this.startNum = startNum;
    }

    public String getBackground() {
        return background;
    }

    public void setBackground(String background) {
        this.background = background;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getMedalImage() {
        return medalImage;
    }

    public void setMedalImage(String medalImage) {
        this.medalImage = medalImage;
    }

    public static class EquitiesListDTO {
        private String boundImage;
        private String boundImageEffects;
        private String colorTone;
        private String createTime;
        private int delFlag;
        private String detail;
        private int duration;
        private int equityType;
        private int goodsDressType;
        private String goodsIds;
        private int goodsType;
        private String id;
        private String image;
        private int isUnlock;
        private String message;
        private String resourceId;
        private int sort;
        private String title;
        private int type;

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

        public String getColorTone() {
            return colorTone;
        }

        public void setColorTone(String colorTone) {
            this.colorTone = colorTone;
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

        public int getIsUnlock() {
            return isUnlock;
        }

        public void setIsUnlock(int isUnlock) {
            this.isUnlock = isUnlock;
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
