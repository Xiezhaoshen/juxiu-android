package com.benben.frame.wallet.interfaces;

import com.benben.Base.BaseView;
import com.benben.frame.wallet.bean.RechargeBean;
import com.benben.frame.wallet.bean.VIPCenterBean;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/3
 * Time: 18:42
 * 项目名称：基础框架
 * 类名称：IRechargeSelectorView
 */
public interface IRechargeSelectorView extends BaseView {
    void setData(List<RechargeBean> records);

    void setCheerData(VIPCenterBean response);
}
