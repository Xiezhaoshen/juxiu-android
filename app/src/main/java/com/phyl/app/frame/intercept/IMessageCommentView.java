package com.phyl.app.frame.intercept;

import com.benben.Base.BaseView;
import com.phyl.app.frame.ui.message.bean.MessageCommentBean;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/13
 * Time: 10:36
 * 项目名称：基础框架
 * 类名称：IMessageCommentView
 */
public interface IMessageCommentView extends BaseView {
    void setDataList(List<MessageCommentBean> records);

}
