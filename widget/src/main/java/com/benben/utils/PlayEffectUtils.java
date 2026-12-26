package com.benben.utils;

import android.util.Log;

import androidx.annotation.NonNull;

import com.benben.bean.SvgaGiftBean;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.PathUtils;
import com.blankj.utilcode.util.ThreadUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.LinkedList;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class PlayEffectUtils {
    private static final String TAG = "PlayEffectUtils";
    private static PlayEffectUtils mInstance;
    private final String path;
    private final LinkedList<SvgaGiftBean> mQueue = new LinkedList<>();
    private onPlayEffectListener listener;
    // 单例 OkHttpClient，避免重复创建
    private static OkHttpClient okHttpClient;
    // 当前正在执行的任务，用于取消
    private ThreadUtils.SimpleTask<File> currentTask;

    public PlayEffectUtils() {
        path = PathUtils.getInternalAppFilesPath() + "/temp_mp4";
    }

    /**
     * 获取单例 OkHttpClient
     */
    private static synchronized OkHttpClient getOkHttpClient() {
        if (okHttpClient == null) {
            okHttpClient = new OkHttpClient();
        }
        return okHttpClient;
    }

    public static PlayEffectUtils getInstance() {
        if (mInstance == null) {
            mInstance = new PlayEffectUtils();
        }
        return mInstance;
    }

    // 将效果添加到队列中
    public synchronized void addEffect(SvgaGiftBean bean, boolean isEnter) {
        if (isEnter) {
            if (!mQueue.isEmpty()) {
                mQueue.add(1, bean);
            } else {
                mQueue.offerFirst(bean);
            }
        } else {
            mQueue.offer(bean);
        }
        if (mQueue.size() == 1) {
            playEffect();
        }
    }

    public void playEffect() {
        SvgaGiftBean poll = mQueue.peek();
        if (poll != null) {
            loadEffect(poll);
        } else {
            if (listener != null) {
                listener.onEffectEnd();
            }
        }
    }

    public void removeEffect() {
        mQueue.poll();
    }

    public void removeAllEffect() {
        mQueue.clear();
    }

    private void loadEffect(SvgaGiftBean bean) {
        if (bean.isSvg()) {

        } else {
            // 取消之前的任务
            if (currentTask != null) {
                currentTask.cancel();
            }
            currentTask = new ThreadUtils.SimpleTask<File>() {
                @Override
                public File doInBackground() throws Throwable {
                    String fileName = getFileName(bean.getUrl());
                    FileUtils.createOrExistsDir(path);
                    if (ObjectUtils.isNotEmpty(fileName)) {
                        File file = FileUtils.getFileByPath(path + "/" + fileName);
                        if (ObjectUtils.isNotEmpty(file) && file.exists()) {
                            if (ObjectUtils.isNotEmpty(bean.getMd5())) {
                                String fileMD5 = FileUtils.getFileMD5ToString(file);
                                LogUtils.e(TAG, "fileMD5:" + fileMD5);
                                if (fileMD5.equalsIgnoreCase(bean.getMd5())) {
                                    return file;
                                } else {
                                    return downloadFile(bean);
                                }
                            } else {
                                return file;
                            }
                        } else {
                            return downloadFile(bean);
                        }
                    }
                    return null;
                }

                @Override
                public void onSuccess(File result) {
                    if (listener != null && result != null) {
                        listener.onPlayEffect(bean, result);
                    } else {
                        // URL 空 / 下载失败：出队继续，避免整条特效队列卡死
                        removeEffect();
                        playEffect();
                    }
                }

                @Override
                public void onCancel() {
                    super.onCancel();
                }
            };
            ThreadUtils.executeByIo(currentTask);

        }
    }

    private File downloadFile(SvgaGiftBean bean) {
        Request request = new Request.Builder().url(bean.getUrl()).build();

        try (Response response = getOkHttpClient().newCall(request).execute()) {
            if (!response.isSuccessful()) {
                Log.e(TAG, "Download failed");
                return null;
            }
            return getFile(response, bean.getUrl());
        } catch (IOException e) {
            Log.e(TAG, "Download failed", e);
        }
        return null;
    }

    private @NonNull File getFile(Response response, String url) throws IOException {
        ResponseBody body = response.body();
        if (body == null) {
            throw new IOException("Response body is null");
        }
        // 创建目标文件
        String fileName = url.substring(url.lastIndexOf('/') + 1);
        File file = new File(path, fileName);

        // 将文件写入本地存储
        try (InputStream inputStream = body.byteStream();
             FileOutputStream outputStream = new FileOutputStream(file)) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }
        return file;
    }

    private String getFileName(String urlStr) {
        try {
            URL url = new URL(urlStr);
            String path = url.getPath();
            return path.substring(path.lastIndexOf('/') + 1);
        } catch (Exception e) {
            LogUtils.e(TAG, e);
            return null;
        }
    }

    public void onDestroy() {
        // 取消正在执行的任务
        if (currentTask != null) {
            currentTask.cancel();
            currentTask = null;
        }
        mQueue.clear();
        // 清理监听器，防止内存泄漏
        listener = null;
        mInstance = null;
    }

    public interface onPlayEffectListener {
        void onPlayEffect(SvgaGiftBean bean, File file);

        default void onEffectEnd() {
        }
    }

    public void setPlayEffectListener(onPlayEffectListener listener) {
        this.listener = listener;
    }
}
