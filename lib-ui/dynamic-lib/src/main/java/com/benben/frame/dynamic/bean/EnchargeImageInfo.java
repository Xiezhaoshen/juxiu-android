package com.benben.frame.dynamic.bean;

import android.graphics.Rect;
import android.os.Parcel;

import androidx.annotation.Nullable;

import com.previewlibrary.enitity.IThumbViewInfo;

public class EnchargeImageInfo implements IThumbViewInfo {

    public String url;

    public String videoUrl;



    @Override
    public String getUrl() {
        return url;
    }

    @Override
    public Rect getBounds() {
        return null;
    }

    @Nullable
    @Override
    public String getVideoUrl() {
        return videoUrl;
    }

    @Override
    public int describeContents() {
        return 0;
    }
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.url);
        dest.writeString(this.videoUrl);
    }

    public void readFromParcel(Parcel source) {
        this.url = source.readString();
        this.videoUrl = source.readString();

    }

    protected EnchargeImageInfo(Parcel in) {
        this.url = in.readString();
        this.videoUrl = in.readString();
    }

    public EnchargeImageInfo() {
    }

    public static final Creator<EnchargeImageInfo> CREATOR = new Creator<EnchargeImageInfo>() {
        @Override
        public EnchargeImageInfo createFromParcel(Parcel source) {
            return new EnchargeImageInfo(source);
        }

        @Override
        public EnchargeImageInfo[] newArray(int size) {
            return new EnchargeImageInfo[size];
        }
    };

}
