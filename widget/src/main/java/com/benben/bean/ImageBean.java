package com.benben.bean;

import android.os.Parcel;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/28
 * Time: 15:18
 * 项目名称：base-demo
 * 类名称：ImageBean
 */
public class ImageBean extends ImageBaseBean {
    String url;

    public ImageBean(String url) {
        this.url = url;
    }

    public void setUrl(String url) {
        this.url = url == null ? "" : url;
    }

    @Override
    public String imageUrl() {
        return url;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.url);
    }

    public void readFromParcel(Parcel source) {
        this.url = source.readString();
    }

    public ImageBean() {
    }

    protected ImageBean(Parcel in) {
        this.url = in.readString();
    }

    public static final Creator<ImageBean> CREATOR = new Creator<ImageBean>() {
        @Override
        public ImageBean createFromParcel(Parcel source) {
            return new ImageBean(source);
        }

        @Override
        public ImageBean[] newArray(int size) {
            return new ImageBean[size];
        }
    };

}
