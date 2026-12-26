package com.benben.frame.base.BaseRequest;


import android.app.Activity;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatTextView;

import com.benben.frame.base.BuildConfig;
import com.benben.frame.base.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.presenter.BaseMVPPresenter;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.CustomTimeDeadTextView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author : Ben
 * @Time : On 2021/7/1 10:28
 * @Description : LoginPresenter
 */
public class CodePresenter {
    private  TextView code;
    private  CustomTimeDeadTextView getCode;
    private  BaseMVPPresenter mPresenter;
    private static CodePresenter utils;
    public static CodePresenter getInstance() {
        synchronized (CodePresenter.class) {
            if (utils == null) {
                utils = new CodePresenter();
            }
        }

        return utils;
    }

    public  void init(BaseMVPPresenter mPresenter, EditText code, CustomTimeDeadTextView getCode) {
        this.mPresenter = mPresenter;
        this.code = code;
        this.getCode = getCode;
    }


    public void codeRequest(String mobile, String type) {
        if(mPresenter==null||getCode == null){
            return;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("mobile",mobile);
        params.put("event", getCodeType(type));
        mPresenter.addPost2(BaseRequestApi.URL_CODE,params, new ICallback<String>(true) {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort(mPresenter.context.getResources().getString(R.string.send_code_success));
                if(getCode!=null) getCode.startTimeDead();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    // 校验验证码
    public void checkCode(String mobile, String code, String type, ICallback<String> listener) {
        if(mPresenter==null||code == null ||getCode == null){
            return;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("mobile",mobile);
        //1=注册(未注册手机号),2=忘记密码(已经注册的手机号),3=短信登录,4修改手机号5绑定手机号
        params.put("event", getCodeType(type));
        params.put("captcha", code);
        mPresenter.addGet2(BaseRequestApi.URL_CHECK,params, listener);

    }

    public static String getCodeType(String type) {
        //1=注册(未注册手机号),2=忘记密码(已经注册的手机号),3=短信登录,4修改手机号5绑定手机号 6支付密码 7修改密码 8 提现绑定 9邮箱修改密码 10 邮箱换邦
        //短信登录:login、注册:register、忘记密码:forget、修改密码:changePwd、修改支付密码:changePayPwd、修改手机号:changePhone、三方登录:bindThird
        String str = "";
        switch (type) {
            case "1":
                str = "register";
                break;
            case "2":
                str = "forget";
                break;
            case "3":
                str = "login";
                break;
            case "4":
                str = "changePhone";
                break;
            case "5":
                str = "bindThird";
                break;
            case "6":
                str = "changePayPwd";
                break;
            case "7":
                str = "changePwd";
                break;
            case "8":
                str = "bindWithdraw";
                break;
            case "9"://邮箱修改密码
                str = "";
                break;
            case "10"://邮箱换邦
                str = "";
                break;
            case "11":
                str = "verifyPhone";
                break;
        }
        return str;
    }
}
