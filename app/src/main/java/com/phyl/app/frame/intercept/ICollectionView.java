package com.phyl.app.frame.intercept;

import com.benben.Base.BaseView;
import com.phyl.app.frame.ui.message.bean.MessageCollectionBean;

import java.util.List;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 09:50
 * 项目名称：木火通明
 * 类名称：ICollectionView
 */
public interface ICollectionView extends BaseView {
    void setDataList(List<MessageCollectionBean> records);

}
