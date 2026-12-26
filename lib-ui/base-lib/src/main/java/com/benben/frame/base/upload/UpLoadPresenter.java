package com.benben.frame.base.upload;


import static com.benben.frame.base.app.BaseRequestApi.URL_GET_COS_INIT_PARMS;
import static com.benben.frame.base.app.BaseRequestApi.URL_GET_OSS_INIT_PARMS;

import android.util.Log;

import com.ali.alioss.oss.FsOssClient;
import com.ali.alioss.oss.OssFinalCallback;
import com.benben.Base.BasePresenter;
import com.benben.network.noHttp.ProgressUtils;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.tencent.cos.COSBean;
import com.tencent.cos.COSTools;
import com.tencent.cos.COSUpLoadListener;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;

;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/12/26
 * Time: 5:17 下午
 * 项目名称：blackboard
 * 类名称：UpLoadPresenter
 */
public class UpLoadPresenter extends BasePresenter<IUploadView> {


    public void upload(List<String> imageUtils) {
        LoadingPopupView loading = new XPopup.Builder(context)
                .hasBlurBg(false).hasShadowBg(false).asLoading("", com.benben.basecommon.R.layout.pop_loading_custom, LoadingPopupView.Style.Spinner);
        loading.setTitle("正在上传中...");
        loading.show();
        addPost(URL_GET_COS_INIT_PARMS, null, new ICallback<COSBean>(false) {
            @Override
            public void onSuccess(COSBean ossBean) {
                COSTools.getInstance().initTXCos(context, ossBean).moreFileUploadCos(imageUtils, new COSUpLoadListener() {
                    @Override
                    public void uploadSuccess(List<String> netPath) {
                        ActivityUtils.getTopActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mBaseView.setUploadPaths(netPath);
                                loading.dismiss();
                            }
                        });
                    }

                    @Override
                    public void uploadFail(String failMessage) {
                        ToastUtils.showShort(failMessage);
                        loading.dismiss();
                    }

                    @Override
                    public void uploadLoading(int currentIndex) {
                    }
                });

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                ToastUtils.showShort(errorMsg);
                loading.dismiss();
            }

        });
    }

    public void upload(List<String> imageUtils, boolean isCloseDialog) {

        ProgressUtils.showDialog(context, "上传中...");
        addPost(URL_GET_COS_INIT_PARMS, null, new ICallback<COSBean>() {
            @Override
            public void onSuccess(COSBean ossBean) {
                COSTools.getInstance().initTXCos(context, ossBean).moreFileUploadCos(imageUtils, new COSUpLoadListener() {
                    @Override
                    public void uploadSuccess(List<String> netPath) {
                        Log.e("ywh", "netpath---" + netPath);
                        ActivityUtils.getTopActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                mBaseView.setUploadPaths(netPath);
                            }
                        });

                    }

                    @Override
                    public void uploadFail(String failMessage) {
                        ToastUtils.showShort(failMessage);
                    }

                    @Override
                    public void uploadLoading(int currentIndex) {
                    }
                });

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                ToastUtils.showShort(errorMsg);
            }

        });
    }


    public void uploadNew(List<upLoadBean> imageUtils) {
        if (imageUtils == null || imageUtils.size() == 0) {
            return;
        }


        addPost(URL_GET_OSS_INIT_PARMS, null, new ICallback<OssInitBean>() {
            @Override
            public void onSuccess(OssInitBean response) {

                FsOssClient.get().initOSS(context, response.getAccessKeyId(), response.getAccessKeySecret()
                        , response.getDomain(), response.getBucket(), response.getSecurityToken());

                ossUploadNew(imageUtils, true);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                ToastUtils.showShort(errorMsg);
                ProgressUtils.dissDialog();
            }

        });
    }

    /**
     * 一个页面多个上传图片，增加type区分
     *
     * @param imageUtils
     * @param type
     */
    public void upload(List<String> imageUtils, String type) {
        addPost(URL_GET_COS_INIT_PARMS, null, new ICallback<COSBean>(false) {
            @Override
            public void onSuccess(COSBean response) {
                COSTools.getInstance().initTXCos(context, response).moreFileUploadCos(imageUtils, new COSUpLoadListener() {
                    @Override
                    public void uploadSuccess(List<String> netPath) {
                        ActivityUtils.getTopActivity().runOnUiThread(() -> {
                            mBaseView.setUploadPaths(netPath, type);
                        });
                    }

                    @Override
                    public void uploadFail(String failMessage) {
                        ToastUtils.showShort(failMessage);
                    }

                    @Override
                    public void uploadLoading(int currentIndex) {
                    }
                });

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                ToastUtils.showShort(errorMsg);
                ProgressUtils.dissDialog();
            }
        });
    }

    /**
     * 一个页面多个上传图片，增加type区分
     *
     * @param imageUtils
     * @param type
     */
    public void upload(List<String> imageUtils, String type, boolean isCloseDialog) {
        ProgressUtils.showDialog(context, "上传中..");
        addPost(URL_GET_OSS_INIT_PARMS, null, new ICallback<OssInitBean>() {
            @Override
            public void onSuccess(OssInitBean response) {

                FsOssClient.get().initOSS(context, response.getAccessKeyId(), response.getAccessKeySecret()
                        , response.getDomain(), response.getBucket(), response.getSecurityToken());

                ossUpload(imageUtils, isCloseDialog, type);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                ToastUtils.showShort(errorMsg);
                ProgressUtils.dissDialog();
            }
        });
    }


    public void ossUploadNew(List<upLoadBean> imageUtils, boolean isCloseDialog) {
        if (imageUtils == null || imageUtils.size() == 0) {
            return;
        }

        try {
            ProgressUtils.showDialog(context, "上传中...");
            Observable[] tasks = new Observable[imageUtils.size()];

            for (int i = 0; i < imageUtils.size(); i++) {

                int finalI = i;
                tasks[i] = Observable.create(emitter -> {

                    ArrayList<String> ss = new ArrayList<>();

                    ss.add(imageUtils.get(finalI).getUpUrl());
                    FsOssClient.get().upLoadMultiFileAsyncByPath(ss, new OssFinalCallback() {
                        @Override
                        public void onSuccess(List<String> path) {
                            //  LogUtils.e(Arrays.toString(path.toArray()));

                            imageUtils.get(finalI).setWebUrl(path.get(0));
                            emitter.onNext(finalI + 1);
                            emitter.onComplete();
                        }

                        @Override
                        public void onFailure(String objectKey, String errorMsg) {
                            ToastUtils.showShort(errorMsg);
                            ProgressUtils.dissDialog();
                            Log.e("失败", errorMsg + "");
                            emitter.onNext(finalI + 1);
                            emitter.onComplete();
                        }
                    });
                });

            }

            Observable.concatArray(tasks)
                    .subscribeOn(AndroidSchedulers.mainThread())
                    .subscribe(index -> {


                        if ((int) index == imageUtils.size()) {
                            ProgressUtils.dissDialog();
                            mBaseView.setUploadPathsNew(imageUtils);
                        }
//                    LogUtils.e("index>>" + index);

                    });
        } catch (Exception e) {
            ProgressUtils.dissDialog();
        }

    }

    public void ossUpload(List<String> imageUtils, boolean isCloseDialog) {

        ProgressUtils.showDialog(context, "上传中...");
        FsOssClient.get().upLoadMultiFileAsyncByPath(imageUtils, new OssFinalCallback() {
            @Override
            public void onSuccess(List<String> path) {
                LogUtils.e(Arrays.toString(path.toArray()));
                ProgressUtils.dissDialog();
                mBaseView.setUploadPaths(path);
            }

            @Override
            public void onFailure(String objectKey, String errorMsg) {
                ToastUtils.showShort(errorMsg);
                ProgressUtils.dissDialog();
                Log.e("失败", errorMsg + "");
                mBaseView.setUploadFailed("");
            }
        });
    }

    public void ossUpload(List<String> imageUtils, boolean isCloseDialog, String type) {
        FsOssClient.get().upLoadMultiFileAsyncByPath(imageUtils, new OssFinalCallback() {
            @Override
            public void onSuccess(List<String> path) {
                LogUtils.e(Arrays.toString(path.toArray()));
                if (isCloseDialog) ProgressUtils.dissDialog();
                mBaseView.setUploadPaths(path, type);
            }

            @Override
            public void onFailure(String objectKey, String errorMsg) {
                ToastUtils.showShort(errorMsg);
                ProgressUtils.dissDialog();
                Log.e("失败", errorMsg + "");
                mBaseView.setUploadFailed(type);
            }
        });
    }
}
