package com.benben.Base;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;

import com.benben.network.MyBaseResponse;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.CallServer;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.MediaFile;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.ObservableSource;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2022/4/12
 * Time: 14:56
 * 项目名称：base-demo
 * 类名称：BasePresenter
 */
public abstract class BasePresenter<V extends BaseView> implements IPresenter {
    protected final String TAG = getClass().getSimpleName();
    public V mBaseView;
    public AppCompatActivity context;

    public BasePresenter() {

    }

    public void setContext(AppCompatActivity context) {
        this.context = context;
    }

    public void setBaseView(V mBaseView) {
        this.mBaseView = mBaseView;
    }

    protected void addPost(String url, Map<String, Object> params, ICallback listener) {
        if (params == null) params = new HashMap<>();
        ProRequest.get(context).setUrl(getUrl(url))
                .addParams(params)
                .build().postAsync(listener);
    }
    protected void addJsonPost(String url, Map<String, Object> params, ICallback listener) {
        if (params == null) params = new HashMap<>();
        ProRequest.get(context).setUrl(getUrl(url))
                .addParams(params)
                .build().postBodyAsync(listener);
    }
    protected void addGet(String url, Map<String, Object> params, ICallback listener) {
        if (params == null) params = new HashMap<>();
        ProRequest.get(context).addParams(params).setUrl(getUrl(url)).addParams(params).build().getAsync(listener);
    }

    /**
     * 获取地址
     *
     * @param path
     * @return
     */
    public String getUrl(String path) {
        return path;
    }

    @Override
    public void onCreate(@NonNull LifecycleOwner owner) {

    }

    @Override
    public void onStart(@NonNull LifecycleOwner owner) {

    }

    @Override
    public void onResume(@NonNull LifecycleOwner owner) {

    }

    @Override
    public void onPause(@NonNull LifecycleOwner owner) {

    }

    @Override
    public void onStop(@NonNull LifecycleOwner owner) {

    }

    @Override
    public void onDestroy(@NonNull LifecycleOwner owner) {
        CallServer.getRequestInstance().cancelBySign(context);
        if (mBaseView != null) {
            mBaseView = null;
        }
    }

    /**
     * 上传图片
     */
    public void uploadImage(List<String> imageList, ICallback<List<Object>> listener) {
        Map<String, List<String>> map = new HashMap<>();
        map.put("file[]", imageList);
        uploadFile("请配置上传图片", map, listener);
    }


    public void uploadImage(String imagePath, ICallback<List<Object>> listener) {
        Map<String, String> map = new HashMap<>();
        map.put("file", imagePath);
        uploadSignFile("请配置上传图片", map, listener);
    }

    protected void uploadFile(String url, Map<String, List<String>> params, ICallback listener) {
        if (params == null) params = new HashMap<>();
        ProRequest.get(context).setUrl(getUrl(url))
                .upLoadImages(params)
                .build()
                .uploadFiles(listener);
    }

    protected void uploadSignFile(String url, Map<String, String> params, ICallback listener) {
        if (params == null) params = new HashMap<>();
        ProRequest.get(context).setUrl(getUrl(url))
                .upLoadImage(params)
                .build()
                .uploadSingleFiles(listener);
    }


}

