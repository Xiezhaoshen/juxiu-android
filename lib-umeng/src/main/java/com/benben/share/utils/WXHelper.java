package com.benben.share.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.TextUtils;

import com.benben.share.Constants;
import com.benben.share.R;
import com.blankj.utilcode.util.ToastUtils;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.URL;

/**
 * @autor Wilken
 * @emial zengweijian@wicent.com
 * @time 2019/5/30
 * @desc 微信辅助类/友盟微信分享
 **/
public class WXHelper {
    private static final int THUMB_SIZE = 150;
    private IWXAPI api;
    public static WXHelper wxHelper = new WXHelper();
    private Context mContext;

    public static WXHelper shareInstance() {
        return wxHelper;
    }

    private IWXAPI getWXApi(Context context) {
        mContext = context;
        if (api == null)
            api = WXAPIFactory.createWXAPI(context.getApplicationContext(), Constants.WX_APP_ID, true);
        return api;
    }

    /**
     * 分享网页类型到朋友
     *
     * @param context
     */
    public void sendWebMessage(final Context context, String title, String content, final String icon, String webUrl, final int sta) {
        api = getWXApi(context);
        WXWebpageObject webpage = new WXWebpageObject();
        webpage.webpageUrl = webUrl;
        final WXMediaMessage msg = new WXMediaMessage(webpage);
        msg.title = title;
        msg.description = content;

        if (TextUtils.isEmpty(icon)) {
            Bitmap bmp = BitmapFactory.decodeResource(context.getResources(), R.mipmap.ic_logo);
            Bitmap thumbBmp = Bitmap.createScaledBitmap(bmp, 150, 150, true);
            bmp.recycle();
            msg.thumbData = bitmapBytes(thumbBmp, true);
            SendMessageToWX.Req req = new SendMessageToWX.Req();
            req.transaction = "webpage" + System.currentTimeMillis();
            req.message = msg;
            if (sta == 0) {
                req.scene = SendMessageToWX.Req.WXSceneSession;
            } else {
                req.scene = SendMessageToWX.Req.WXSceneTimeline;
            }
            api.sendReq(req);
        } else {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        Bitmap thumb = BitmapFactory.decodeStream(new URL(icon).openStream());
                        //一定要压缩，不然会分享失败
                        Bitmap thumbBmp = Bitmap.createScaledBitmap(thumb, 150, 150, true);
                        thumb.recycle();
                        msg.thumbData = bitmapBytes(thumbBmp, true);
                        SendMessageToWX.Req req = new SendMessageToWX.Req();
                        req.transaction = "webpage" + System.currentTimeMillis();
                        req.message = msg;
                        if (sta == 0) {
                            req.scene = SendMessageToWX.Req.WXSceneSession;
                        } else {
                            req.scene = SendMessageToWX.Req.WXSceneTimeline;
                        }
                        api.sendReq(req);
                    } catch (IOException e) {
//                    e.printStackTrace();
                        ToastUtils.showShort( "分享失败",1);
                    }
                }
            }).start();
        }
    }


    /**
     * 分享图片
     *
     * @param context
     * @param bitmap
     */
    public void sendImgMessage(Context context, Bitmap bitmap, int sta) {
        api = getWXApi(context);
        WXImageObject imgObj = new WXImageObject(bitmap);
        WXMediaMessage msg = new WXMediaMessage();
        msg.mediaObject = imgObj;

        Bitmap thumbBmp = Bitmap.createScaledBitmap(bitmap, THUMB_SIZE, THUMB_SIZE, true);
        bitmap.recycle();
        msg.thumbData = bmpToByteArray(thumbBmp, true);

        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = "img" + System.currentTimeMillis();
        req.message = msg;
        if (sta == 0) {
            req.scene = SendMessageToWX.Req.WXSceneSession;
        } else {
            req.scene = SendMessageToWX.Req.WXSceneTimeline;
        }
        api.sendReq(req);
    }

    /**
     * 分享图片
     *
     * @param context
     * @param filePath
     */
    public void sendImgMessage(Context context, String filePath, int sta) {

        File file = new File(filePath);
        if (!file.exists()) {
            ToastUtils.showShort("文件不存在",1);
            return;
        }
        api = getWXApi(context);
        WXImageObject imgObj = new WXImageObject();
        imgObj.setImagePath(filePath);

        WXMediaMessage msg = new WXMediaMessage();
        msg.mediaObject = imgObj;

        Bitmap bmp = BitmapFactory.decodeFile(filePath);
        Bitmap thumbBmp = Bitmap.createScaledBitmap(bmp, THUMB_SIZE, THUMB_SIZE, true);
        bmp.recycle();

        msg.thumbData = bmpToByteArray(thumbBmp, true);
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = "img" + System.currentTimeMillis();
        req.message = msg;
        if (sta == 0) {
            req.scene = SendMessageToWX.Req.WXSceneSession;
        } else {
            req.scene = SendMessageToWX.Req.WXSceneTimeline;
        }
        api.sendReq(req);
    }


    /**
     * 分享文本
     * 分享到对话:
     * SendMessageToWX.Req.WXSceneSession
     * 分享到朋友圈:
     * SendMessageToWX.Req.WXSceneTimeline ;
     *
     * @param context
     * @param text
     */
    public void sendTextMessage(Context context, String text, int sta) {
        api = getWXApi(context);
        WXTextObject textObj = new WXTextObject();
        textObj.text = text;

        WXMediaMessage msg = new WXMediaMessage();
        msg.mediaObject = textObj;
        msg.description = text;
        msg.mediaTagName = "我是mediaTagName啊";

        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = "text" + System.currentTimeMillis();
        req.message = msg;
        if (sta == 0) {
            req.scene = SendMessageToWX.Req.WXSceneSession;
        } else {
            req.scene = SendMessageToWX.Req.WXSceneTimeline;
        }
        api.sendReq(req);
    }

    public byte[] bmpToByteArray(final Bitmap bmp, final boolean needRecycle) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, output);
        if (needRecycle) {
            bmp.recycle();
        }

        byte[] result = output.toByteArray();
        try {
            output.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public byte[] bitmapBytes(final Bitmap bmp, final boolean needRecycle) {
        int i;
        int j;
        if (bmp.getHeight() > bmp.getWidth()) {
            i = bmp.getWidth();
            j = bmp.getWidth();
        } else {
            i = bmp.getHeight();
            j = bmp.getHeight();
        }

        Bitmap localBitmap = Bitmap.createBitmap(i, j, Bitmap.Config.RGB_565);
        Canvas localCanvas = new Canvas(localBitmap);

        while (true) {
            localCanvas.drawBitmap(bmp, new Rect(0, 0, i, j), new Rect(0, 0,i, j), null);
            if (needRecycle)
                bmp.recycle();
            ByteArrayOutputStream localByteArrayOutputStream = new ByteArrayOutputStream();
            localBitmap.compress(Bitmap.CompressFormat.JPEG, 100,
                    localByteArrayOutputStream);
            localBitmap.recycle();
            byte[] arrayOfByte = localByteArrayOutputStream.toByteArray();
            try {
                localByteArrayOutputStream.close();
                return arrayOfByte;
            } catch (Exception e) {
                //F.out(e);
            }
            i = bmp.getHeight();
            j = bmp.getHeight();
        }
    }
}
