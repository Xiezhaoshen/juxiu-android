package com.phyl.app.frame.intercept;

import com.benben.Base.BaseView;
import com.phyl.app.frame.ui.message.bean.MessageAttentionBean;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 10:32
 * 项目名称：木火通明
 * 类名称：IMessageAttentionView
 */
public interface IMessageAttentionView extends BaseView {
    void setDataList(List<MessageAttentionBean> records);
}
