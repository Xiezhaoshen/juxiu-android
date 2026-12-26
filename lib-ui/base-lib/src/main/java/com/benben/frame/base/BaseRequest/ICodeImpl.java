package com.benben.frame.base.BaseRequest;

/**
 * @Author : Ben
 * @Time : On 2021/7/1 10:29
 * @Description : ICodeImpl
 */
public interface ICodeImpl {
    /**
     * 获取验证码
     * @param mobile
     * @param type
     */
    void codeRequest(String mobile, String type,String auth_type);

    /**
     *校验验证码
     * @param mobile
     */
    void checkCode(String mobile, String code, String type);
}
