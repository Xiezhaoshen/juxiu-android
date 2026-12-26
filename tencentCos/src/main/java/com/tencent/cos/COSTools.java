package com.tencent.cos;

import android.content.Context;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.Nullable;

import com.tencent.cos.xml.CosXmlService;
import com.tencent.cos.xml.CosXmlServiceConfig;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.transfer.COSXMLUploadTask;
import com.tencent.cos.xml.transfer.TransferConfig;
import com.tencent.cos.xml.transfer.TransferManager;
import com.tencent.qcloud.core.auth.QCloudCredentialProvider;
import com.tencent.qcloud.core.auth.ShortTimeCredentialProvider;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * author : yzhg
 * 包名: com.luzi.baseframework.activity.main
 * 时间: 2023-03-04 16:42
 * 描述： https://cloud.tencent.com/document/product/436/46415
 */
public class COSTools {

    private CosXmlService cosXmlService;

    private static volatile COSTools instance = null;

    private COSTools() {
    }


    public static COSTools getInstance() {
        if (instance == null) {
            synchronized (COSTools.class) {
                if (instance == null) {
                    instance = new COSTools();
                }
            }
        }
        return instance;
    }

    /**
     * 初始化oss
     */
    public COSTools initTXCos(Context context, COSBean cosBean) {
        if (cosXmlService != null) {
            return this;
        }
        if (cosBean != null) {
            // 使用 HTTPS 请求, 默认为 HTTP 请求
            CosXmlServiceConfig serviceConfig = new CosXmlServiceConfig.Builder().setRegion(cosBean.getRegion()).isHttps(true).builder();
            //使用 临时秘钥进行初始化
            MySessionCredentialProvider mySessionCredentialProvider = new MySessionCredentialProvider(cosBean);
            cosXmlService = new CosXmlService(context, serviceConfig, mySessionCredentialProvider);

            COSContents.bucket = cosBean.getBucket();

            COSContents.imageUrl = cosBean.getBackUrl();
        } else {
            CosXmlServiceConfig serviceConfig = new CosXmlServiceConfig.Builder().setRegion(COSContents.region).isHttps(true).builder();
            QCloudCredentialProvider myCredentialProvider = new ShortTimeCredentialProvider(COSContents.secretId, COSContents.secretKey, 300);
            cosXmlService = new CosXmlService(context, serviceConfig, myCredentialProvider);
        }
        return this;
    }


    /**
     * 上传单张资源
     */
    public void uploadCos(String imgPath, COSUpLoadListener cosUpLoadListener) {
        List<String> imgList = new ArrayList<>();
        imgList.add(imgPath);
        moreFileUploadCos(imgList, cosUpLoadListener);
    }

    /**
     * 批量上传
     */
    public void moreFileUploadCos(List<String> imgPathList, COSUpLoadListener cosUpLoadListener) {
        TransferConfig transferConfig = new TransferConfig.Builder().build();
        TransferManager transferManager = new TransferManager(cosXmlService, transferConfig);
        String bucket = COSContents.bucket;
        List<String> imgList = new ArrayList<>();
        for (String imagePath : imgPathList) {
            File file = new File(imagePath);
            String cosPath = getCosNetPath(imagePath);
            String uploadId = null;
            COSXMLUploadTask cosxmlUploadTask = transferManager.upload(bucket, cosPath, file.getAbsolutePath(), uploadId);
            cosxmlUploadTask.setCosXmlResultListener(new CosXmlResultListener() {
                @Override
                public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult result) {
                    COSXMLUploadTask.COSXMLUploadTaskResult uploadResult = (COSXMLUploadTask.COSXMLUploadTaskResult) result;
                    String accessUrl = uploadResult.accessUrl;

                    //获取半路径
                    imgList.add(getCosNetPath2(accessUrl.substring(accessUrl.lastIndexOf("/") + 1)));
                    if (imgList.size() == imgPathList.size()) {
                        //上传成功
                        cosUpLoadListener.uploadSuccess(imgList);
                    } else {
                        cosUpLoadListener.uploadLoading(imgList.size());
                    }
                }

                // 如果您使用 kotlin 语言来调用，请注意回调方法中的异常是可空的，否则不会回调 onFail 方法，即：
                // clientException 的类型为 CosXmlClientException?，serviceException 的类型为 CosXmlServiceException?
                @Override
                public void onFail(CosXmlRequest cosXmlRequest, @Nullable CosXmlClientException clientException, @Nullable CosXmlServiceException serviceException) {
                    cosUpLoadListener.uploadFail("上传失败");
                    if (clientException != null) {
                        clientException.printStackTrace();
                    } else {
                        serviceException.printStackTrace();
                    }
                }
            });
        }
    }

    /**
     * 获取COS文件的名称
     */
    public String getCosNetPath(String imagePath) {
        return COSContents.cosDirectory + "/" + "dougetu_" + System.currentTimeMillis() + imagePath.substring(imagePath.lastIndexOf("."));
    }

    public String getCosNetPath2(String imagePath) {
        return COSContents.imageUrl+COSContents.cosDirectory + "/" + imagePath;
    }
}
