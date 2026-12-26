package com.benben.network.noHttp;

import android.text.TextUtils;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.basecommon.common.GsonTools;
import com.benben.network.BuildConfig;

import org.greenrobot.eventbus.EventBus;

import java.io.IOException;
import java.nio.charset.Charset;

import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;

/**
 * Created by yzhg on 2018/5/30 0030.
 * 用一句话描述该类的用处:  Token拦截器
 * <p>
 * {"code":"0","msg":"token失效,请重新登录","ismsg":4,"msgpos":0}
 */
public class AiHttpTokenInterceptor implements Interceptor {

    private static final Charset UTF_8 = Charset.forName("UTF-8");

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        Response originalResponse = chain.proceed(request);
        ResponseBody responseBody = originalResponse.body();
        BufferedSource source = responseBody.source();
        // Buffer the entire body.
        source.request(Long.MAX_VALUE);
        Buffer buffer = source.getBuffer();
        Charset charset = UTF_8;
        MediaType contentType = responseBody.contentType();
        if (contentType != null) {
            charset = contentType.charset(UTF_8);
        }
        String content = buffer.clone().readString(charset);

        if (content == null) {
            return originalResponse;
        }

        if (!content.contains("data") || !content.contains(BuildConfig.HTTP_MSG_KEY) || !content.contains(BuildConfig.HTTP_CODE_KEY)) {
            return originalResponse;
        }
        String code = GsonTools.getNoteJson(content, BuildConfig.HTTP_CODE_KEY);
        if (TextUtils.isEmpty(code)) {
            return originalResponse;
        }

        if (code.equals(BuildConfig.HTTP_CODE_EXPIRE) ) {
            EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_SIGN));
        }



        return originalResponse;
    }



    /**
     * 判断是否在黑名单
     */
    private boolean isBlacklist(RequestCode requestCode) {
        if ("0".equals(requestCode.code)) {
            if (requestCode.ismsg == 5) {
                return true;
            }
        }
        return false;
    }

    class RequestCode {
        private String code;
        private String msg;
        private int ismsg;


        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public int getIsmsg() {
            return ismsg;
        }

        public void setIsmsg(int ismsg) {
            this.ismsg = ismsg;
        }

        public String getCode() {
            return code == null ? "" : code;
        }

        public void setCode(String code) {
            this.code = code == null ? "" : code;
        }
    }


}
