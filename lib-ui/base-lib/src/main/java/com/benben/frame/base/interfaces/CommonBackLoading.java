package com.benben.frame.base.interfaces;

/**
 * @Author yangxin
 * @Description 数据返回
 * @CreateTime 2021/6/7 14:08
 * @E-Mail try2017yx@163.com
 * @Version 1.0
 */
public interface CommonBackLoading<T> {

    /**
     * @param data
     * @return void
     * @author yangxin
     * @description 获取数据成功
     * @createTime 2021/6/7 11:50
     * @version 1.0
     */
    void getSucc(T data, boolean isLoading, Object o);

    /**
     * @param error
     * @return void
     * @author yangxin
     * @description 获取数据失败
     * @createTime 2021/6/7 11:50
     * @version 1.0
     */
    void getError(int code, String error, boolean isLoading, Object o);
}
