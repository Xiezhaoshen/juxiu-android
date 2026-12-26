package com.previewlibrary.wight;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/**
   * @anthor:njb
   * @date: 2020-04-21 04:36
   * @desc: 文件保存工具类
   **/
  public class ImageFileUtils {
      /**
       * 保存图片
       * @param context
       * @param file
       */
      public static void saveImage(Context context, File file) {
          ContentResolver localContentResolver = context.getContentResolver();
          ContentValues localContentValues = getImageContentValues(context, file, System.currentTimeMillis());
          localContentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, localContentValues);
  
          Intent localIntent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
          final Uri localUri = Uri.fromFile(file);
          localIntent.setData(localUri);
          context.sendBroadcast(localIntent);
      }
  
      public static ContentValues getImageContentValues(Context paramContext, File paramFile, long paramLong) {
          ContentValues localContentValues = new ContentValues();
          localContentValues.put("title", paramFile.getName());
          localContentValues.put("_display_name", paramFile.getName());
          localContentValues.put("mime_type", "image/jpeg");
          localContentValues.put("datetaken", Long.valueOf(paramLong));
          localContentValues.put("date_modified", Long.valueOf(paramLong));
          localContentValues.put("date_added", Long.valueOf(paramLong));
          localContentValues.put("orientation", Integer.valueOf(0));
          localContentValues.put("_data", paramFile.getAbsolutePath());
          localContentValues.put("_size", Long.valueOf(paramFile.length()));
          return localContentValues;
      }
  
  
      /**
       * 保存视频
       * @param context
       * @param file
       */
      public static void saveVideo(Context context, File file) {
          //是否添加到相册
          ContentResolver localContentResolver = context.getContentResolver();
          ContentValues localContentValues = getVideoContentValues(context, file, System.currentTimeMillis());
          Uri localUri = localContentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, localContentValues);
          context.sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, localUri));
      }
  
      public static ContentValues getVideoContentValues(Context paramContext, File paramFile, long paramLong) {
          ContentValues localContentValues = new ContentValues();
          localContentValues.put("title", paramFile.getName());
          localContentValues.put("_display_name", paramFile.getName());
          localContentValues.put("mime_type", "video/mp4");
          localContentValues.put("datetaken", Long.valueOf(paramLong));
          localContentValues.put("date_modified", Long.valueOf(paramLong));
          localContentValues.put("date_added", Long.valueOf(paramLong));
          localContentValues.put("_data", paramFile.getAbsolutePath());
          localContentValues.put("_size", Long.valueOf(paramFile.length()));
          return localContentValues;
      }


    /*
     * 将图片 bitmap保存到图库
     * 保存图片到相册
     */
    public static void saveBitmap(Context activity, Bitmap bitmap) {

        //t设置图片名称，要保存png，这里后缀就是png，要保存jpg，后缀就用jpg
        String imageName = System.currentTimeMillis() + "code.png";


        //Android Q  10为每个应用程序提供了一个独立的在外部存储设备的存储沙箱，没有其他应用可以直接访问您应用的沙盒文件
        File f = activity.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File file = new File(f.getPath() + "/"+imageName);//创建文件
        try {
            //文件输出流
            FileOutputStream fileOutputStream = null;
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            //压缩图片，如果要保存png，就用Bitmap.CompressFormat.PNG，要保存jpg就用Bitmap.CompressFormat.JPEG,质量是100%，表示不压缩
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            //写入，这里会卡顿，因为图片较大
            fileOutputStream.flush();
            //记得要关闭写入流
            fileOutputStream.close();
            //成功的提示，写入成功后，请在对应目录中找保存的图片

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            //失败的提示，这里的Toast工具类，大家用自己项目中的即可，若不需要可以删除
            Log.e("TAG", e.toString());
        } catch (IOException e) {
            e.printStackTrace();
            //失败的提示
            Log.e("TAG", e.toString());
        }

        // 下面的步骤必须有，不然在相册里找不到图片，若不需要让用户知道你保存了图片，可以不写下面的代码。
        // 把文件插入到系统图库
        try {
            MediaStore.Images.Media.insertImage(activity.getContentResolver(),
                    file.getAbsolutePath(), imageName, null);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("TAG", e.toString());
        }
        // 最后通知图库更新
        activity.sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE,
                Uri.fromFile(new File(file.getPath()))));

    }
  }
  
