package com.tencent.cos;

import android.content.Context;

import androidx.annotation.Nullable;

import com.tencent.cos.xml.CosXmlService;
import com.tencent.cos.xml.CosXmlServiceConfig;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.CompleteMultiUploadRequest;
import com.tencent.cos.xml.model.object.CompleteMultiUploadResult;
import com.tencent.cos.xml.model.object.InitMultipartUploadRequest;
import com.tencent.cos.xml.model.object.InitMultipartUploadResult;
import com.tencent.cos.xml.model.object.UploadPartRequest;
import com.tencent.cos.xml.model.object.UploadPartResult;
import com.tencent.qcloud.core.auth.QCloudCredentialProvider;
import com.tencent.qcloud.core.auth.ShortTimeCredentialProvider;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * author : yzhg
 * 包名: com.luzi.baseframework.activity.main
 * 时间: 2023-03-04 16:42
 * 描述： 分片上传  上传视频的时候可以使用
 */
public class COSMultiTools {

    private CosXmlService cosXmlService;
    /*单片大小*/
    private static final int PART_SIZE = 1024 * 1024; // 单个分片大小

    /*临时文件*/
    private File srcFile;

    private static volatile COSMultiTools instance = null;

    private Map<Integer, String> eTags = new HashMap<>();

    /*分段上传的ID*/
    private String uploadId;

    private COSMultiTools() {
    }


    public static COSMultiTools getInstance() {
        if (instance == null) {
            synchronized (COSMultiTools.class) {
                if (instance == null) {
                    instance = new COSMultiTools();
                }
            }
        }
        return instance;
    }

    /**
     * 初始化oss
     */
    public COSMultiTools initTXCos(Context context, COSBean cosBean) {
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
        } else {
            CosXmlServiceConfig serviceConfig = new CosXmlServiceConfig.Builder().setRegion(COSContents.region).isHttps(true).builder();
            QCloudCredentialProvider myCredentialProvider = new ShortTimeCredentialProvider(COSContents.secretId, COSContents.secretKey, 300);
            cosXmlService = new CosXmlService(context, serviceConfig, myCredentialProvider);
        }
        return this;
    }


    /**
     * 初始化分片上传
     */
    private void initMultiUpload() {
        String bucket = COSContents.bucket;
        String cosPath = getCosNetPath(); //对象在存储桶中的位置标识符，即称对象键
        InitMultipartUploadRequest initMultipartUploadRequest = new InitMultipartUploadRequest(bucket, cosPath);
        cosXmlService.initMultipartUploadAsync(initMultipartUploadRequest, new CosXmlResultListener() {
            @Override
            public void onSuccess(CosXmlRequest request, CosXmlResult result) {
                uploadId = ((InitMultipartUploadResult) result).initMultipartUpload.uploadId;
            }

            @Override
            public void onFail(CosXmlRequest request, CosXmlClientException clientException, CosXmlServiceException serviceException) {
                if (clientException != null) {
                    clientException.printStackTrace();
                } else {
                    serviceException.printStackTrace();
                }
            }
        });
    }

    /**
     * 创建临时文件
     */
    private void createTemporaryFile(String imagePath) {
        try {
            srcFile = new File(imagePath);
            if (!srcFile.exists() && srcFile.createNewFile()) {
                RandomAccessFile raf = new RandomAccessFile(srcFile, "rw");
                raf.setLength(3000000);
                raf.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 分片上传
     */
    private void multiUpload(String imagePath, COSUpLoadListener cosUpLoadListener) {
        //创建临时文件
        createTemporaryFile(imagePath);
        // 分片数量
        int partCount = (int) Math.ceil(srcFile.length() / (double) PART_SIZE);
        for (int i = 1; i < partCount + 1; i++) {
            uploadPart(i, (partCount - 1) * PART_SIZE);
        }
        if (eTags.size() == partCount) {
            //上传完成 合并分片
            completeMultiUpload(cosUpLoadListener);
        } else {
            cosUpLoadListener.uploadFail("上传失败");
        }
    }

    /**
     * 上传分片
     */
    private void uploadPart(int partNumber, int offset) {
        String bucket = COSContents.bucket;
        String cosPath = getCosNetPath(); //对象在存储桶中的位置标识符，即称对象键
        UploadPartRequest uploadPartRequest = new UploadPartRequest(bucket, cosPath, partNumber, srcFile.getPath(), offset, PART_SIZE, uploadId);
        cosXmlService.uploadPartAsync(uploadPartRequest, new CosXmlResultListener() {
            @Override
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult result) {
                String eTag = ((UploadPartResult) result).eTag;
                eTags.put(partNumber, eTag);
            }

            @Override
            public void onFail(CosXmlRequest cosXmlRequest,
                               @Nullable CosXmlClientException clientException,
                               @Nullable CosXmlServiceException serviceException) {
                if (clientException != null) {
                    clientException.printStackTrace();
                } else {
                    serviceException.printStackTrace();
                }
            }
        });
    }

    /**
     * 合成 分片
     */
    private void completeMultiUpload(COSUpLoadListener cosUpLoadListener) {
        String bucket = COSContents.bucket;
        String cosPath = getCosNetPath(); //对象在存储桶中的位置标识符，即称对象键
        CompleteMultiUploadRequest completeMultiUploadRequest = new CompleteMultiUploadRequest(bucket, cosPath, uploadId, eTags);
        cosXmlService.completeMultiUploadAsync(completeMultiUploadRequest,
                new CosXmlResultListener() {
                    @Override
                    public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult result) {
                        CompleteMultiUploadResult completeMultiUploadResult = (CompleteMultiUploadResult) result;
                        String accessUrl = completeMultiUploadResult.accessUrl;
                        List<String> imageList = new ArrayList<>();
                        imageList.add(accessUrl);
                        cosUpLoadListener.uploadSuccess(imageList);
                    }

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


    /**
     * 获取COS文件的名称
     */
    public String getCosNetPath() {
        return COSContents.cosDirectory + "/" + COSContents.cosDirectory + System.currentTimeMillis() + ".png";
    }
}
