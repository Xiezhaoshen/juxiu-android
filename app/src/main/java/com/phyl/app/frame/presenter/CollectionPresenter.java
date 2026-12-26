package com.phyl.app.frame.presenter;

import com.benben.Base.BasePresenter;
import com.benben.adapter.ListBean;
import com.phyl.app.frame.base.RequestApi;
import com.phyl.app.frame.intercept.ICollectionView;
import com.phyl.app.frame.ui.message.bean.MessageCollectionBean;
import com.benben.network.noHttp.core.ICallback;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by Android Studio.
 * User: yj
 * Date: 2023/11/1
 * Time: 09:49
 * 项目名称：木火通明
 * 类名称：CollectionPresenter
 */
public class CollectionPresenter extends BasePresenter<ICollectionView> {

    public void getData(int page){
        //0-点赞和收藏消息 1-关注消息 2-评论消息 3-系统消息,示例值(1)
        Map<String, Object> params = new HashMap<>();
        params.put("type",0);
        params.put("pageNo",page);
        params.put("pageSize",12);
        addGet(RequestApi.MESSAGE_LIST, params, new ICallback<ListBean<MessageCollectionBean>>() {

            @Override
            public void onSuccess(ListBean<MessageCollectionBean> response) {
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
