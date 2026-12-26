package com.benben.network.noHttp.bean;

import java.io.Serializable;

/**
 * @Author : Ben
 * @Time : On 2021/5/27 13:26
 * @Description : response 基础父类
 */
public class BaseResponse implements Serializable {
    public int code;
    public String msg;
    public String time;
}
