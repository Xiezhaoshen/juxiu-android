package com.benben.frame.user.bean;

import com.google.gson.annotations.SerializedName;

public class PhotoDetailsBean {

    @SerializedName(value = "albumUrl", alternate = {"imgUrl"})

    private String id;
    private String albumUrl;
    private String video;
    private String  videoImg;
    private int  type;//类型 1:图片 2:视频

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getAlbumUrl() {
        return albumUrl;
    }

    public void setAlbumUrl(String albumUrl) {
        this.albumUrl = albumUrl;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video;
    }

    public String getVideoImg() {
        return videoImg;
    }

    public void setVideoImg(String videoImg) {
        this.videoImg = videoImg;
    }
}
