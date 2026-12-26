package com.ali.alioss.oss;

import java.util.List;

/**
 * 最终结果回调
 */
public interface OssFinalCallback {

    void onSuccess(List<String> path);

    void onFailure(String objectKey, String errorMsg);
}
