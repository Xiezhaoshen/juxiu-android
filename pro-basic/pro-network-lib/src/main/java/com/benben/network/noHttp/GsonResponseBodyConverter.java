package com.benben.network.noHttp;

import com.benben.network.BuildConfig;
import com.google.gson.Gson;
import java.io.IOException;
import java.lang.reflect.Type;

import okhttp3.ResponseBody;
import retrofit2.Converter;

/*
 * 操作人 :  Administrator
 * 时  间 :  2019/9/4 0004
 * 描  述 :
 */public class GsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private final Gson gson;
    private final Type type;


    public GsonResponseBodyConverter(Gson gson, Type type) {
        this.gson = gson;
        this.type = type;
    }

    @Override
    public T convert(ResponseBody value) throws IOException {

        String response = value.string();
        //先将返回的json数据解析到Response中，如果code==200，则解析到我们的实体基类中，否则抛异常
        AiHttpTokenInterceptor.RequestCode result = gson.fromJson(response, AiHttpTokenInterceptor.RequestCode.class);
        if (result.getCode() == BuildConfig.HTTP_CODE_SUCCESS) {
            //0000的时候就直接解析，不可能出现解析异常。因为我们实体基类中传入的泛型，就是数据成功时候的格式
            return gson.fromJson(response, type);
        } else {
            //抛一个自定义ResultException 传入失败时候的状态码，和信息
            throw new ResultException(result.getCode(), result.getMsg());
        }
    }
}