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
import com.google.gson.JsonObject;
import com.tencent.cos.COSBean;
import com.tencent.cos.COSContents;
import com.tencent.cos.COSTools;
import com.tencent.cos.COSUpLoadListener;

import org.json.JSONObject;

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
public class UpLoadCosPresenter extends BasePresenter<IUploadView> {


    public void upload(List<String> imageUtils) {
        ProgressUtils.showDialog(context, "上传中...");
        addPost(URL_GET_COS_INIT_PARMS, null, new ICallback<COSBean>(false) {
            @Override
            public void onSuccess(COSBean ossBean) {
                COSTools.getInstance().initTXCos(context, ossBean).moreFileUploadCos(imageUtils, new COSUpLoadListener() {
                    @Override
                    public void uploadSuccess(List<String> netPath) {
                        Log.e("ywh","netpath---"+netPath);
                        ActivityUtils.getTopActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                ProgressUtils.dissDialog();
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

}
