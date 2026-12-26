package com.phyl.app.frame.intercept;

import com.benben.Base.BaseView;
import com.phyl.app.frame.bean.BannerItemBean;
import com.phyl.app.frame.bean.baseBean.HomeBean;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/16
 * Time: 5:50 下午
 * 项目名称：base-demo
 * 类名称：IHomeView
 */
public interface IHomeView extends BaseView {
    default  void setBannerData(List<BannerItemBean> response){};

    void setData(HomeBean response);

}
