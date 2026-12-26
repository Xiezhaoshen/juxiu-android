package com.phyl.app.frame.presenter;


/**
 * @Author : Ben
 * @Time : On 2021/5/28 10:02
 * @Description : ITestNetView
 */
public interface IAgreementView {
    /**
     * 测试网络请求回调
     *
     * @param resp
     */

    void agreementCallBack(String response, String name);
}
