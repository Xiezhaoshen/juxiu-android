package com.benben.room.bean;

public class RelationshipBean {
    /**
     * {
     *                                          			"createTime":"2024-03-20 10:16:49",
     *                                          			"endTime":null,
     *                                          			"id":"1",
     *                                          			"image":"https://xgxq.oss-cn-beijing.aliyuncs.com/default/%E8%A3%85%E9%A5%B0.png",
     *                                          			"name":"朋友",
     *                                          			"sort":1,
     *                                          			"surplusDays":0,
     *                                          			"type":1
     *                                          		                                                }
     */

    private String createTime;
    private String endTime;
    private String id;
    private String image;
    private String name;
    private int sort;
    private int surplusDays;
    private int type;
    private boolean isSelect;

    private String day;

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public int getSurplusDays() {
        return surplusDays;
    }

    public void setSurplusDays(int surplusDays) {
        this.surplusDays = surplusDays;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }
}
