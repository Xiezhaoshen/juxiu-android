package com.benben.dome.settings;


import android.content.Context;
import android.content.Intent;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.adapter.ListBean;
import com.benben.dome.SettingsRequestApi;
import com.benben.dome.settings.databinding.ActivityFeedbackRecordBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.dome.settings.adapter.FeedbackRecordAdapter;
import com.benben.dome.settings.bean.FeedbackRecordBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author : mi
 * @Time : On 2021/6/11 10:58
 * @Description : 反馈记录
 */
public class FeedbackRecordActivity extends BaseMVPActivity<ActivityFeedbackRecordBinding> {

        public static void  toIntent(Context context){
                Intent intent = new Intent(context,FeedbackRecordActivity.class);
                context.startActivity(intent);
            }
    // 初始化评价列表的适配器
    private FeedbackRecordAdapter mListAdapter;


    /**
     * 初始化View
     */

    private void initAdapter() {
        // 初始化评价列表的适配器
        mListAdapter = new FeedbackRecordAdapter(this);
        mBinding.rcv.setAdapter(mListAdapter);
        mBinding.rcv.setRefreshListener(new BaseCustomRecyclerView.RefreshListener() {
            @Override
            public void refresh(int page) {
                getData(page);
            }

            @Override
            public void load(int page) {
                getData(page);
            }
        });

    }

    private void getData(int page) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageSize", 10);
        params.put("pageNum",page );
        params.put("type",1 );
        params.put("sortOrder","ASCEND" );//升序：ASCEND；降序：DESCEND
        mPresenter.addGet2(SettingsRequestApi.URL_FEEDBACK_RECORD, params, new ICallback<ListBean<FeedbackRecordBean>>() {

            @Override
            public void onSuccess(ListBean<FeedbackRecordBean> response) {
                mBinding.rcv.finishRefresh(response.getRecords());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.rcv.addDataError();
            }
        });
    }


    @Override
    protected int onLayoutId() {
        return R.layout.activity_feedback_record;
    }

    @Override
    protected void onInitView() {

        //初始化View
        initAdapter();
    }

    @Override
    protected void onEvent() {

    }

}
