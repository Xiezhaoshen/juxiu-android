package com.phyl.app.frame.ui.message.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.adapter.ListBean;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.FragmentContactsBinding;
import com.benben.frame.user.adapter.LookMeHistoryAdapter;
import com.benben.frame.user.bean.MyAttentionBean;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LookMeHistoryFragment extends BaseMVPFragment<FragmentContactsBinding> implements OnRefreshLoadMoreListener {

    private LookMeHistoryAdapter myAttentionAdapter;
    private int page = 1;

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && isResumed()) {
            page = 1;
            getList();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            page = 1;
            getList();
        }
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_contacts;
    }

    @Override
    protected void onInitView() {
        initAdapter();
    }


    private void getList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        mPresenter.addGet2(BaseRequestApi.URL_VISITOR_LIST, params, new ICallback<ListBean<MyAttentionBean>>(false) {

            @Override
            public void onSuccess(ListBean<MyAttentionBean> response) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();
                List<MyAttentionBean> list = response.getRows();
                if (list == null) {
                    list = new ArrayList<>();
                }
                if (page == 1) {
                    mBinding.noData.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
                    myAttentionAdapter.setList(list);
                } else {
                    myAttentionAdapter.addData(list);
                }
                if (list.size() <= BaseRequestApi.PAGE_SIZE) {
                    mBinding.srlRefresh.finishLoadMoreWithNoMoreData();
                } else {
                    mBinding.srlRefresh.setEnableLoadMore(false);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();
            }
        });
    }


    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(getContext()));
        myAttentionAdapter = new LookMeHistoryAdapter();
        mBinding.rvContent.setAdapter(myAttentionAdapter);
        myAttentionAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            List<MyAttentionBean> list = myAttentionAdapter.getData();
            MyAttentionBean records = list.get(position);
            if (view.getId() == R.id.riv_header) {
                Bundle bundle1 = new Bundle();
                bundle1.putString("userId", records.getId());
                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_USER_DETAILS)
                        .with(bundle1)
                        .navigation();
            } else if (R.id.iv_chat == view.getId()) {
                TUIC2CChatActivity.start(view.getContext(), records.getId(), records.getNickname());
            }
        });
    }


    private void cancelAttention(String userId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_CANCEL_ATTENTION, params, new ICallback<String>() {
            @Override
            public void onSuccess(String bean) {
                myAttentionAdapter.removeAt(position);
                if (!myAttentionAdapter.getData().isEmpty()) {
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
    protected void onEvent() {

    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page + 1;
        getList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        getList();
    }
}
