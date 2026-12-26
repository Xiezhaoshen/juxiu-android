package com.tencent.cos;

import com.tencent.qcloud.core.auth.BasicLifecycleCredentialProvider;
import com.tencent.qcloud.core.auth.QCloudLifecycleCredentials;
import com.tencent.qcloud.core.auth.SessionQCloudCredentials;
import com.tencent.qcloud.core.common.QCloudClientException;

/**
 * author : yzhg
 * 包名: com.luzi.baseframework.activity.main.cos
 * 时间: 2023-03-04 17:31
 * 描述：
 */
public class MySessionCredentialProvider extends BasicLifecycleCredentialProvider {

    private final COSBean cosBean;

    public MySessionCredentialProvider(COSBean cosBean) {
        this.cosBean = cosBean;
    }

    @Override
    protected QCloudLifecycleCredentials fetchNewCredentials() throws QCloudClientException {
        return new SessionQCloudCredentials(cosBean.getTmpSecretId(), cosBean.getTmpSecretKey(), cosBean.getSessionToken(), cosBean.getStartTime(), cosBean.getExpiredTime());
    }
}

