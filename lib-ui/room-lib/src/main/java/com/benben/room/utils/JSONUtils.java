package com.benben.room.utils;

import android.text.TextUtils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * 功能:fastjson 开源类库再封装
 * <p>
 * zjn 2015-11-6
 */
public class JSONUtils {
    /**
     * 按章节点得到相应的内容
     *
     * @param jsonString json字符串
     * @param note       节点
     * @return 节点对应的内容
     */
    public static String getNoteJson(String jsonString, String note) {
        if (!TextUtils.isEmpty(jsonString) && !TextUtils.isEmpty(note)) {
            JSONObject object = JSONObject.parseObject(jsonString);
            return object.getString(note);
        }
        return null;

    }

    /**
     * 获取int节点
     * @param jsonString
     * @param note
     * @return
     */
    public static int getIntNoteJson(String jsonString, String note) {
        if (!TextUtils.isEmpty(jsonString) && !TextUtils.isEmpty(note)) {
            JSONObject object = JSONObject.parseObject(jsonString);
            return object.getInteger(note);
        }
        return -1;

    }

    /**
     * 把相对应节点的内容封装为对象
     *
     * @param jsonString json字符串
     * @param beanClazz  要封装成的目标对象
     * @return 目标对象
     */
    public static <T> T parserObject(String jsonString, String note,
                                     Class<T> beanClazz) {
        if (jsonString != null) {
            String noteJson = getNoteJson(jsonString, note);
            T object = JSON.parseObject(noteJson, beanClazz);
            return object;
        }
        return null;
    }

    /**
     * 按照节点得到节点内容，转化为一个数组
     *
     * @param jsonString json字符串
     * @param beanClazz  集合里存入的数据对象
     * @return 含有目标对象的集合
     */
    public static <T> List<T> parserArray(String jsonString, String note,
                                          Class<T> beanClazz) {
        if (!TextUtils.isEmpty(jsonString) && !TextUtils.isEmpty(note)) {
            List<T> objects = new ArrayList<T>();
            String noteJson = getNoteJson(jsonString, note);
            if (!TextUtils.isEmpty(noteJson)) {
                objects = JSON.parseArray(noteJson, beanClazz);
            } else {
                return null;
            }

            return objects;
        }
        return null;
    }

    /**
     * 把对象转化为json字符串
     *
     * @param obj 要转化的对象
     * @return 返回json字符串
     */
    public static String toJsonString(Object obj) {
        if (obj != null) {
            return JSON.toJSONString(obj);
        } else {
            throw new RuntimeException("object is not null");
        }
    }

    /**
     *
     * @param obj
     * @param cls
     * @param <T>
     * @return
     */
    public static <T> List<T> getListFormObj(Object obj,Class<T> cls){
        List<T> beanList = new ArrayList<>();
        String jsonStr = gson.toJson(obj);
        JsonParser parser = new JsonParser();
        JsonElement element = parser.parse(jsonStr);
        if (element.isJsonObject()) {
            // 把JsonElement对象转换成JsonObject
            T bean = gson.fromJson(element, cls);
            beanList.add(bean);
        } else if (element.isJsonArray()) {
            Type type = new TypeToken<List<T>>() {}.getType();
            List<T> list = gson.fromJson(element,type);
            beanList.addAll(list);
        } else {
            return null;
        }

        return beanList;
    }

    /**
     *
     * @param obj
     * @param cls
     * @param <T>
     * @return
     */
    public static <T> T getObjFormList(Object obj,Class<T> cls){
        String jsonStr = gson.toJson(obj);
        JsonParser parser = new JsonParser();
        JsonElement element = parser.parse(jsonStr);
        T bean;
        if (element.isJsonObject()) {
            // 把JsonElement对象转换成JsonObject
            bean = gson.fromJson(element, cls);
        } else if (element.isJsonArray()) {
            return null;
        } else {
            return null;
        }

        return bean;
    }

    private static Gson gson = null;
    static {
        if (gson == null) {
            gson = new Gson();
        }
    }

    public static String toJsonStr(Object obj) {
        return gson.toJson(obj);
    }

    public static <T> T jsonString2Bean(String jsonString, Class<T> beanClazz) {
        T object = null;
        if (jsonString == null) {
            return null;
        }
        object = JSON.parseObject(jsonString, beanClazz);
        return object;
    }

    /**
     * 把jsonString转化为多个bean对象数组
     *
     * @param jsonString
     * @param beanClazz
     * @return
     */
    public static <T> List<T> jsonString2Beans(String jsonString,
                                               Class<T> beanClazz) {
        if (jsonString == null || jsonString.length() <= 0) {
            return null;
        }
        List<T> objects = new ArrayList<T>();
        objects = JSON.parseArray(jsonString, beanClazz);
        return objects;
    }

    public static <T> T parseObject(String str, Class<T> clazz) {
        return gson.fromJson(str,clazz);
    }

    public static <T> T parseObject(Object object, Class<T> clazz) {
        return gson.fromJson(toJsonStr(object),clazz);
    }

    public static <T> T parseBean(String str, Type type) {
        return gson.fromJson(str,type);
    }
}
