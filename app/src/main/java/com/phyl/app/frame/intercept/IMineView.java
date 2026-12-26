package com.phyl.app.frame.intercept;

import com.benben.Base.BaseView;
import com.benben.frame.base.bean.UserInfo;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/3
 * Time: 11:54
 * 项目名称：基础框架
 * 类名称：IMineView
 */
public interface IMineView extends BaseView {
    void setData(UserInfo response);
}
