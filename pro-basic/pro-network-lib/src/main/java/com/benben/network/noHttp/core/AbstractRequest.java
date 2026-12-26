package com.benben.network.noHttp.core;

/**
 * @Author : Ben
 * @Time : On 2021/5/27 15:14
 * @Description : 网络请求实现抽象类
 */
public abstract class AbstractRequest {
    /**
     * get
     *
     * @param listener
     */
    public abstract void getAsync(ICallback listener);

    /**
     * @param brackets 是否处理中括号问题
     * @param listener
     * @return void
     * @author yangxin
     * @description
     * @createTime 2021/12/20 15:15
     * @version 1.0
     */
    public abstract void getAsync(boolean brackets, ICallback listener);

    /**
     * post
     *
     * @param listener
     */
    public abstract void postAsync(ICallback listener);

    /**
     * @param brackets 是否处理中括号问题
     * @param listener
     * @return void
     * @author yangxin
     * @description
     * @createTime 2021/7/9 10:23
     * @version 1.0
     */
    public abstract void postAsync(boolean brackets, ICallback listener);

    /**
     * post-body
     *
     * @param listener
     */
    public abstract void postBodyAsync(ICallback listener);

    /**
     * 上传图片
     *
     * @param listener
     */
    public abstract void uploadFiles(ICallback listener);
    public abstract void uploadSingleFiles(ICallback listener);
}
