package com.benben.network;

import android.text.TextUtils;

import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SPStaticUtils;

import java.io.IOException;

import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;

/**
 * author ${水木科技 - yzhg} on 2018/3/15.
 * <p>
 * describe:
 * 用于添加统一的Token和UserId  13523869320
 */

public class AppendHeadParamInterceptor implements Interceptor {

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();

        Headers.Builder builder = request.headers().newBuilder();
        Headers newHeader = builder
                .add(BuildConfig.TOKEN_KEY, SPStaticUtils.getString("MY_TOKEN",""))
                .add("type","Android")
                .add("version", AppUtils.getAppVersionName())
                .add("versionNum", AppUtils.getAppVersionCode()+"")
                .build();

        LogUtils.e(newHeader.toString());
       HttpUrl.Builder httpUrl = request.url().newBuilder();
       HttpUrl url = httpUrl
               .addQueryParameter(BuildConfig.TOKEN_KEY, SPStaticUtils.getString("MY_TOKEN",""))
               .addQueryParameter("type","Android")
               .addQueryParameter("version", AppUtils.getAppVersionName())
               .addQueryParameter("versionNum", AppUtils.getAppVersionCode()+"")
               .build();

       Request.Builder requestBuilder = request.newBuilder();
        /**
         * if(canInjectIntoBody(request)){
            FormBody.Builder formBodyBuilder = new FormBody.Builder();
            formBodyBuilder.add("Token", SConstant.getToken());
            formBodyBuilder.add("UserId3", SConstant.getUserId());
            RequestBody formBody = formBodyBuilder.build();
            String postBodyString = bodyToString(request.body());
            postBodyString += ((postBodyString.length() > 0) ? "&" : "") + bodyToString(formBody);
            requestBuilder.post(RequestBody.create(MediaType.parse("application/x-www-form-urlencoded;charset=UTF-8"), postBodyString));
        }*/
        Request build = requestBuilder.headers(newHeader)
               // .url(url)
                .build();

        return chain.proceed(build);
    }

    private boolean canInjectIntoBody(Request request) {
        if (request == null) {
            return false;
        }
        if (!TextUtils.equals(request.method(), "POST")) {
            return false;
        }
        RequestBody body = request.body();
        if (body == null) {
            return false;
        }
        MediaType mediaType = body.contentType();
        if (mediaType == null) {
            return false;
        }
        if (!TextUtils.equals(mediaType.subtype(), "x-www-form-urlencoded")) {
            return false;
        }
        return true;
    }

    private String bodyToString(final RequestBody request) {
        try {
            final RequestBody copy = request;
            final Buffer buffer = new Buffer();
            if (copy != null) {
                copy.writeTo(buffer);
            } else {
                return "";
            }
            return buffer.readUtf8();
        } catch (final IOException e) {
            return "did not work";
        }
    }
}
