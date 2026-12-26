package com.benben.utils;

import android.Manifest;
import android.app.Activity;
import android.content.Context;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;

import com.benben.dialog.CommonDialog;
import com.benben.picture.selectgvimage.picture.PictureSelectorTools;
import com.benben.widget.R;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.SPUtils;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;

import java.util.List;

/**
 * Created by lenovo on 2018/5/10.
 */

public class PermissionToolUtils {
    public static String[] PERMISSION_LOCATION    = {
            //                        , Manifest.permission.WRITE_EXTERNAL_STORAGE
            //                        , Manifest.permission.RECORD_AUDIO
            //             Manifest.permission.READ_EXTERNAL_STORAGE,
             Manifest.permission.ACCESS_COARSE_LOCATION
            , Manifest.permission.ACCESS_FINE_LOCATION
    };
    public static String[] PERMISSION_PICTURE     = {Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.READ_MEDIA_AUDIO, Manifest.permission.READ_MEDIA_VIDEO,
            Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED};
    public static String[] PERMISSION_CAMERA      = {Manifest.permission.CAMERA};
    public static String[] PERMISSION_VIDEO       = PERMISSION_PICTURE;
    public static String[] PERMISSION_IMAGE_VIDEO = PERMISSION_PICTURE;
    public static String[] PERMISSION_IMAGE       = PERMISSION_PICTURE;
    public static String[] PERMISSION_AUDIO       = PERMISSION_PICTURE;
    public static String[] PERMISSION_IMAGE_AUDIO = PERMISSION_PICTURE;


    /**
     * 内部类实现单例模式
     * 延迟加载，减少内存开销
     *
     * @author xuzhaohu
     */
    private static class SingletonHolder {
        private static PermissionToolUtils instance = new PermissionToolUtils();
    }

    /**
     * 是否打开图片权限
     *
     * @param context
     * @return
     */
    public static boolean isRequestPictureImage(Context context) {
        return XXPermissions.isGranted(context, PERMISSION_IMAGE);
    }

    /**
     * 是否打开权限
     *
     * @param context
     * @return
     */
    public static boolean isGranted(Context context, @NonNull String... permissions) {
        return XXPermissions.isGranted(context, permissions);
    }

    /**
     * 是否打开视频权限
     *
     * @param context
     * @return
     */
    public static boolean isRequestPictureVideo(Context context) {
        return XXPermissions.isGranted(context, PERMISSION_VIDEO);
    }

    /**
     * 是否打开图片视频
     *
     * @param context
     * @return
     */
    public static boolean isRequestPictureImageAndVideo(Context context) {
        return XXPermissions.isGranted(context, PERMISSION_IMAGE_AUDIO);
    }

    /**
     * 是否打开相机权限
     *
     * @param context
     * @return
     */
    public static boolean isRequestCAMERA(Context context) {
        return XXPermissions.isGranted(context, PERMISSION_CAMERA);
    }

    /**
     * 是否打开定位
     *
     * @param context
     * @return
     */
    public static boolean isRequestLocation(Context context) {
        return XXPermissions.isGranted(context, PERMISSION_LOCATION);
    }


    /**
     * 私有的构造函数
     */
    private PermissionToolUtils() {
    }

    public static PermissionToolUtils getInstance() {
        return SingletonHolder.instance;
    }

    public interface IPermissionsCallBck {
        void permissionsCallback(boolean isSuccess);
    }

    public void requestCamera(Context context, OnPermissionCallback permissionsCallBck) {
        if (isOpenCamera()) {
            requestPermission(context, permissionsCallBck, PERMISSION_CAMERA);
            return;
        }
        AppDialogUtils.selectorPictureAccredit(context, context.getResources().getString(R.string.title_camera_alarm)
                , context.getResources().getString(R.string.selector_camera_alarm),
                new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        requestPermission(context, permissionsCallBck, PERMISSION_CAMERA);

                    }
                });
    }

    /**
     * 位置权限请求
     *
     * @param context
     * @param permissionsCallBck
     */
    public void requestLocation(Context context, OnPermissionListener permissionsCallBck) {
        if (isOpenLocation()) {
            requestLocationLogic(context, permissionsCallBck);
            return;
        }
        showOpenLocationGuide(context, () -> requestLocationLogic(context, permissionsCallBck));
    }

    /**
     * 位置权限请求
     *
     * @param context
     * @param permissionsCallBck
     */
    public void requestLocation(Context context, OnPermissionListener permissionsCallBck, boolean isHome) {
        if (isOpenLocation()) {
            requestLocationLogic(context, permissionsCallBck);
            return;
        }

        if (isHome) {
            requestLocationLogic(context, permissionsCallBck);
            return;
        }
        showOpenLocationGuide(context, () -> requestLocationLogic(context, permissionsCallBck));
    }

    /**
     * 系统"位置信息"未开启时的引导。
     * 点确定直接跳到系统定位设置页，用户开启后返回即可正常定位；
     * 同时把本地缓存标记为需重新检测，避免旧值继续误导。
     */
    private void showOpenLocationGuide(Context context, Runnable onRetry) {
        putOpenLocation(false);
        AppDialogUtils.selectorPictureAccredit(context,
                context.getResources().getString(R.string.title_Location_alarm),
                context.getResources().getString(R.string.selector_location_alarm),
                new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {
                    }

                    @Override
                    public void rightOnClick() {
                        // 跳转到系统定位设置，而不是原地重试（原地重试必然还是关的）
                        try {
                            android.content.Intent intent = new android.content.Intent(
                                    android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                            intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
                            context.startActivity(intent);
                        } catch (Exception e) {
                            com.blankj.utilcode.util.ToastUtils.showShort("请到系统设置中开启定位服务");
                        }
                        if (onRetry != null) {
                            onRetry.run();
                        }
                    }
                });
    }

    private void requestLocationLogic(Context context, OnPermissionListener permissionsCallBck) {
        requestPermission(context, new OnPermissionCallback() {
            @Override
            public void onGranted(@NonNull List<String> permissions, boolean allGranted) {
                if (permissionsCallBck != null) {
                    permissionsCallBck.onGranted(permissions, allGranted);
                }
                putOpenLocation(allGranted);
            }

            @Override
            public void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
                OnPermissionCallback.super.onDenied(permissions, doNotAskAgain);
                if (permissionsCallBck != null) {
                    permissionsCallBck.onDenied(permissions, doNotAskAgain);
                }
            }
        }, PERMISSION_LOCATION);
    }


    public void requestPicture(Context context, int type, OnPermissionCallback permissionsCallBck) {
        String[] permission = PERMISSION_IMAGE_VIDEO;
        switch (type) {
            case SelectMimeType.TYPE_VIDEO:
                permission = PERMISSION_VIDEO;
                break;
            case SelectMimeType.TYPE_IMAGE:
                permission = PERMISSION_IMAGE;
                break;
            case SelectMimeType.TYPE_ALL:
                permission = PERMISSION_IMAGE_VIDEO;
                break;
            case SelectMimeType.TYPE_AUDIO:
                permission = PERMISSION_AUDIO;
                break;
        }

        if (isOpenPicture()) {
            requestPermission(context, permissionsCallBck, permission);
            return;
        }
        String[] finalPermission = permission;
        AppDialogUtils.selectorPictureAccredit(context, context.getResources().getString(R.string.title_storage_alarm)
                , context.getResources().getString(R.string.selecor_pickture_alarm), new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {
                        requestPermission(context, permissionsCallBck, finalPermission);

                    }
                });
    }

    ;

    public boolean isOpenPicture() {
        return SPUtils.getInstance("Permission").getBoolean("isPictureOpen");
    }

    public void putOpenPicture(boolean isOpen) {
        SPUtils.getInstance("Permission").put("isPictureOpen", isOpen);
    }

    private boolean isOpenCamera() {
        return SPUtils.getInstance("Permission").getBoolean("isCameraOpen");
    }

    public void putOpenCamera(boolean isOpen) {
        SPUtils.getInstance("Permission").put("isCameraOpen", isOpen);
    }

    /**
     * 定位服务是否可用。
     * <p>
     * 原来只读本地 SP 缓存，只要曾经授权过就永远返回 true，
     * 导致用户在系统里关掉"位置信息"后，App 仍然跳过引导直接定位，
     * 高德 SDK 报错后只弹一句"定位失败，请检查定位权限"，与真实原因不符。
     * 这里改为直接查询系统的定位开关状态。
     */
    public boolean isOpenLocation() {
        Context context = ActivityUtils.getTopActivity();
        if (context != null) {
            try {
                android.location.LocationManager lm =
                        (android.location.LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
                if (lm != null) {
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
                        return lm.isLocationEnabled();
                    }
                    // 旧版本：看 GPS 或网络定位任一可用
                    return lm.isProviderEnabled(android.location.LocationManager.GPS_PROVIDER)
                            || lm.isProviderEnabled(android.location.LocationManager.NETWORK_PROVIDER);
                }
            } catch (Exception ignored) {
            }
        }
        // 取不到系统状态时退回本地缓存
        return SPUtils.getInstance("Permission").getBoolean("isLocationOpen");
    }

    public void putOpenLocation(boolean isOpen) {
        SPUtils.getInstance("Permission").put("isLocationOpen", isOpen);
    }

    public void requestPermission(Context activity, OnPermissionCallback permissionsCallBck, String... permissions) {
        XXPermissions.with(activity)
                .permission(permissions)
                .request(permissionsCallBck);
    }

    public interface OnPermissionListener {
        /**
         * 有权限被同意授予时回调
         *
         * @param permissions 请求成功的权限组
         * @param allGranted  是否全部授予了
         */
        void onGranted(@NonNull List<String> permissions, boolean allGranted);

        /**
         * 有权限被拒绝授予时回调
         *
         * @param permissions   请求失败的权限组
         * @param doNotAskAgain 是否勾选了不再询问选项
         */
        default void onDenied(@NonNull List<String> permissions, boolean doNotAskAgain) {
        }
    }
}
