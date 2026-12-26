package com.benben.frame.user;


import com.benben.frame.base.app.BaseRequestApi;

/**
 * @Author : Ben
 * @Time : On 2021/7/22 13:51
 * @Description : 用户模块接口配置
 */
public class UserRequestApi extends BaseRequestApi {


    /**
     * 修改个人资料
     */
    public static final String URL_EDIT_USER_INFO = "system/user/edit";
    /**
     * 获取个人资料
     */
    public static final String URL_USER_INFO = "system/user/detail";
    public static final String URL_USER_CERTIFICATION = "user/userAuthentication";
    public static final String URL_USER_CERTIFICATION_INFO = "user/userAuthenticationInfo";

}
