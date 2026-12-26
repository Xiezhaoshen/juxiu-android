package com.benben.frame.base.utils;

import android.content.Context;
import android.os.Environment;

import androidx.annotation.NonNull;

import com.benben.utils.SaveToAlbum;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.ObservableSource;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * 类 名: DownloadUtil
 * 作 者: yzhg
 * 创 建: 2019/3/12 0012
 * 版 本: 1.0
 * 历 史: (版本) 作者 时间 注释
 * 描 述:
 */
public class DownloadUtil {
    private static DownloadUtil downloadUtil;
    private final OkHttpClient okHttpClient;

    public static DownloadUtil get() {
        if (downloadUtil == null) {
            downloadUtil = new DownloadUtil();
        }
        return downloadUtil;
    }

    private DownloadUtil() {
        okHttpClient = new OkHttpClient();
    }

    /**
     * @param url      下载连接
     * @param saveDir  储存下载文件的SDCard目录
     * @param listener 下载监听
     */
    public void download(final Context context, final String url, final String saveDir, String tag, final OnDownloadListener listener) {
        Request request = new Request.Builder()
                .url(url).tag(tag)
                .addHeader("Accept-Encoding", "identity")
                .build();


        okHttpClient.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                // 下载失败
                listener.onDownloadFailed(e.getMessage().toString());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                InputStream is = null;
                byte[] buf = new byte[2048];
                int len = 0;
                FileOutputStream fos = null;
                // 储存下载文件的目录
                String savePath = isExistDir(context, saveDir);
                try {
                    long total = response.body().contentLength();
                    is = response.body().byteStream();
                    int i = url.indexOf("?");
                    String content = "";
                     content = i>0?url.substring(0,i):url;
                    File file = new File(savePath, getNameFromUrl(content));
                    fos = new FileOutputStream(file);
                    long sum = 0;
                    while ((len = is.read(buf)) != -1) {
                        sum += len;
                        fos.write(buf, 0, len);
                        int progress = (int) (sum * 1.0f / total * 100);
                        // 下载中
                        listener.onDownloading(progress, total);
                    }
                    fos.flush();
                    // 下载完成
                    listener.onDownloadSuccess(file.getAbsolutePath());
                } catch (Exception e) {
                    listener.onDownloadFailed(e.getMessage().toString());
                } finally {
                    try {
                        if (is != null) {
                            is.close();
                        }
                    } catch (IOException e) {
                    }
                    try {
                        if (fos != null) {
                            fos.close();
                        }
                    } catch (IOException e) {
                    }
                }
            }
        });
    }


    /**
     * 取消网络请求防止内存泄漏
     */
    public void cancelOkHttp(String tag) {
        if (okHttpClient != null) {
            for (Call queuedCall : okHttpClient.dispatcher().queuedCalls()) {
                if (queuedCall.request().tag().equals(tag)) {
                    queuedCall.cancel();
                }
            }
        }
    }

    /**
     * @param saveDir
     * @return
     * @throws IOException 判断下载目录是否存在
     */
    private String isExistDir(Context context, String saveDir) throws IOException {
        // 下载位置
        // File downloadFile = new File(Environment.getExternalStorageDirectory(), saveDir);
        File downloadFile = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), saveDir);
        if (!downloadFile.mkdirs()) {
            downloadFile.createNewFile();
        }
        String savePath = downloadFile.getAbsolutePath();
        return savePath;
    }

    /**
     * @param url
     * @return 从下载连接中解析出文件名
     */
    @NonNull
    private String getNameFromUrl(String url) {
        return url.substring(url.lastIndexOf("/") + 1);
    }

    public interface OnDownloadListener {
        /**
         * 下载成功
         *
         * @param absolutePath
         */
        void onDownloadSuccess(String absolutePath);

        /**
         * @param progress 下载进度
         * @param total
         */
        void onDownloading(int progress, long total);

        /**
         * 下载失败
         *
         * @param s
         */
        void onDownloadFailed(String s);

        void onDownloadSuccess(List<String> arrayList);
    }

    public void downloadUtilsSaveAlbum(final Context context, final List<String> paths, final String saveDir, String tag, final OnDownloadListener listener) {

        if (paths == null || paths.size() == 0) {
            listener.onDownloadSuccess(new ArrayList());
            return;
        }
        List<String> list = new ArrayList<>();
        ObservableSource[] sources = new ObservableSource[paths.size()];
        for (int i = 0; i < paths.size(); i++) {
            int finalI = i;
            ObservableSource<String> observableSource = new ObservableSource<String>() {
                @Override
                public void subscribe(Observer<? super String> observer) {
                    download(context, paths.get(finalI), saveDir, tag, new OnDownloadListener() {
                        @Override
                        public void onDownloadSuccess(String absolutePath) {
                            SaveToAlbum.saveImgFileToAlbum(context, absolutePath);
                            observer.onNext(absolutePath);

                        }

                        @Override
                        public void onDownloading(int progress, long total) {

                        }

                        @Override
                        public void onDownloadFailed(String s) {
                            observer.onError(new Throwable());
                        }

                        @Override
                        public void onDownloadSuccess(List<String> arrayList) {

                        }
                    });

                }
            };
            sources[i] = observableSource;
        }

        Observable.mergeArray(sources)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Observer<String>() {
                    @Override
                    public void onSubscribe(Disposable d) {

                    }

                    @Override
                    public void onNext(String s) {
                        list.add(s);

                    }

                    @Override
                    public void onError(Throwable e) {
                        if (listener != null) listener.onDownloadFailed("下载失败");
                    }

                    @Override
                    public void onComplete() {
                        if (listener != null) listener.onDownloadSuccess(list);
                    }
                });
    }
}

