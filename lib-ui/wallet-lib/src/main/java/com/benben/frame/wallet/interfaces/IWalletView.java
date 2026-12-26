package com.benben.frame.wallet.interfaces;

import com.benben.Base.BaseView;
import com.benben.frame.base.bean.MoneyDetailBean;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/22
 * Time: 16:32
 * 项目名称：基础框架
 * 类名称：IWalletView
 */
public interface IWalletView extends BaseView {
    void setDataList(List<MoneyDetailBean> response);
}
