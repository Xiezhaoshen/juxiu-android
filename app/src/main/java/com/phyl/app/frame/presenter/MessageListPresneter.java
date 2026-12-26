package com.phyl.app.frame.presenter;

import com.benben.Base.BasePresenter;
import com.benben.adapter.ListBean;
import com.phyl.app.frame.base.RequestApi;
import com.phyl.app.frame.intercept.IMessageView;
import com.phyl.app.frame.ui.message.bean.MessageBean;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/3/25
 * Time: 16:41
 * 项目名称：base-demo
 * 类名称：MessageListPresneter
 */
public class MessageListPresneter extends BasePresenter<IMessageView> {
    public void getData(int page){
        //0-点赞和收藏消息 1-关注消息 2-评论消息 3-系统消息,示例值(1)
        Map<String, Object> params = new HashMap<>();
        params.put("type",3);
        params.put("pageNo",page);
        params.put("pageSize",12);
        addGet(RequestApi.MESSAGE_LIST, params, new ICallback<ListBean<MessageBean>>() {

            @Override
            public void onSuccess(ListBean<MessageBean> response) {
                mBaseView.setDataList(response.getRecords());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBaseView.onError();
            }
        });
    }
}
