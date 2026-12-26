package com.ali.alioss.oss;


import android.text.TextUtils;

import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.TimeUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Author : Symbol
 * Date: 2021/7/9
 * Description: 生成路径
 */
public class OssPathUtils {

    /**
     * 生成外网可以访问的文件地址
     *
     * @param ossPathName 上传到OSS 的bucketName
     * @return 外网可以访问的文件地址
     */
    public static String getResultFileUrl(String ossPathName) {
        String net = "https://";
        String point = AliOssConstants.ALI_OSS_NO_HTTP_END_POINT.substring(net.length(),
                AliOssConstants.ALI_OSS_NO_HTTP_END_POINT.length());
        String builder = "https://" +
                AliOssConstants.ALI_OSS_BUCKET_NAME +
                "." +
                point +
                File.separator +
                ossPathName;
        return builder;
    }


    /**
     * 生成上传到阿里云的bucketName
     *
     * @param fileName 本地文件名带有有后缀，如aa.png
     * @return 上传到阿里云的bucketName
     */
    public static String createOssPath(String fileName) {
        SimpleDateFormat format = new SimpleDateFormat("yyyyMM");
        String time1 = format.format(new Date());
        SimpleDateFormat format2 = new SimpleDateFormat("yyyyMMdd");
        String time2 = format2.format(new Date());
        String userID  = "";


        String path = "android" + ("/" + time1 + "/" + time2 +
                File.separator + TimeUtils.getNowMills()+"."+fileName);
        return path;
    }

    /**
     * 获取文件名
     *
     * @param path 文件路径名
     * @return 返回  文件名带后缀   xx.png
     */
    public static String getFileNameByPath(String path) {
        if (TextUtils.isEmpty(path)) {
            return "";
        }
        return FileUtils.getFileExtension(path);
    }


}

