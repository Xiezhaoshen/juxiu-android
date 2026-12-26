package com.previewlibrary.wight;


import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;


import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.UUID;

/**
 * Author:zhn
 * Time:2019/7/22 0022 10:34
 * 下载图片并保存到相册
 */
public class DownloadPicThread implements Runnable {
    private final Context context;
    private final String filePath;
    private final OnDownloadListener mListener;
    String fileName;

    public DownloadPicThread(Context contexts, String filePaths,
                             OnDownloadListener listener) {
        this.context = contexts;
        this.filePath = filePaths;
        this.mListener = listener;
    }

    /**
     * 保存图片
     *
     * @param bm
     * @throws IOException
     */
    public void saveFile(Bitmap bm) throws IOException {
        File dirFile = new File(context.getExternalFilesDir(null).getPath());
        if (!dirFile.exists()) {
            dirFile.mkdir();
        }
        fileName = UUID.randomUUID().toString() + ".jpeg";
        File myCaptureFile = new File(context.getExternalFilesDir(null) + "/" + fileName);
        Log.i("downFile-->", "" + myCaptureFile.getAbsolutePath());
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(myCaptureFile));
        bm.compress(Bitmap.CompressFormat.JPEG, 80, bos);
        bos.flush();
        bos.close();
//        Log.i("fileSize--->",myCaptureFile.getTotalSpace());
        ImageFileUtils.saveImage(context, myCaptureFile);
        //把图片保存后声明这个广播事件通知系统相册有新图片到来
        Intent intent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
        Uri uri = Uri.fromFile(myCaptureFile);
        intent.setData(uri);
        if (mListener != null) {
            mListener.onDownloadSuccess2(myCaptureFile.getAbsolutePath());
        }
        context.sendBroadcast(intent);
    }

    @Override
    public void run() {
        Bitmap bitmap = null;
        Log.e("TAG", "1");
        try {
            if (!TextUtils.isEmpty(filePath)) { //网络图片
                Log.e("TAG", "filePath=" + filePath);
                URL url = null;
                url = new URL(filePath);
                InputStream is = null;
                BufferedInputStream bis = null;
                is = url.openConnection().getInputStream();
                bis = new BufferedInputStream(is);
                bitmap = BitmapFactory.decodeStream(bis);
            }
            if (bitmap != null) {
               ImageFileUtils.saveBitmap(context,bitmap);
                if (mListener != null) {
                    mListener.onDownloadSuccess();
                }
            } else {
                if (mListener != null) {
                    mListener.onDownloadFailed();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            mListener.onDownloadFailed();
        }
    }

    //下载监听
    public interface OnDownloadListener {
        /**
         * 下载成功之后的文件
         */
        default void onDownloadSuccess2(String filePath) {
        }

        void onDownloadSuccess();

        /**
         * 下载异常信息
         */
        void onDownloadFailed();
    }

}