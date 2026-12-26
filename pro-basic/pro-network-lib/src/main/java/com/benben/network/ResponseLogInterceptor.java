package com.benben.network;


import com.benben.basecommon.common.LogTools;
import com.blankj.utilcode.util.LogUtils;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

/**
 * author : yzhg
 * 包名: com.benben.base.http
 * 时间: 2023-03-07 18:48
 * 描述：
 */
public class ResponseLogInterceptor implements Interceptor {

    /**
     * 获取网络数据是，找到此信息即可获知，
     */
    private static final String TAG = "------  OkHttp  ------";

    //Request{method=GET, url=http://web01.frp.glh.red/tremblePicture-server/api/v1/goods/queryByKeywords?pageNo=1&shopId=&type=0&keyWords=%E7%9B%8A%E6%AC%A3%E7%89%99%E8%86%8F%E4%BA%AE%E7%99%BD%E6%B8%85%E7%81%AB%E8%84%B1%E6%B8%8D180g%286%E6%94%AF&pageSize=10&sortType=1, headers=[TOKEN:eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJleHAiOjE2ODA1ODc1NjgsInVzZXJJZCI6ImZmODA4MDgxODZhMGVmM2EwMTg2YTBlZjNhODgwMDAwIn0.00C_P_lmwRAIPWokIdGenm3icN6W8T12DkO6eP8dvpo, version:1.1.0, device:0, deviceId:, sendTime:1680071364117], tags={class retrofit2.Invocation=com.benben.base.http.HttpService.queryGet() [tremblePicture-server/api/v1/goods/queryByKeywords, {pageNo=1, shopId=, type=0, keyWords=益欣牙膏亮白清火脱渍180g(6支, pageSize=10, sortType=1}]}}
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        Response response = chain.proceed(request);

        String requestStr = request.toString();
        int indexOf = requestStr.indexOf("tags=");
        if (indexOf > 0) {
            String requestParams = requestStr.substring(indexOf);
            int indexOf1 = requestParams.indexOf(", ");
            if (indexOf1 > 0) {
                String requestParams2 = requestParams.substring(indexOf1);
                LogUtils.e(TAG, "=== OkHttp-请求参数   =  : " + requestParams2);
            }
        }
        LogUtils.e( "=== OkHttp-url      =  : " + request.url(),
                "=== OkHttp-method   =  : " + request.method()
                , "=== OkHttp-headers  =  : " + request.headers()
//                , "=== OkHttp-body     =  : " + request.body()
//                , "=== OkHttp-code     =  : " + response.code()
//                , "=== OkHttp-message  =  : " + response.message()
                , "=== OkHttp-protocol =  : " + response.protocol());


        if (request.body() != null) {
            printParams(request.body());
        }
        if (response.body() != null && response.body().contentType() != null) {
            MediaType mediaType = response.body().contentType();
            String string = response.body().string();
            LogTools.e(TAG, "=== OkHttp === mediaType =  :  " + mediaType.toString());
//            LogTools.e(TAG, "=== OkHttp === string    =  : " + string);
            LogTools.e("=== OkHttp-body     =  : " + string);
            ResponseBody responseBody = ResponseBody.create(mediaType, string);
            return response.newBuilder().body(responseBody).build();
        } else {
            return response;
        }
    }

    /**
     * 打印请求头
     *
     * @param request 请求的对象
     */
    private String getRequestHeaders(Request request) {
        String str = "";
        if (request == null) {
            return str;
        }
        Headers headers = request.headers();
        if (headers == null) {
            return str;
        }
        return headers.toString();
    }

    /**
     * 打印请求消息
     *
     * @param request 请求的对象
     */
    private String getRequestInfo(Request request) {
        String str = "";
        if (request == null) {
            return str;
        }
        RequestBody requestBody = request.body();
        if (requestBody == null) {
            return str;
        }
        try {
            Buffer bufferedSink = new Buffer();
            requestBody.writeTo(bufferedSink);
            Charset charset = Charset.forName("utf-8");
            str = bufferedSink.readString(charset);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return str;
    }


    private void printParams(RequestBody body) {
        Buffer buffer = new Buffer();
        try {
            body.writeTo(buffer);
            Charset charset = StandardCharsets.UTF_8;
            MediaType contentType = body.contentType();
            if (contentType != null) {
                charset = contentType.charset(StandardCharsets.UTF_8);
            }
            String params = buffer.readString(charset);
            LogTools.e( "body    =  : " + params);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}