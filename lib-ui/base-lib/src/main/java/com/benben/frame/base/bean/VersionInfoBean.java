package com.benben.frame.base.bean;

import android.util.Log;

import com.blankj.utilcode.util.AppUtils;

import java.io.Serializable;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/5/3
 * Time: 09:37
 * 项目名称：base-demo
 * 类名称：VersionInfoBean
 */
public class VersionInfoBean extends BaseVersionBean implements Serializable {

    /**
     * id : 328827048950984704
     * appType : 0
     * upNotes :
     * upHeSize : 324
     * upUrlType : 0
     * upUrl :
     * versionName : 1.0.3
     * versionCode : 4
     * upType : 1
     * compulsoryUp : 0
     * planUpType : 0
     * planUpTime : null
     * downloadUrl : http://api.zhaiql.com/app/%E5%97%A8%E8%B5%B7%E6%9D%A5_1.0.2_3_release.apk
     * createTime : 2023-11-25 09:21:18
     * remark : null
     */

    private String id;
    private String appType;
    private String upNotes;
    private String upHeSize;
    private String upUrlType;
    private String upUrl;
    private String versionName;
    private int versionCode;
    private String upType;
    private int compulsoryUp;
    private String planUpType;
    private String planUpTime;
    private String downloadUrl;
    private String createTime;
    private String remark;




    private String content;
    private String musted;
    private String name;
    private String type;
    private String url;
    private int version;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getMusted() {
        return musted;
    }

    public void setMusted(String musted) {
        this.musted = musted;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getCompulsoryUp() {
        return compulsoryUp;
    }

    public void setCompulsoryUp(int compulsoryUp) {
        this.compulsoryUp = compulsoryUp;
    }

    @Override
    public String versionContent() {
        return getUpNotes();
    }

    @Override
    public boolean isUpdateVersion() {

        Log.e("ywh","getVersion()---"+getVersion()+"    "+AppUtils.getAppVersionCode());
        return getVersion() > AppUtils.getAppVersionCode();
    }

    @Override
    public boolean isCompulsionVersion() {
        return getCompulsoryUp()==1;
    }

    @Override
    public String versionURL() {
        return getDownloadUrl();
    }

    public String getId() {
        return id == null ? "" : id;
    }

    public void setId(String id) {
        this.id = id == null ? "" : id;
    }

    public String getAppType() {
        return appType == null ? "" : appType;
    }

    public void setAppType(String appType) {
        this.appType = appType == null ? "" : appType;
    }

    public String getUpNotes() {
        return upNotes == null ? "" : upNotes;
    }

    public void setUpNotes(String upNotes) {
        this.upNotes = upNotes == null ? "" : upNotes;
    }

    public String getUpHeSize() {
        return upHeSize == null ? "" : upHeSize;
    }

    public void setUpHeSize(String upHeSize) {
        this.upHeSize = upHeSize == null ? "" : upHeSize;
    }

    public String getUpUrlType() {
        return upUrlType == null ? "" : upUrlType;
    }

    public void setUpUrlType(String upUrlType) {
        this.upUrlType = upUrlType == null ? "" : upUrlType;
    }

    public String getUpUrl() {
        return upUrl == null ? "" : upUrl;
    }

    public void setUpUrl(String upUrl) {
        this.upUrl = upUrl == null ? "" : upUrl;
    }

    public String getVersionName() {
        return versionName == null ? "" : versionName;
    }

    public void setVersionName(String versionName) {
        this.versionName = versionName == null ? "" : versionName;
    }

    public int getVersionCode() {
        return versionCode;
    }

    public void setVersionCode(int versionCode) {
        this.versionCode = versionCode;
    }

    public String getUpType() {
        return upType == null ? "" : upType;
    }

    public void setUpType(String upType) {
        this.upType = upType == null ? "" : upType;
    }



    public String getPlanUpType() {
        return planUpType == null ? "" : planUpType;
    }

    public void setPlanUpType(String planUpType) {
        this.planUpType = planUpType == null ? "" : planUpType;
    }

    public String getPlanUpTime() {
        return planUpTime == null ? "" : planUpTime;
    }

    public void setPlanUpTime(String planUpTime) {
        this.planUpTime = planUpTime == null ? "" : planUpTime;
    }

    public String getDownloadUrl() {
        return downloadUrl == null ? "" : downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl == null ? "" : downloadUrl;
    }

    public String getCreateTime() {
        return createTime == null ? "" : createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? "" : createTime;
    }

    public String getRemark() {
        return remark == null ? "" : remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? "" : remark;
    }
}
