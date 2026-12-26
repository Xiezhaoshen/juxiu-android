package com.benben.utils;

import androidx.annotation.NonNull;

import com.blankj.utilcode.util.LogUtils;
import com.yanzhenjie.nohttp.Headers;
import com.yanzhenjie.nohttp.RequestMethod;
import com.yanzhenjie.nohttp.download.DownloadRequest;
import com.yanzhenjie.nohttp.download.SimpleDownloadListener;
import com.yanzhenjie.nohttp.download.SyncDownloadExecutor;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.ObservableEmitter;
import io.reactivex.rxjava3.core.ObservableOnSubscribe;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;


/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/5/23
 * Time: 8:30
 * 项目名称：smartCampus
 * 类名称：Download
 */
public class Download {
    DownLoadListener listener;

    public void download(String url, String fileFolder,String filename, DownLoadListener listener) {
        this.listener = listener;
        Observable.create(new ObservableOnSubscribe<String>() {
            @Override
            public void subscribe(@NonNull ObservableEmitter<String> emitter) throws Exception {

               // FileUtils.createOrExistsFile(fileFolder+"/"+filename);
                DownloadRequest request = new DownloadRequest(url, RequestMethod.GET, fileFolder, filename,false, true);
                try {
                    SyncDownloadExecutor.INSTANCE.execute(0, request, new SimpleDownloadListener() {
                        @Override
                        public void onStart(int what, boolean resume, long range, Headers headers, long size) {
                            // 开始下载，回调的时候说明文件开始下载了。
                            // 参数1：what。
                            // 参数2：是否是断点续传，从中间开始下载的。
                            // 参数3：如果是断点续传，这个参数非0，表示之前已经下载的文件大小。
                            // 参数4：服务器响应头。
                            // 参数5：文件总大小，可能为0，因为服务器可能不返回文件大小。
                        }

                        @Override
                        public void onProgress(int what, int progress, long fileCount, long speed) {
                            // 进度发生变化，服务器不返回文件总大小时不回调，因为没法计算进度。
                            // 参数1：what。
                            // 参数2：进度，[0-100]。
                            // 参数3：文件总大小，可能为0，因为服务器可能不返回文件大小。
                            // 参数4：下载的速度，含义为1S下载的byte大小，计算下载速度时：
                            //        int xKB = (int) speed / 1024; // 单位：xKB/S
                            //        int xM = (int) speed / 1024 / 1024; // 单位：xM/S
                            LogUtils.e(progress);
                            if(listener!=null) listener.onProgress(progress);
                        }

                        @Override
                        public void onFinish(int what, String filePath) {
                            // 下载完成，参数2为保存在本地的文件路径。
                            emitter.onNext("");
                        }

                        @Override
                        public void onDownloadError(int what, Exception exception) {
                            super.onDownloadError(what, exception);
                            LogUtils.e(exception.getMessage());
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                   emitter.onError(new Throwable(""));
                }
            }
        }).subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Observer<String>() {
                    @Override
                    public void onSubscribe(@NonNull Disposable d) {

                    }

                    @Override
                    public void onNext(@NonNull String s) {
                        if(listener!=null) listener.complete();
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                        if(listener!=null) listener.onError();
                    }

                    @Override
                    public void onComplete() {

                    }
                });

    }
    public interface  DownLoadListener{
        void  complete();
        void onError();
        void onProgress( int progress);
    }
}
