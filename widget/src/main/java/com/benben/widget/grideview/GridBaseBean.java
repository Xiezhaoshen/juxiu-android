package com.benben.widget.grideview;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/3/18
 * Time: 10:37
 * 项目名称：PackMyHome
 * 类名称：GridBaseBean
 */
public  class GridBaseBean {
    private String content;//显示的内容
    private String id;
    private int number;
    //是否展示我的模块上的小红点
    private boolean isTips;
    private int imageID;//图片id

    public GridBaseBean( int imageID,String content) {
        this.content = content;
        this.imageID = imageID;
    }

    public int getImageID() {
        return imageID;
    }

    public void setImageID(int imageID) {
        this.imageID = imageID;
    }

    public String getContent() {
        return content == null ? "" : content;
    }

    public void setContent(String content) {
        this.content = content == null ? "" : content;
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public boolean isTips() {
        return isTips;
    }

    public void setTips(boolean tips) {
        isTips = tips;
    }

}
