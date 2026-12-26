package com.benben.room.bean;

import android.net.Uri;

import com.blankj.utilcode.util.ObjectUtils;

public class LocationMusicBean {
    private String coverPath; // 专辑封面
    private long duration;     // 时长（毫秒）
    private String fileName;   // 文件名
    private String filePath;
    private long id;
    private String singer;
    private Uri musicUri;
    private String localPath;
    private String localName;
    private String localCoverPath;

    public String getLocalName() {
        return localName;
    }

    public void setLocalName(String localName) {
        this.localName = localName;
    }

    public String getLocalCoverPath() {
        return localCoverPath;
    }

    public void setLocalCoverPath(String localCoverPath) {
        this.localCoverPath = localCoverPath;
    }

    public String getLocalPath() {
        return localPath;
    }

    public void setLocalPath(String localPath) {
        this.localPath = localPath;
    }

    public Uri getMusicUri() {
        return musicUri;
    }

    public void setMusicUri(Uri musicUri) {
        this.musicUri = musicUri;
    }

    public String getSinger() {
        return ObjectUtils.isEmpty(singer) ? "" : singer;
    }

    public void setSinger(String singer) {
        this.singer = singer;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCoverPath() {
        return ObjectUtils.isEmpty(coverPath) ? "" : coverPath;
    }

    public void setCoverPath(String coverPath) {
        this.coverPath = coverPath;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public String getFileName() {
        return ObjectUtils.isEmpty(fileName) ? "" : fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    public String getFormattedRemainingTime() {
        if (duration <= 0) {
            return "00:00";
        }
        long totalSeconds = duration / 1000;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
