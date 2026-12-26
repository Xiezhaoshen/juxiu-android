package com.benben.frame.base.exception;

import android.text.TextUtils;

import com.blankj.utilcode.util.ToastUtils;

/**
 * author : yzhg
 * 包名: com.benben.frame.base.exception
 * 时间: 2024-01-24 11:02
 * 描述：
 */
public class LaunchToastException extends RuntimeException {

    public LaunchToastException(String message) {
        super(message);
        if (!TextUtils.isEmpty(message)) {
            ToastUtils.showLong(message);
        }
    }

    public LaunchToastException(String message, boolean isShowLong) {
        super(message);
        if (!TextUtils.isEmpty(message)) {
            if (isShowLong) {
                ToastUtils.showLong(message);
            } else {
                ToastUtils.showShort(message);
            }
        }
    }
}
