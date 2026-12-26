package com.phyl.app.frame.ui.message;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Bundle;
import android.view.View;

import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.ActivityInteractionMessageBinding;
import com.benben.frame.dynamic.DynamicDetailsActivity;
import com.phyl.app.frame.ui.message.adapter.InteractionMessageAdapter;
import com.phyl.app.frame.ui.message.bean.InteractionMessageBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InteractionMessageActivity extends BaseMVPActivity<ActivityInteractionMessageBinding> implements OnRefreshLoadMoreListener {

    private int page = 1;

    private int type = 0;//互动消息类型 0-全部互动消息 1-点赞动态 2-评论或者回复动态

    List<InteractionMessageBean.Records> dataList = new ArrayList<>();
    private InteractionMessageAdapter mAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_interaction_message;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getList();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mAdapter = new InteractionMessageAdapter();
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mBinding.rvContent.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                List<InteractionMessageBean.Records> list = mAdapter.getData();
                InteractionMessageBean.Records bean = list.get(position);
                if (bean.getType() == 5) {
                    Bundle bundle = new Bundle();
                    bundle.putString("userId", bean.getUserId());
                    routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
                } else {
                    if (bean.getPostDelFlag() == 1) {
                        showToast("该动态已删除");
                    } else {
                        Bundle bundle1 = new Bundle();
                        bundle1.putString("id", bean.getResourceId());
                        openActivity(DynamicDetailsActivity.class, bundle1);
                    }
                }
            }
        });

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                List<InteractionMessageBean.Records> list = mAdapter.getData();
                InteractionMessageBean.Records bean = list.get(position);
                if (view.getId() == R.id.riv_header) {
                    Bundle bundle = new Bundle();
                    bundle.putString("userId", bean.getUserId());
                    routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
                }
            }
        });
    }

    @Override
    protected void onEvent() {
//        mBinding.centerTitle.setOnClickListener(v -> {
//            InteractionMessagePop interactionMessagePop = new InteractionMessagePop(this);
//            interactionMessagePop.showPopupWindow(centerTitle);
//            interactionMessagePop.setInteractionMessageListener(new InteractionMessagePop.InteractionMessageListener() {
//                @Override
//                public void onAll() {
//                    ////互动消息类型 0-全部互动消息 1-点赞动态 2-评论或者回复动态
//                    type = 0;
//                    page = 1;
//                    dataList.clear();
//                    getList();
//                }
//
//                @Override
//                public void onThumb() {
//                    type = 1;
//                    page = 1;
//                    dataList.clear();
//                    getList();
//                }
//
//                @Override
//                public void onComment() {
//                    type = 2;
//                    page = 1;
//                    dataList.clear();
//                    getList();
//                }
//            });
//        });


//        mBinding.rlBack.setOnClickListener(v -> {
//            finish();
//        });
    }

    private void getList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
//        params.put("type", type);
        mPresenter.addPost2(BaseRequestApi.URL_INTERACTION_MESSAGE, params, new ICallback<InteractionMessageBean>() {

            @Override
            public void onSuccess(InteractionMessageBean response) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();
                if (page == 1) {
                    dataList.clear();
                }
                List<InteractionMessageBean.Records> list = response.getRecords();
                if (list != null) {
                    dataList.addAll(list);
                }

                mAdapter.setList(dataList);
                if (dataList.size() > 0) {
                    mBinding.noData.setVisibility(View.GONE);
                } else {
                    mBinding.noData.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page + 1;
        getList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        dataList.clear();
        getList();
    }
}