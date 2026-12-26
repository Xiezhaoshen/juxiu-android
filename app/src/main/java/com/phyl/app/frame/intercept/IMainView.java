package com.phyl.app.frame.intercept;

import com.benben.Base.BaseView;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.bean.VersionInfoBean;
import com.phyl.app.frame.bean.CheckPublishBean;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/5/3
 * Time: 09:16
 * 项目名称：base-demo
 * 类名称：IMainView
 */
public interface IMainView extends BaseView {
    void updateVersion(VersionInfoBean response);

    void helpData(String response);

    void checkPublish(CheckPublishBean response);

    void setPerson(UserInfo response);
}
