package com.benben.frame.wallet;


import com.benben.frame.base.app.BaseRequestApi;

/**
 * @Author : Ben
 * @Time : On 2021/7/22 13:51
 * @Description : 设置模块接口配置
 */
public class WalletRequestApi extends BaseRequestApi {

    /**
     * 银行列表
     */
    public static final String URL_BANK_LIST = "/api/v1/5d7b9bd1c7d7c";



    /**
     * 是否设置密码
     */
    public static final String URL_PASSWORD_STATUS = "/api/v1/604f064040df0";
    /**
     * 我的银行卡
     */
    public static final String URL_MY_BANK = "/api/v1/604f064040df0";

    //用户绑定-替换支付宝（收益）
    public static final String URL_WITHDRAW_BINDING = "individual/bindingAlipay";
    public static final String URL_WITHDRAW = "user/userWithdraw/applyWithdraw";
    public static final String URL_WITHDRAW_RECORD = "user/user-withdrawal/queryWithdraws";

}
