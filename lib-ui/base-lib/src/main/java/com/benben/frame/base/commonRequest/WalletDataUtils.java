package com.benben.frame.base.commonRequest;

import android.text.TextUtils;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.CommonConfig;
import com.benben.frame.base.bean.MoneyDetailBean;
import com.benben.frame.base.bean.MyMoneyBean;
import com.benben.mvp.presenter.BaseMVPPresenter;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2024/4/10
 * Time: 14:06
 * 项目名称：基础框架
 * 类名称：钱包接口请求
 */
public class WalletDataUtils {
    /**
     * 获取钱包详情
     *
     * @param mPresenter
     */
    public static void getWalletData(BaseMVPPresenter mPresenter, ICallback<MyMoneyBean> callback) {
        mPresenter.addGet2(BaseRequestApi.URL_WALLET, null, callback);
    }

    /**
     * 获取钱包交易记录
     *
     * @param mPresenter
     */
    public static void getWalletRecord(BaseMVPPresenter mPresenter,
                                       int page, String startTime, String endTime,
                                       int billType, ICallback<MoneyDetailBean> callback) {
        Map<String, Object> params = new HashMap<>();
        if (!TextUtils.isEmpty(startTime))
            params.put("createBeginTime", startTime);//yyyy-MM-dd 00:00:00
        if (!TextUtils.isEmpty(endTime)) params.put("createEndTime", endTime);//yyyy-MM-dd 00:00:00
        params.put("moneyType", 1);//金额类型，1-余额，2-冻结金
        if (billType != -1) params.put("billType", billType);//变化类型，1-收入 2-消费
        params.put("pageNum", page);
        params.put("pageSize", CommonConfig.PAGE_SIZE);
        mPresenter.addGet2(BaseRequestApi.URL_WALLET_TRADE, params, callback);
    }


}
