package com.benben.utils;

import android.app.Activity;

import com.benben.dialog.PermissionHintDialog;
import com.benben.utils.permission.PermissionInterceptor;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2021/8/31
 * Time: 10:29
 * 项目名称：BaseFramework
 * 类名称：HuaWeiOssUtils
 */
public class PerUtil {


    private static PerUtil client;

    private PerUtil() {

    }

    public static PerUtil get() {
        if (client == null) {
            synchronized (PerUtil.class) {
                if (client == null) {
                    client = new PerUtil();
                }
            }
        }
        return client;
    }

    static PermissionHintDialog permissionHintDialog = null;

    public static void request(Activity activity, String permission, String title, PermissionCallback callback) {
        if (permissionHintDialog != null && permissionHintDialog.isShowing()) {
            permissionHintDialog.setTitle(title);
        } else {
            permissionHintDialog = new PermissionHintDialog(activity,
                    title);
            permissionHintDialog.show();
        }
        XXPermissions.with(activity)
                .permission(permission)
                .interceptor(new PermissionInterceptor())
//                .unchecked()
                .request(new OnPermissionCallback() {
                    @Override
                    public void onGranted(List<String> permissions, boolean all) {
                        permissionHintDialog.dismiss();
                        if (permissions == null) return;

                        if (!all) return;

                        callback.onGranted();
                    }

                    @Override
                    public void onDenied(List<String> permissions, boolean never) {
                        permissionHintDialog.dismiss();
                        callback.onDenied();
                    }
                });
    }

    public static void request(Activity activity, String title, PermissionCallback callback, String... permissions) {
        if (permissionHintDialog != null && permissionHintDialog.isShowing()) {
            permissionHintDialog.setTitle(title);
        } else {
            permissionHintDialog = new PermissionHintDialog(activity,
                    title);
            permissionHintDialog.show();
        }
        XXPermissions.with(activity)
                .permission(permissions)
                .interceptor(new PermissionInterceptor())
                .request(new OnPermissionCallback() {
                    @Override
                    public void onGranted(List<String> permissions, boolean all) {
                        permissionHintDialog.dismiss();
                        if (permissions == null) return;

                        if (!all) return;

                        callback.onGranted();
                    }

                    @Override
                    public void onDenied(List<String> permissions, boolean never) {
                        permissionHintDialog.dismiss();
                        callback.onDenied();
                    }
                });
    }

    public interface PermissionCallback {

        void onGranted();

        void onDenied();
    }
}
