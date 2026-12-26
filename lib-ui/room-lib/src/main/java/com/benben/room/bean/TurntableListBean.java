package com.benben.room.bean;

import android.graphics.Bitmap;

import com.benben.widget.turntable.TurntableWheelData;

import java.util.List;

public class TurntableListBean {

    private String id;
    private String name;
    private String startTime;
    private String endTime;
    private int isStart;
    private List<TurnplateGoodsListDTO> turnplateGoodsList;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public int getIsStart() {
        return isStart;
    }

    public void setIsStart(int isStart) {
        this.isStart = isStart;
    }

    public List<TurnplateGoodsListDTO> getTurnplateGoodsList() {
        return turnplateGoodsList;
    }

    public void setTurnplateGoodsList(List<TurnplateGoodsListDTO> turnplateGoodsList) {
        this.turnplateGoodsList = turnplateGoodsList;
    }

    public static class TurnplateGoodsListDTO implements TurntableWheelData {
        private String id;
        private String turnplateId;
        private String name;
        private int type;
        private String image;
        private int sort;
        private int weight;
        private int status;
        private int goldNum;
        private String goodsId;
        private String createTime;
        private String createBy;
        private Bitmap bitmap;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTurnplateId() {
            return turnplateId;
        }

        public void setTurnplateId(String turnplateId) {
            this.turnplateId = turnplateId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getType() {
            return type;
        }

        public void setType(int type) {
            this.type = type;
        }

        public String getImage() {
            return image;
        }

        public void setImage(String image) {
            this.image = image;
        }

        public int getSort() {
            return sort;
        }

        public void setSort(int sort) {
            this.sort = sort;
        }

        public int getWeight() {
            return weight;
        }

        public void setWeight(int weight) {
            this.weight = weight;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public int getGoldNum() {
            return goldNum;
        }

        public void setGoldNum(int goldNum) {
            this.goldNum = goldNum;
        }

        public String getGoodsId() {
            return goodsId;
        }

        public void setGoodsId(String goodsId) {
            this.goodsId = goodsId;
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

        @Override
        public String getLotteryName() {
            return name;
        }

        @Override
        public Bitmap getImageBitmap() {
            return bitmap;
        }

        @Override
        public String getImagePath() {
            return image;
        }

        @Override
        public void setImageBitmap(Bitmap bitmap) {
            this.bitmap = bitmap;
        }

        @Override
        public String getDuration() {
            return "";
        }

        public void setBitmap(Bitmap bitmap) {
            this.bitmap = bitmap;
        }
    }
}
