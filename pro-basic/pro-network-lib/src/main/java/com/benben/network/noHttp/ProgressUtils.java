package com.benben.network.noHttp;

import android.app.Activity;

import com.blankj.utilcode.util.ObjectUtils;


/**
 * Created by zhf on 2018/10/31.
 */

public class ProgressUtils {

    private static Activity activity;
    private static LoadingDialog2 loadingDialog;

    public static void showDialog(Activity activity, String message) {

        ProgressUtils.activity = activity;
        if (activity == null) {
            return;
        }
        try {
            if (loadingDialog != null) {
                loadingDialog.dismiss();
                loadingDialog = null;
            }
            if (loadingDialog == null) {
                loadingDialog = new LoadingDialog2(activity);
            }
            if (ObjectUtils.isEmpty(message)) {
                message = "加载数据中...";
            }
            loadingDialog.setMessage(message);
            loadingDialog.show();
        } catch (Exception e) {

        }

    }

    public static void dissDialog() {
        if (loadingDialog != null) {
            loadingDialog.dismiss();
            loadingDialog = null;
        }
    }


}


