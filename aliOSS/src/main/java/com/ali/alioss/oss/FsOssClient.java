package com.ali.alioss.oss;

import android.content.Context;
import android.text.TextUtils;

import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.OSS;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSPlainTextAKSKCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.blankj.utilcode.util.ToastUtils;

import java.util.ArrayList;
import java.util.List;


/**
 * OOS 上传工具类
 */
public class FsOssClient {
    private static FsOssClient client;

    //OSS的上传下载
    private OssService mService;
    private Context context;
    private FsOssClient() {
//        initOSS(AliOssConstants.ALI_OSS_END_POINT,
//                AliOssConstants.ALI_OSS_BUCKET_NAME);
    }

    public static FsOssClient get() {
        if (client == null) {
            synchronized (FsOssClient.class) {
                if (client == null) {
                    client = new FsOssClient();
                }
            }
        }
        return client;
    }

    public void initOSS(Context context,String keyId, String keySecrete, String endpoint, String bucket, String token) {
        this.context = context;
        AliOssConstants.ALI_OSS_ACCESS_KEY_ID = keyId;
        AliOssConstants.ALI_OSS_ACCESS_KEY_SECRET = keySecrete;
        AliOssConstants.ALI_OSS_BUCKET_NAME = bucket;
//        AliOssConstants.ALI_OSS_SERVER_URL = AppConfig.OOS_CONFIG;
        AliOssConstants.ALI_OSS_END_POINT = endpoint;

        AliOssConstants.ALI_OSS_NO_HTTP_END_POINT = endpoint;
//        移动端是不安全环境，不建议直接使用阿里云主账号ak，sk的方式。建议使用STS方式。具体参
//        https://help.aliyun.com/document_detail/31920.html
//        注意：SDK 提供的 PlainTextAKSKCredentialProvider 只建议在测试环境或者用户可以保证阿里云主账号AK，SK安全的前提下使用。具体使用如下
//        主账户使用方式
//        String AK = "******";
//        String SK = "******";
//        credentialProvider = new PlainTextAKSKCredentialProvider(AK,SK)
//        以下是使用STS Sever方式。
//        如果用STS鉴权模式，推荐使用OSSAuthCredentialProvider方式直接访问鉴权应用服务器，token过期后可以自动更新。
//        详见：https://help.aliyun.com/document_detail/31920.html
//        OSSClient的生命周期和应用程序的生命周期保持一致即可。在应用程序启动时创建一个ossClient，在应用程序结束时销毁即可。


        OSSCredentialProvider credentialProvider = null;
        //使用的 KYE,和secreate 的签名方式，不需要token，也不需要配置tst
//        if (!TextUtils.isEmpty(AliOssConstants.ALI_OSS_SERVER_URL)) {
//            credentialProvider = new OSSPlainTextAKSKCredentialProvider(AliOssConstants.ALI_OSS_ACCESS_KEY_ID,
//                    AliOssConstants.ALI_OSS_ACCESS_KEY_SECRET);
//        }else{// 使用 STS Serve的方式
//            credentialProvider =new OSSAuthCredentialsProvider(AliOssConstants.ALI_OSS_SERVER_URL);
//        }
//        这种方式不会刷新token
        credentialProvider = new OSSStsTokenCredentialProvider(AliOssConstants.ALI_OSS_ACCESS_KEY_ID,
                AliOssConstants.ALI_OSS_ACCESS_KEY_SECRET,
                token);
//        credentialProvider =  new OSSPlainTextAKSKCredentialProvider(AliOssConstants.ALI_OSS_ACCESS_KEY_ID,
//                AliOssConstants.ALI_OSS_ACCESS_KEY_SECRET);
        ClientConfiguration conf = new ClientConfiguration();
        conf.setConnectionTimeout(15 * 1000); // 连接超时，默认15秒
        conf.setSocketTimeout(15 * 1000); // socket超时，默认15秒
        conf.setMaxConcurrentRequest(5); // 最大并发请求书，默认5个
        conf.setMaxErrorRetry(2); // 失败后最大重试次数，默认2次
        OSS oss = new OSSClient(context,endpoint, credentialProvider, conf);
        mService = new OssService(oss, bucket);
    }


    private void initOSS(Context context,String endpoint, String bucket) {

//        移动端是不安全环境，不建议直接使用阿里云主账号ak，sk的方式。建议使用STS方式。具体参
//        https://help.aliyun.com/document_detail/31920.html
//        注意：SDK 提供的 PlainTextAKSKCredentialProvider 只建议在测试环境或者用户可以保证阿里云主账号AK，SK安全的前提下使用。具体使用如下
//        主账户使用方式
//        String AK = "******";
//        String SK = "******";
//        credentialProvider = new PlainTextAKSKCredentialProvider(AK,SK)
//        以下是使用STS Sever方式。
//        如果用STS鉴权模式，推荐使用OSSAuthCredentialProvider方式直接访问鉴权应用服务器，token过期后可以自动更新。
//        详见：https://help.aliyun.com/document_detail/31920.html
//        OSSClient的生命周期和应用程序的生命周期保持一致即可。在应用程序启动时创建一个ossClient，在应用程序结束时销毁即可。


        OSSPlainTextAKSKCredentialProvider credentialProvider = null;
        //使用的 KYE,和secreate 的签名方式，不需要token，也不需要配置tst

            credentialProvider = new OSSPlainTextAKSKCredentialProvider(AliOssConstants.ALI_OSS_ACCESS_KEY_ID,
                    AliOssConstants.ALI_OSS_ACCESS_KEY_SECRET);


        ClientConfiguration conf = new ClientConfiguration();
        conf.setConnectionTimeout(15 * 1000); // 连接超时，默认15秒
        conf.setSocketTimeout(15 * 1000); // socket超时，默认15秒
        conf.setMaxConcurrentRequest(5); // 最大并发请求书，默认5个
        conf.setMaxErrorRetry(2); // 失败后最大重试次数，默认2次
        OSS oss = new OSSClient(context, endpoint, credentialProvider, conf);
        OSSLog.enableLog();
        mService = new OssService(oss, bucket);
    }


    /**
     * 上传文件使用路径
     * path 文件路径
     */
    public void upLoadFileAsyncByPath(String path,
                                      ProgressCallback progressCallback,
                                      OssFinalCallback callback) {
        try {
            if (TextUtils.isEmpty(path)) {
                throw new Exception("path isn't be null or  empty");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        String ossPath = OssPathUtils.createOssPath(OssPathUtils.getFileNameByPath(path));


        try {
            mService.asyncObjectPut(ossPath, path, progressCallback, callback);
        } catch (NullPointerException e) {
            ToastUtils.showShort("上传失败");
        }

    }

    /**
     * 上传多个文件
     * 如果全部失败才会回调失败
     */
    public void upLoadMultiFileAsyncByPath(List<String> localPaths,
                                           OssFinalCallback callback) {
        List<String> resultPaths = new ArrayList<>();
        try {

            mService.asyncPutImages(localPaths, resultPaths, callback);

        } catch (Exception e) {
            ToastUtils.showShort("上传失败");
        }
    }

    public void downloadFile(String url, String fileName, ProgressCallback progressCallback,
                             Callback<GetObjectRequest, GetObjectResult> callback) {
        try {
            if (TextUtils.isEmpty(url)) {
                throw new Exception("path isn't be null or  empty");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        mService.asyncGetObject(url, fileName, progressCallback, callback);
    }
}
