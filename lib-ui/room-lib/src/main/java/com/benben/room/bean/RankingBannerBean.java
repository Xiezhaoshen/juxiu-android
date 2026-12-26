package com.benben.room.bean;

public class RankingBannerBean {
    private int imageUrl;
    private String title;
    private int id;


    public RankingBannerBean(int imageUrl, String title, int id) {
        this.imageUrl = imageUrl;
        this.title = title;
        this.id = id;
    }


    public int getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(int imageUrl) {
        this.imageUrl = imageUrl;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
