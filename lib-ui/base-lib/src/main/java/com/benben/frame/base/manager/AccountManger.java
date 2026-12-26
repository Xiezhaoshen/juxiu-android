package com.benben.frame.base.manager;


import com.benben.basecommon.BenBenTools;
import com.benben.frame.base.bean.UserInfo;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.SPStaticUtils;


/**
 * @Author : Ben
 * @Time : On 2021/6/9 10:59
 * @Description : AccountManger
 */

public class AccountManger {
    private static AccountManger instance;

    public AccountManger() {
    }

    /**
     * 创建一个单例类
     */
    public static AccountManger getInstance() {
        if (instance == null) {
            synchronized (AccountManger.class) {
                if (instance == null) {
                    instance = new AccountManger();
                }
            }
        }
        return instance;
    }

    /**
     * 保存userInfo
     *
     * @param info
     */
    public void setUserInfo(UserInfo info, String token) {
        SPStaticUtils.put("user_info", GsonUtils.toJson(info));
        setToken(token);
    }

    public void setUserInfo(UserInfo info) {
        SPStaticUtils.put("user_info", GsonUtils.toJson(info));
    }

    /**
     * 获取userInfo
     *
     * @return
     */
    public UserInfo getUserInfo() {
        String json = SPStaticUtils.getString("user_info");
        UserInfo userInfo = GsonUtils.fromJson(json, UserInfo.class);
        if (userInfo == null) {
            userInfo = new UserInfo();
        }
        return userInfo;
    }


    /**
     * 保存phone
     *
     * @param phone
     */
    public void setPhone(String phone) {
        getUserInfo().userSetPhone(phone);
    }

    /**
     * 获取phone
     *
     * @return
     */
    public String getPhone() {

        return getUserInfo().userPhone();
    }

    public void setAudioChatTime(String time) {
        SPStaticUtils.put("audioChatTime", time);
    }

    public String getAudioChatTime() {
        return SPStaticUtils.getString("audioChatTime", "5");
    }

    /**
     * 设置语言偏好
     *
     * @param name
     */
    public void setLanguageLike(String name) {
        SPStaticUtils.put("language_like", name);
    }

    /**
     * 获取语言偏好
     *
     * @return
     */
    public String getLanguageLike() {
        return SPStaticUtils.getString("language_like", "zh");
    }

    /**
     * 设置语言偏好
     *
     * @param name
     */
    public void setLanguageLikeName(String name) {
        SPStaticUtils.put("language_like_name", name);
    }

    /**
     * 获取语言偏好
     *
     * @return
     */
    public String getLanguageLikeName() {
        return SPStaticUtils.getString("language_like_name", "中文");
    }

    /**
     *
     */
    public String getUserId() {
        return getUserInfo().userID();
    }


    /**
     * @return
     */
    public String getUserName() {
        return getUserInfo().userName();
    }


    /**
     * @param name
     */
    public void setUserName(String name) {
        getUserInfo().userSetName(name);
    }

    /**
     * 清除登录信息
     */
    public void clearUserInfo() {
        SPStaticUtils.put("user_info", "");
        setToken("");
    }

    /**
     * 是否登录
     *
     * @return
     */
    public boolean isLogin() {
        UserInfo userInfo = getUserInfo();
        if (userInfo != null && !BenBenTools.isStringEmpty(userInfo.getUserId()) && !BenBenTools.isStringEmpty(userInfo.userToken())) {
            return true;
        }
        return false;
    }

    /**
     * 退出登录
     */
    public void logout() {
        clearUserInfo();

    }

    public void setToken(String token) {
        SPStaticUtils.put("MY_TOKEN", "" + token);
    }

    public String getUserToken() {
        return SPStaticUtils.getString("MY_TOKEN", "");
    }

}
