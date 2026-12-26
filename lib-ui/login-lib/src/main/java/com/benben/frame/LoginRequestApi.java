package com.benben.frame;


import com.benben.frame.base.app.BaseRequestApi;

/**
 * @Author : Ben
 * @Time : On 2021/7/22 13:51
 * @Description : 登录模块接口配置
 */
public class LoginRequestApi extends BaseRequestApi {
    /**
     * 手机密码登录
     */
    public static final String URL_LOGIN = "user/login";


    /**
     * 验证码登录
     */
    public static final String URL_LOGIN_CODE = "user/loginForCaptcha";

    /**
     * 注册
     */
    public static final String URL_REGISTER = "user/register";


    /**
     * 三方登录
     */
    public static final String URL_BIND_PHONE = "user/bindOpenId";

    public static final String URL_SOCIAL_LOGIN = "user/mobileThirdLogin";
    //随机姓名
    public static final String RANDOM_USER_NAME= "random/randomNickname/getRandomNickname";

    //随机头像
    public static final String RANDOM_USER_AVATAR = "user/randomAvatar";

    //性格标签列表
    public static final String URL_CHARACTER_TAG = "user/queryCharacterTag";

    //喜欢的声音标签列表
    public static final String URL_FAVORITE_TAG = "user/queryFavoriteSoundTag";


    //用户实名信息认证申请
    public static final String URL_ID_APPLY = "user/userRealName/userCertificationRealInfoApply";

    //兴趣标签
    public static final String URL_INTEREST = "user/queryInterestTag";



}
