package com.benben.network;

import android.app.Activity;

import com.benben.network.noHttp.core.NoHttpRequestImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author : Ben
 * @Time : On 2021/5/27 13:47
 * @Description : 网络请求入口
 */
public class ProRequest {

    public static RequestBuilder get(Activity context) {
        return new RequestBuilder(context);
    }

    public final static class RequestBuilder {

        //Retrofit总路径
        public String BASE_URL = (BuildConfig.DEBUG ? BuildConfig.HOST_TEST : BuildConfig.HOST) + BuildConfig.PATH;
        public long readTimeOut;
        public long connectTimeOut;

        public Map<String, Object> params;
        public Map<String, List<String>> images;
        public Map<String, String> signImage;
        public Map<String, Object> header;
        public String mUrl;
        public boolean isLoading;
        public Activity mContext;
        public String mLoadingMessage;

        private RequestBuilder(Activity context) {
            mContext = context;
            params = new HashMap<>();
            images = new HashMap<>();
            signImage = new HashMap<>();
            //  header = NetSetting.getInstance().getHeaders();
        }

        public RequestBuilder setBaseUrl(String baseUrl) {
            this.BASE_URL = baseUrl;
            return this;
        }

        /**
         * 作 者: yzhg
         * 历 史: (版本) 1.0
         * 描 述: 设置读取时间
         */
        public RequestBuilder setReadTimeOut(long readTimeOut) {
            this.readTimeOut = readTimeOut;
            return this;
        }

        /**
         * 作 者: yzhg
         * 历 史: (版本) 1.0
         * 描 述: 设置连接超时时间
         */
        public RequestBuilder setConnectTimeOut(long connectTimeOut) {
            this.connectTimeOut = connectTimeOut;
            return this;
        }

        /**
         * 作 者: yzhg
         * 历 史: (版本) 1.0
         * 描 述: 设置网络读取时间和网络超时时间  优先级高
         *
         * @param readTimeOut    网络读取时间
         * @param connectTimeOut 网络超时时间
         */
        public RequestBuilder setReadAndConnectTimeOut(long readTimeOut, long connectTimeOut) {
            this.readTimeOut = readTimeOut;
            this.connectTimeOut = connectTimeOut;
            return this;
        }

        /**
         * 设置请求地址
         *
         * @param url
         * @return
         */
        public RequestBuilder setUrl(String url) {
            mUrl = url;
            return this;
        }

        /**
         * 是否需要loading，默认不展示
         *
         * @param loading
         * @return
         */
        public RequestBuilder setLoading(boolean loading) {
            isLoading = loading;
            return this;
        }

        /**
         * loading文案
         *
         * @param msg
         * @return
         */
        public RequestBuilder setLoadingMessage(String msg) {
            mLoadingMessage = msg;
            return this;
        }

        /**
         * 添加header
         *
         * @param key
         * @param value
         * @return
         */
        public RequestBuilder addHeader(String key, Object value) {
            if (header == null) {
                header = new HashMap<>();
            }
            header.put(key, value);
            return this;
        }

        /**
         * 添加多个参数
         *
         * @param map
         * @return
         */
        public RequestBuilder addParams(Map<String, Object> map) {
            params = map;
            return this;
        }

        /**
         * 添加单个参数
         *
         * @param key
         * @param value
         * @return
         */
        public RequestBuilder addParam(String key, Object value) {
            if (value == null) {
                return this;
            }
            if (params == null) {
                params = new HashMap<>();
            }
            params.put(key, value);
            return this;
        }

        /**
         * 上传单张图片
         *
         * @param key
         * @param value
         * @return
         */
        public RequestBuilder upLoadImage(String key, String value) {
            List<String> list = new ArrayList<>();
            list.add(value);
            images.put(key, list);
            return this;
        }

        /**
         * 上传多张图片
         *
         * @param map
         * @return
         */
        public RequestBuilder upLoadImages(Map<String, List<String>> map) {
            images = map;
            return this;
        }

        /**
         * 上传单张图片
         *
         * @return
         */
        public RequestBuilder upLoadImage(Map<String, String> map) {
            signImage = map;
            return this;
        }

        public NoHttpRequestImpl build() {
            return new NoHttpRequestImpl(this);
        }
    }
}
