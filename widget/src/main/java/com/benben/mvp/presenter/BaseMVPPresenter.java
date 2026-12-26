package com.benben.mvp.presenter;

import com.benben.Base.BaseView;
import com.benben.mvp.impl.BaseMVPImpl;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 * 编辑 : yzhg
 * 时间 ：21:33-02-03 21:33
 * 包名 : com.benben.mvp.presenter
 * 描述 : 一句话描述
 */
public class BaseMVPPresenter extends CommonPresenter {


    public <T> void addGet2(String url, Map<String, Object> params, ICallback<T> listener) {
        addGet(url, params, listener);
    }

    public <T> void addPost2(String url, Map<String, Object> params, ICallback<T> listener) {
        addPost(url, params, listener);
    }

    public <T> void addJsonPost2(String url, Map<String, Object> params, ICallback<T> listener) {
        addJsonPost(url, params, listener);
    }


    public <T> void addGet2(String url, ICallback<T> listener) {
        addGet(url, new HashMap<>(), listener);
    }

    public <T> void addPost2(String url, ICallback<T> listener) {
        addPost(url, new HashMap<>(), listener);
    }

    public <T> void addJsonPost2(String url, ICallback<T> listener) {
        addJsonPost(url, new HashMap<>(), listener);
    }

    public <T> void addGet2(String url) {
        addGet(url, new HashMap<>(), new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    public <T> void addPost2(String url) {
        addPost(url, new HashMap<>(), new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    public <T> void addJsonPost2(String url) {
        addJsonPost(url, new HashMap<>(), new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
