package com.phyl.app.frame.presenter;

import com.benben.Base.BasePresenter;
import com.benben.adapter.ListBean;
import com.phyl.app.frame.base.RequestApi;
import com.phyl.app.frame.intercept.IMessageCommentView;
import com.phyl.app.frame.ui.message.bean.MessageCommentBean;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/13
 * Time: 10:33
 * 项目名称：基础框架
 * 类名称：MessCommentPresenter
 */
public class MessCommentPresenter extends BasePresenter<IMessageCommentView> {
    public void getData(int page){
        //0-点赞和收藏消息 1-关注消息 2-评论消息 3-系统消息,示例值(1)
        Map<String, Object> params = new HashMap<>();
        params.put("type",2);
        params.put("pageNo",page);
        params.put("pageSize",12);
        addGet(RequestApi.MESSAGE_LIST, params, new ICallback<ListBean<MessageCommentBean>>() {

            @Override
            public void onSuccess(ListBean<MessageCommentBean> response) {
                mBaseView.setDataList(response.getRecords());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBaseView.onError();
            }
        });
    }

    public void getDetailData(String messageID) {


    }
}
