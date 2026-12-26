package com.benben.network.noHttp.core;


import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;

import com.benben.network.AppendHeadParamInterceptor;
import com.benben.network.ProRequest;
import com.benben.network.ResponseLogInterceptor;
import com.benben.network.api.ApiService;
import com.benben.network.noHttp.AiHttpTokenInterceptor;
import com.benben.network.noHttp.NoBodyConvertFactory;
import com.benben.network.noHttp.ResponseConverterFactory;
import com.blankj.utilcode.util.ActivityUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import com.uber.autodispose.AutoDispose;
import com.uber.autodispose.android.lifecycle.AndroidLifecycleScopeProvider;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * @Author : Ben
 * @Time : On 2021/5/27 15:17
 * @Description : 网络请求实现
 */
public class NoHttpRequestImpl extends AbstractRequest {
    private ProRequest.RequestBuilder requestBuilder;

    public NoHttpRequestImpl(ProRequest.RequestBuilder requestBuilder) {
        this.requestBuilder = requestBuilder;
    }

    @Override
    public void getAsync(ICallback listener) {
        getAsync(false, listener);
    }

    @Override
    public void getAsync(boolean brackets, ICallback listener) {
        createRetrofit().create(ApiService.class).getRx(requestBuilder.mUrl,requestBuilder.params)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .as(AutoDispose.<Response<ResponseBody>>autoDisposable(AndroidLifecycleScopeProvider.from((AppCompatActivity)requestBuilder.mContext, Lifecycle.Event.ON_DESTROY)))
                .subscribe(listener);
    }


    /**
     * 创建Retrofit
     */
    private Retrofit createRetrofit() {
        Gson gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").serializeNulls().create();
        return new Retrofit.Builder()
                .baseUrl(requestBuilder.BASE_URL)
                .client(getOkHttpClient())
                .addConverterFactory(NoBodyConvertFactory.create())
                .addConverterFactory(ResponseConverterFactory.create(gson))
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .build();
    }


    /**
     * 作 者: yzhg
     * 历 史: (版本) 1.0
     * 描 述: 创建OkHttpClient
     */
    private OkHttpClient getOkHttpClient() {
       // File cacheFile = new File(context.getCacheDir(), cachePath);
      //  Cache cache = new Cache(cacheFile, cacheTime);
        OkHttpClient.Builder build = new OkHttpClient.Builder();
        build.addInterceptor(new ResponseLogInterceptor());
        build.addInterceptor(new AppendHeadParamInterceptor());
        build.addInterceptor(new AiHttpTokenInterceptor());
//        build.addNetworkInterceptor(new HttpCacheInterceptor());
        build.readTimeout(requestBuilder.readTimeOut, TimeUnit.MILLISECONDS);
        build.connectTimeout(requestBuilder.connectTimeOut, TimeUnit.MILLISECONDS);
       // build.cache(cache);
        return build.build();
    }


    @Override
    public void postAsync(ICallback listener) {
        postAsync(false, listener);
    }

    @Override
    public void postAsync(boolean brackets, ICallback listener) {
        createRetrofit().create(ApiService.class).postRx(requestBuilder.mUrl,requestBuilder.params)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .as(AutoDispose.<Response<ResponseBody>>autoDisposable(AndroidLifecycleScopeProvider.from((AppCompatActivity) requestBuilder.mContext, Lifecycle.Event.ON_DESTROY)))
                .subscribe(listener);
    }


    @Override
    public void postBodyAsync(ICallback listener) {
        String jsonString = new Gson().toJson(requestBuilder.params);
        RequestBody requestBody = RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), jsonString);
        createRetrofit().create(ApiService.class).postPay(requestBuilder.mUrl,requestBody)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .as(AutoDispose.<Response<ResponseBody>>autoDisposable(AndroidLifecycleScopeProvider.from((AppCompatActivity)requestBuilder.mContext, Lifecycle.Event.ON_DESTROY)))
                .subscribe(listener);
    }

    @Override
    public void uploadFiles(ICallback listener) {
        Map<String, List<String>> imgInfo = requestBuilder.images;
        List<MultipartBody.Part> partList = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : imgInfo.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            for (String imgPath : value) {
                File file = new File(imgPath);
                RequestBody requestBody = RequestBody.create(MediaType.parse("multipart/form-data"), file);
                MultipartBody.Part body = MultipartBody.Part.createFormData(key, file.getName(), requestBody);
                partList.add(body);
            }

        }
        createRetrofit().create(ApiService.class).uploadMoreImage(requestBuilder.mUrl,partList)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .as(AutoDispose.<Response<ResponseBody>>autoDisposable(AndroidLifecycleScopeProvider.from((AppCompatActivity)requestBuilder.mContext, Lifecycle.Event.ON_DESTROY)))
                .subscribe(listener);
    }

    @Override
    public void uploadSingleFiles(ICallback listener) {
        Map<String, String> imgInfo = requestBuilder.signImage;
        String firstKey = imgInfo.keySet().iterator().next();
        String value = imgInfo.get(firstKey);
        if (value != null) {
            File file = new File(value);
            RequestBody requestBody = RequestBody.create(MediaType.parse("multipart/form-data"), file);
            MultipartBody.Part body = MultipartBody.Part.createFormData(firstKey, file.getName(), requestBody);
            createRetrofit().create(ApiService.class).uploadImage(requestBuilder.mUrl, body)
                    .subscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
                    .as(AutoDispose.<Response<ResponseBody>>autoDisposable(AndroidLifecycleScopeProvider.from((AppCompatActivity) requestBuilder.mContext, Lifecycle.Event.ON_DESTROY)))
                    .subscribe(listener);
        }
    }


}
