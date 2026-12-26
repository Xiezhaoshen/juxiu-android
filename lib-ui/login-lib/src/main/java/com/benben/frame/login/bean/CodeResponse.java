package com.benben.frame.login.bean;

import com.benben.network.noHttp.bean.BaseResponse;

import java.io.Serializable;

/**
 * @Author : Ben
 * @Time : On 2021/7/1 10:44
 * @Description : CodeResponse
 */
public class CodeResponse extends BaseResponse {
    public String data;

    public class CodeData implements Serializable {
        public String code;
    }
}
