package com.benben.network;

import com.benben.basecommon.bean.MessageEvent;

import org.greenrobot.eventbus.EventBus;

import java.io.Serializable;

/**
 * @Author : Ben
 * @Time : On 2021/5/27 13:26
 * @Description : response 基础父类
 */
public class MyBaseResponse<T> implements Serializable {
    public int code;
    public String msg;
    public String time;
    public T data;

    public boolean isSucc() {
        return code == 1;
    }
    public boolean isLogin(){
        if(code == -201){
            EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN));
            return false;
        }
        return true;
    }
}
