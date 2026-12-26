package com.benben.frame.wallet.bean;

import com.benben.network.noHttp.bean.BaseResponse;

import java.io.Serializable;

/**
 * @Author : Ben
 * @Time : On 2021/7/1 10:44
 * @Description : CodeResponse
 */
public class MineCodeResponse extends BaseResponse {
    public CodeData data;

    public class CodeData implements Serializable {
        public String code;
    }
}
