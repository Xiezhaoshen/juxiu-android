package com.benben.room.bean;

import android.graphics.Bitmap;

import com.benben.widget.turntable.TurntableWheelData;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class NewTurntableListBean {

    @SerializedName("id")
    private String id;
    @SerializedName("name")
    private String name;
    @SerializedName("startTime")
    private String startTime;
    @SerializedName("endTime")
    private String endTime;
    @SerializedName("goldNum")
    private String goldNum;
    @SerializedName("isStart")
    private int isStart;
    @SerializedName("turnplateGoldList")
    private List<TurnplateGoldListDTO> turnplateGoldList;
    @SerializedName("turnplateGoodsList")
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

    public String getGoldNum() {
        return goldNum;
    }

    public void setGoldNum(String goldNum) {
        this.goldNum = goldNum;
    }

    public int getIsStart() {
        return isStart;
    }

    public void setIsStart(int isStart) {
        this.isStart = isStart;
    }

    public List<TurnplateGoldListDTO> getTurnplateGoldList() {
        return turnplateGoldList;
    }

    public void setTurnplateGoldList(List<TurnplateGoldListDTO> turnplateGoldList) {
        this.turnplateGoldList = turnplateGoldList;
    }

    public List<TurnplateGoodsListDTO> getTurnplateGoodsList() {
        return turnplateGoodsList;
    }

    public void setTurnplateGoodsList(List<TurnplateGoodsListDTO> turnplateGoodsList) {
        this.turnplateGoodsList = turnplateGoodsList;
    }

    public static class TurnplateGoldListDTO {
        @SerializedName("id")
        private String id;
        @SerializedName("count")
        private String count;
        @SerializedName("goldNum")
        private String goldNum;
        @SerializedName("sort")
        private int sort;
        @SerializedName("createTime")
        private String createTime;
        private boolean isSelect;

        public boolean isSelect() {
            return isSelect;
        }

        public void setSelect(boolean select) {
            isSelect = select;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getCount() {
            return count;
        }

        public void setCount(String count) {
            this.count = count;
        }

        public String getGoldNum() {
            return goldNum;
        }

        public void setGoldNum(String goldNum) {
            this.goldNum = goldNum;
        }

        public int getSort() {
            return sort;
        }

        public void setSort(int sort) {
            this.sort = sort;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }
    }

    public static class TurnplateGoodsListDTO implements TurntableWheelData {
        @SerializedName("id")
        private String id;
        @SerializedName("turnplateId")
        private String turnplateId;
        @SerializedName("name")
        private String name;
        @SerializedName("type")
        private String type;
        @SerializedName("image")
        private String image;
        @SerializedName("sort")
        private String sort;
        @SerializedName("weight")
        private String weight;
        @SerializedName("status")
        private String status;
        @SerializedName("duration")
        private String duration;
        @SerializedName("goodsId")
        private String goodsId;
        @SerializedName("createTime")
        private String createTime;
        @SerializedName("createBy")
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

        public String getSort() {
            return sort;
        }

        public void setSort(String sort) {
            this.sort = sort;
        }

        public String getWeight() {
            return weight;
        }

        public void setWeight(String weight) {
            this.weight = weight;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
        @Override
        public String getDuration() {
            return duration;
        }

        public void setDuration(String duration) {
            this.duration = duration;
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

        public void setBitmap(Bitmap bitmap) {
            this.bitmap = bitmap;
        }
    }
}
