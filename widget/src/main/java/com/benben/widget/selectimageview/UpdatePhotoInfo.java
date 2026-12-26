package com.benben.widget.selectimageview;

import android.graphics.Rect;
import android.os.Parcel;
import android.text.TextUtils;

import androidx.annotation.Nullable;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.picture.selectgvimage.MediaFile;
import com.previewlibrary.enitity.IThumbViewInfo;

/**
 * Created by lenovo on 2017/3/25.
 */

public class UpdatePhotoInfo implements IThumbViewInfo {

    //网络地址
    public String netPath = "";
    //本地地址
    public String localPath = "";

    public String videoNetPath = "";
    //是否压缩过
    public boolean isCompress;
    //kb为单位
    public int photoSize;
    public int videoTime;
    private Rect mBounds; // 记录坐标
    public boolean isOld;//是否是上一个页面带过来
    public long time;
    boolean isAdd;
    public boolean isNet;
    public String netId;

    public UpdatePhotoInfo(boolean isAdd) {
        this.isAdd = isAdd;
    }

    public String getNetId() {
        return netId;
    }

    public void setNetId(String netId) {
        this.netId = netId;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setVideoPath(String videoPath, boolean isNetVideo) {
        if (!isNetVideo) this.localPath = videoPath == null ? "" : videoPath;
        else this.videoNetPath = videoPath == null ? "" : videoPath;
        ;
    }

    public String getNetPath() {
        return !TextUtils.isEmpty(videoNetPath) ? videoNetPath : netPath;
    }


    public UpdatePhotoInfo(String localPath) {
        this.localPath = localPath;
    }

    public UpdatePhotoInfo(String localPath, boolean isNet) {
        this.isNet = isNet;
        if (isNet) this.netPath = localPath;
        else this.localPath = localPath;
    }

    public UpdatePhotoInfo(String localPath, boolean isNet, String id) {
        this.isNet = isNet;
        this.netId = id;
        if (isNet) this.netPath = localPath;
        else this.localPath = localPath;
    }

    public UpdatePhotoInfo() {

    }

    @Override
    public String getUrl() {
        return getPhotoUrl();
    }

    private String getPhotoUrl() {
        if (!TextUtils.isEmpty(netPath)) {
            return ImageLoader.getOSSURL(netPath);
        }
        String url = !TextUtils.isEmpty(localPath) ? localPath : ImageLoader.getOSSURL(netPath);
        url = MediaFile.isImageFileType(url) ? url : "";
        return url;
    }

    @Override
    public Rect getBounds() {
        return mBounds;
    }

    @Nullable
    @Override
    public String getVideoUrl() {
        return getVideo();
    }

    private String getVideo() {
        if (!TextUtils.isEmpty(videoNetPath)) {
            return ImageLoader.getOSSURL(videoNetPath);
        }
        String url = TextUtils.isEmpty(videoNetPath) ? localPath : ImageLoader.getOSSURL(videoNetPath);
        url = MediaFile.isImageFileType(url) ? "" : url;
        return url;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.netPath);
        dest.writeString(this.localPath);
        dest.writeString(this.videoNetPath);
        dest.writeByte(this.isCompress ? (byte) 1 : (byte) 0);
        dest.writeInt(this.photoSize);
        dest.writeParcelable(this.mBounds, flags);
        dest.writeByte(this.isOld ? (byte) 1 : (byte) 0);
        dest.writeLong(this.time);
    }

    public void readFromParcel(Parcel source) {
        this.netPath = source.readString();
        this.localPath = source.readString();
        this.videoNetPath = source.readString();
        this.isCompress = source.readByte() != 0;
        this.photoSize = source.readInt();
        this.mBounds = source.readParcelable(Rect.class.getClassLoader());
        this.isOld = source.readByte() != 0;
        this.time = source.readLong();
    }

    protected UpdatePhotoInfo(Parcel in) {
        this.netPath = in.readString();
        this.localPath = in.readString();
        this.videoNetPath = in.readString();
        this.isCompress = in.readByte() != 0;
        this.photoSize = in.readInt();
        this.mBounds = in.readParcelable(Rect.class.getClassLoader());
        this.isOld = in.readByte() != 0;
        this.time = in.readLong();
    }

    public static final Creator<UpdatePhotoInfo> CREATOR = new Creator<UpdatePhotoInfo>() {
        @Override
        public UpdatePhotoInfo createFromParcel(Parcel source) {
            return new UpdatePhotoInfo(source);
        }

        @Override
        public UpdatePhotoInfo[] newArray(int size) {
            return new UpdatePhotoInfo[size];
        }
    };
}
