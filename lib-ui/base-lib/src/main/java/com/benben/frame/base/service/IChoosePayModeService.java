package com.benben.frame.base.service;

import com.alibaba.android.arouter.facade.template.IProvider;

/**
 * 选择支付方式并拉起充值（wallet 实现，base 侧通过 ARouter 调用）。
 */
public interface IChoosePayModeService extends IProvider {

    /**
     * 弹出 {@code ChoosePayModePop}，确认后按所选渠道支付。
     *
     * @param moneyYuan 充值金额（元）
     */
    void showChoosePayModeAndPay(String moneyYuan);
}
