package com.tencent.qcloud.tuikit.tuichat.bean;

import com.opensource.svgaplayer.SVGAImageView;

public class SvgaGiftBean {

    private String url;
    private SVGAImageView image;

    public SvgaGiftBean(String url, SVGAImageView image) {
        this.url = url;
        this.image = image;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public SVGAImageView getImage() {
        return image;
    }

    public void setImage(SVGAImageView image) {
        this.image = image;
    }
}