package com.tencent.cos;

import java.util.List;

/**
 * author : yzhg
 * 包名: com.luzi.baseframework.activity.main.cos
 * 时间: 2023-03-06 08:54
 * 描述：
 */
public interface COSUpLoadListener {

    /**
     * 上传文件成功
     *
     * @param netPath 网络图片
     */
    void uploadSuccess(List<String> netPath);

    /**
     * 上传中
     */
    default void uploadLoading(int currentIndex) {
    }

    /**
     * 上传失败
     */
    default void uploadFail(String failMessage) {
    }
}
