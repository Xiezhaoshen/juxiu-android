package com.benben.network.noHttp.core;


import android.net.ParseException;

import com.benben.basecommon.bean.MessageEvent;
import com.benben.network.BuildConfig;
import com.benben.network.noHttp.ResultException;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.internal.$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.lxj.xpopup.widget.LoadingView;

import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.InterruptedIOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.ConnectException;
import java.net.UnknownHostException;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/**
 * @Author : Ben
 * @Time : On 2021/5/27 15:55
 * @Description : 网络请求回调
 */

public abstract class ICallback<T> implements Observer<Response<ResponseBody>> {

    public Type mType;
    public boolean isShowLoading = true;
    private boolean isShowErrorToast = true;
    private LoadingPopupView loading;

    public ICallback() {
        mType = getSuperclassTypeParameter(getClass());
        loading = new XPopup.Builder(ActivityUtils.getTopActivity())
                .hasBlurBg(false).hasShadowBg(false).asLoading("", com.benben.basecommon.R.layout.pop_loading_custom, LoadingPopupView.Style.Spinner);
        loading.show();
    }

    public ICallback(boolean isShowLoading, boolean isShowErrorToast) {
        this.isShowLoading = isShowLoading;
        this.isShowErrorToast = isShowErrorToast;
        mType = getSuperclassTypeParameter(getClass());
        if (isShowLoading) {
            loading = new XPopup.Builder(ActivityUtils.getTopActivity()).hasBlurBg(false).hasShadowBg(false).asLoading("", com.benben.basecommon.R.layout.pop_loading_custom, LoadingPopupView.Style.Spinner);
            loading.show();
        }
    }

    public ICallback(boolean isShowLoading) {
        this.isShowLoading = isShowLoading;
        mType = getSuperclassTypeParameter(getClass());
        if (isShowLoading) {
            loading = new XPopup.Builder(ActivityUtils.getTopActivity()).hasBlurBg(false).hasShadowBg(false).asLoading("", com.benben.basecommon.R.layout.pop_loading_custom, LoadingPopupView.Style.Spinner);
            loading.show();
        }
    }

    public static Type getSuperclassTypeParameter(Class<?> subclass) {
        Type superclass = subclass.getGenericSuperclass();
        if (superclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        ParameterizedType parameterized = (ParameterizedType) superclass;
        return $Gson$Types.canonicalize(parameterized.getActualTypeArguments()[0]);
    }

    @Override
    public void onNext(Response<ResponseBody> response) {
        if (response.code() == 200) {
            try {
                String result = response.body().string();
                if (result.contains("[]")) {
                    result = result.replace("[]", "null");
                }

                if (result.contains("\"data\":\"\"")) {
                    result = result.replace("\"data\":\"\"", "\"data\":null");
                }
                JSONObject data = new JSONObject(result);

                String code = data.getString(BuildConfig.HTTP_CODE_KEY);
                String msg = data.getString(BuildConfig.HTTP_MSG_KEY);

                if (code.equals(BuildConfig.HTTP_CODE_SUCCESS)) {

                    TypeToken typeToken = TypeToken.get(mType);
                    if (typeToken.getRawType().getName().equals("java.lang.String")) {
                        if (data.has("data")) {
                            onSuccess((T) data.get("data").toString());
                        }
                    } else {
                        if (data.has("data")) {
                            onSuccess((T) new Gson().fromJson(data.get("data").toString(), mType));
                        }
                    }
                } else {
                    if ("5".equals(code)) {
                        //余额不足，前往充值
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.RECHARGE_BALANCE_ERROR));
                    } else if ("100".equals(code)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.REAL_NAME_TIPS, msg));
                    } else {
                        if (isShowErrorToast) {
                            ToastUtils.showShort(msg);
                        }
                        onFail(code, msg);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                onFail("1000", "参数解析错误");
            }
        } else {
            onFail("1001", "参数解析错误");
        }
        if (isShowLoading && loading != null) {
            loading.dismiss();
            loading = null;
        }
    }


    @Override
    public void onError(Throwable e) {
        String errorString = e.getMessage();  //错误日志信息
        LogUtils.e("错误信息" + errorString);
        if (e instanceof HttpException) {   //HTTP  错误
            onException(ExceptionReason.BAD_NETWORK);
        } else if (e instanceof ConnectException || e instanceof UnknownHostException) {  //连接错误
            onException(ExceptionReason.CONNECT_ERROR);
        } else if (e instanceof InterruptedIOException) {  //连接超时
            onException(ExceptionReason.CONNECT_TIMEOUT);
        } else if (e instanceof JsonParseException
                || e instanceof JSONException
                || e instanceof ParseException) {  //解析异常
            onException(ExceptionReason.PARSE_ERROR);
        } else if (e instanceof ResultException) {  //解析异常
            onFail(((ResultException) e).getErrorCode(), e.getMessage());
        } else {
            onException(ExceptionReason.UNKNOWN_ERROR);  //未知错误
            onFail("", "未知错误");
        }
        if (isShowLoading && loading != null) {
            loading.dismiss();
            loading = null;
        }
    }

    private void onException(ExceptionReason reason) {
        switch (reason) {
            case CONNECT_ERROR:
                onFail("1002", "网络连接失败，请检查当前网络");
                break;
            case CONNECT_TIMEOUT:
                onFail("1003", "世界上最远的距离就是没网");
                break;
            case BAD_NETWORK:
                onFail("1004", "网络连接失败，请检查当前网络");
                break;
            case PARSE_ERROR:
                onFail("1005", "参数错误");
                break;
            case UNKNOWN_ERROR:
            default:
                onFail("1006", "未知错误");
                break;
        }
    }

    @Override
    public void onSubscribe(Disposable d) {

    }

    @Override
    public void onComplete() {
        if (isShowLoading && loading != null) {
            loading.dismiss();
            loading = null;
        }
    }

    public abstract void onSuccess(T response);

    public abstract void onFail(String errorCode, String errorMsg);

    /**
     * 采用枚举
     */
    public enum ExceptionReason {
        /**
         * 解析数据失败
         */
        PARSE_ERROR,
        /**
         * 网络问题
         */
        BAD_NETWORK,
        /**
         * 连接错误
         */
        CONNECT_ERROR,
        /**
         * 连接超时
         */
        CONNECT_TIMEOUT,
        /**
         * 未知错误
         */
        UNKNOWN_ERROR,
    }
}
