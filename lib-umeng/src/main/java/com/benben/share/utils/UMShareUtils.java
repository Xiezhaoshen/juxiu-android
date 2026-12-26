package com.benben.share.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;

import com.benben.share.Constants;
import com.benben.share.R;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.UMShareConfig;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMMin;
import com.umeng.socialize.media.UMWeb;

import java.util.Map;

/**
 * @Author : Ben
 * @Time : On 2021/7/21 17:11
 * @Description : UMShareUtils
 */
public class UMShareUtils {
    /**
     * 友盟微信登录授权回调
     */
    private UMAuthListener authListener = new UMAuthListener() {
        /**
         * @desc 授权开始的回调
         * @param platform 平台名称
         */
        @Override
        public void onStart(SHARE_MEDIA platform) {
        }

        /**
         * @desc 授权成功的回调
         * @param platform 平台名称
         * @param action 行为序号，开发者用不上
         * @param data 用户资料返回
         */
        @Override
        public void onComplete(SHARE_MEDIA platform, int action, Map<String, String> data) {
            if (data != null && data.size() > 0) {

            }
            switch (platform) {
                case QQ://qq登录
                case WEIXIN://微信登录
                    if (umLoginListener != null) {
                        String openid = data.get("openid");
                        umLoginListener.loginWXSuccess(openid);
                    }
                    break;
            }
        }

        /**
         * @desc 授权失败的回调
         * @param platform 平台名称
         * @param action 行为序号，开发者用不上
         * @param t 错误原因
         */
        @Override
        public void onError(SHARE_MEDIA platform, int action, Throwable t) {
            ToastUtils.showShort(activity.getResources().getString(R.string.longin_fail));
            LogUtils.e("登录失败", t.getMessage());
            if (umLoginListener != null) {
                umLoginListener.loginFail();
            }
        }

        /**
         * @desc 授权取消的回调
         * @param platform 平台名称
         * @param action 行为序号，开发者用不上
         */
        @Override
        public void onCancel(SHARE_MEDIA platform, int action) {
            ToastUtils.showShort(activity.getResources().getString(R.string.longin_cancel));

        }
    };
    private static UMShareUtils instance;
    private UMShareListener shareListener = new UMShareListener() {
        @Override
        public void onStart(SHARE_MEDIA share_media) {
        }

        @Override
        public void onResult(final SHARE_MEDIA share_media) {
            if (umShareListener != null) {
                ToastUtils.showShort(activity.getResources().getString(R.string.share_success));
                umShareListener.shareSuccess();
            }
        }

        @Override
        public void onError(final SHARE_MEDIA share_media, final Throwable throwable) {
            if (umShareListener != null) {
                ToastUtils.showShort(activity.getResources().getString(R.string.share_fail));
                umShareListener.shareFail();
            }
        }

        @Override
        public void onCancel(final SHARE_MEDIA share_media) {
            if (umShareListener != null) {
                ToastUtils.showShort(activity.getResources().getString(R.string.share_cancel));
                umShareListener.shareFail();
            }
        }
    };

    private Context activity;
    private OnUMShareListener umShareListener;
    private OnUMLoginListener umLoginListener;

    /**
     * 创建一个单例类
     */
    public static UMShareUtils getInstance() {
        if (instance == null) {
            synchronized (UMShareUtils.class) {
                if (instance == null) {
                    instance = new UMShareUtils();
                }
            }
        }
        return instance;
    }

    /**
     * @param context
     */
    public void initUm(Context context) {
        // SDK预初始化函数
        UMConfigure.init(context, Constants.UM_KEY, "umeng", UMConfigure.DEVICE_TYPE_PHONE, null);
        // 微信设置
        PlatformConfig.setWeixin(Constants.WX_APP_ID, Constants.WX_APP_SECRET);
        PlatformConfig.setWXFileProvider("com.benben.share.base.fileprovider");
//        // QQ设置
        PlatformConfig.setQQZone(Constants.QQ_APP_ID, Constants.QQ_APP_SECRET);
        PlatformConfig.setQQFileProvider("com.benben.share.base.fileprovider");
    }

    /**
     * @param activity
     * @param listener
     */
    public void authWx(Activity activity, OnUMLoginListener listener) {
        this.activity = activity;
        umLoginListener = listener;
        if (!UMShareAPI.get(activity).isInstall(activity, SHARE_MEDIA.WEIXIN)) {
            ToastUtils.showShort(R.string.not_install_wechat_tips);
            return;
        }

        UMShareConfig config = new UMShareConfig();
        config.isNeedAuthOnGetUserInfo(true);
        UMShareAPI.get(activity).setShareConfig(config);

        UMShareAPI.get(activity).getPlatformInfo(activity, SHARE_MEDIA.WEIXIN, authListener);
    }

    /**
     * @param activity
     * @param listener
     */
    public void authQQ(Activity activity, OnUMLoginListener listener) {
        this.activity = activity;
        umLoginListener = listener;
        UMShareAPI.get(activity).getPlatformInfo(activity, SHARE_MEDIA.QQ, authListener);
    }

    /**
     * @param activity
     * @param webUrl
     * @param title
     * @param description
     * @param imageUrl
     * @param imageID
     * @param listener
     */
    public void shareUMWebToWx(final Activity activity, String webUrl, String title, String description,
                               String imageUrl, int imageID, OnUMShareListener listener) {

        shareUMWeb(activity, webUrl, title, description, imageUrl, imageID, "", "", false, SHARE_MEDIA.WEIXIN, listener);
    }

    /**
     * @param activity
     * @param webUrl
     * @param title
     * @param description
     * @param imageUrl
     * @param imageID
     * @param listener
     */
    public void shareUMWebToWxCircle(final Activity activity, String webUrl, String title, String description,
                                     String imageUrl, int imageID, final OnUMShareListener listener) {
        shareUMWeb(activity, webUrl, title, description, imageUrl, imageID, "", "", false, SHARE_MEDIA.WEIXIN_CIRCLE, listener);
    }

    /**
     * @param activity
     * @param webUrl
     * @param title
     * @param description
     * @param imageUrl
     * @param imageID
     * @param listener
     */
    public void shareUMWebToQQ(final Activity activity, String webUrl, String title, String description,
                               String imageUrl, int imageID, final OnUMShareListener listener) {
        if (!UMShareAPI.get(activity).isInstall(activity, SHARE_MEDIA.QQ)) {
            ToastUtils.showShort("请先安装QQ");
            return;
        }
        shareUMWeb(activity, webUrl, title, description, imageUrl, imageID, "", "", false, SHARE_MEDIA.QQ, listener);
    }

    /**
     * 分线到qq空间 web
     *
     * @param activity
     * @param webUrl
     * @param title
     * @param description
     * @param imageUrl
     * @param imageID
     * @param listener
     */
    public void shareUMWebToQQSpace(final Activity activity, String webUrl, String title, String description,
                                    String imageUrl, int imageID, final OnUMShareListener listener) {
        if (!UMShareAPI.get(activity).isInstall(activity, SHARE_MEDIA.QQ)) {
            ToastUtils.showShort("请先安装QQ");
            return;
        }
        shareUMWeb(activity, webUrl, title, description, imageUrl, imageID, "", "", false, SHARE_MEDIA.QZONE, listener);
    }

    /**
     * 分享网页类型  友盟版本
     */
    public void shareUMWeb(final Activity activity, String WebUrl, String title, String description,
                           String imageUrl, int imageID, String miniappId, String miniappPath,
                           boolean useMiniapp, SHARE_MEDIA platform, OnUMShareListener listener) {
        this.activity = activity;
        umShareListener = listener;
        if (useMiniapp) {
            getUMMin(activity, WebUrl, title, description, imageUrl, imageID, miniappId, miniappPath, platform, listener);
            return;
        }
        UMWeb web = new UMWeb(WebUrl);//连接地址
        web.setTitle(title);//标题
        web.setDescription(description);//描述
        if (TextUtils.isEmpty(imageUrl)) {
            web.setThumb(new UMImage(activity, imageID));  //本地缩略图
        } else {
            web.setThumb(new UMImage(activity, imageUrl));  //网络缩略图
        }
        new ShareAction(activity)
                .setPlatform(platform)
                .withMedia(web)
                .setCallback(shareListener)
                .share();


    }

    /**
     * 分享网页类型  友盟版本
     */
    public void shareUMWeb(final Activity activity, Bitmap bitmap, OnUMShareListener listener) {

        UMImage image = new UMImage(activity, bitmap);//bitmap文件
        new ShareAction(activity).setPlatform(SHARE_MEDIA.WEIXIN).setCallback(listener)
                .withMedia(image)
                .share();
    }

    /**
     * 小程序分享
     *
     * @param activity
     * @param WebUrl
     * @param title
     * @param description
     * @param imageUrl
     * @param imageID
     * @return
     */
    private void getUMMin(Activity activity, String WebUrl, String title, String description,
                          String imageUrl, int imageID, String miniappId, String miniappPath,
                          SHARE_MEDIA platform, OnUMShareListener listener) {
        this.activity = activity;
        umShareListener = listener;
        UMMin umMin = new UMMin(WebUrl);
        //兼容低版本的网页链接
        if (TextUtils.isEmpty(imageUrl)) {
            umMin.setThumb(new UMImage(activity, imageID));  //本地缩略图
        } else {
            umMin.setThumb(new UMImage(activity, imageUrl));  //网络缩略图
        }
        // 小程序消息封面图片
        umMin.setTitle(title);
        // 小程序消息title
        umMin.setDescription(description);
        // 小程序消息描述
        umMin.setPath(miniappPath);
        //小程序页面路径
        umMin.setUserName(miniappId);
        // 小程序原始id,在微信平台查询
        new ShareAction(activity)
                .setPlatform(platform)
                .withMedia(umMin)
                .setCallback(shareListener)
                .share();
    }

    public interface OnUMShareListener extends UMShareListener {
        void shareSuccess();

        void shareFail();

        @Override
        default void onStart(SHARE_MEDIA shareMedia) {

        }

        @Override
        default void onResult(SHARE_MEDIA shareMedia) {

        }

        @Override
        default void onError(SHARE_MEDIA shareMedia, Throwable throwable) {

        }

        @Override
        default void onCancel(SHARE_MEDIA shareMedia) {

        }
    }

    public interface OnUMLoginListener {

        default void loginFail() {
        }

        default void loginWXSuccess(String openid) {

        }

        ;


    }
}
