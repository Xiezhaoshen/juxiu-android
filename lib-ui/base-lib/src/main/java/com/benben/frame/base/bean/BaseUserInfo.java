package com.benben.frame.base.bean;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.benben.frame.base.manager.AccountManger;
import com.blankj.utilcode.util.SPUtils;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/29
 * Time: 11:00
 * 项目名称：base-demo
 * 类名称：用户
 */
public interface BaseUserInfo {


    String userID();

    String userName();

    String userPhone();

    String userVIPLogo();

    String userShowID();

    String userHeader();

    String userBirthday();

    String userSign();

    String userSex();

    String userEmail();

    int userRole();

    boolean userIsSetPayPassword();

    void userSetPayPassword(int status);

    void userSetName(String name);

    void userSetSex(int sex);

    void userSetPhone(String phone);

    void userSetEmail(String phone);

    void userSetSign(String phone);

    default String userToken() {
        return AccountManger.getInstance().getUserToken();
    }

    ;
}
