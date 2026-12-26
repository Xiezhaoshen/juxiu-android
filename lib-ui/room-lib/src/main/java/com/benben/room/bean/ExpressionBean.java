package com.benben.room.bean;

public class ExpressionBean {
    /**
     * {
     *  "createTime":"2024-05-13 11:18:43",
     *  "id":"1789857777691045889",
     *  "image":"https://xgxq.oss-cn-beijing.aliyuncs.com//2024/05/1242427382548271104.jpg",
     *  "name":"骰子",
     *  "sort":4
     *                                          			                                                    }
     */

    private String createTime;
    private String id;
    private String image;
    private String name;
    private int sort;

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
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
}
