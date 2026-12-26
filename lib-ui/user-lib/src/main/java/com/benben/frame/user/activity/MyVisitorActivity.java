package com.benben.frame.user.activity;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.LookMeHistoryAdapter;
import com.benben.frame.user.bean.MyAttentionBean;
import com.benben.frame.user.databinding.ActivityMyAttentionBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/3/15 17:50
 *
 * @author bcai
 * @类说明
 */
public class MyVisitorActivity extends BaseMVPActivity<ActivityMyAttentionBinding> {

    private LookMeHistoryAdapter mAdapter;
    private int page = 1;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_attention;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getList();
    }

    private void getList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        mPresenter.addGet2(BaseRequestApi.URL_VISITOR_LIST, params, new ICallback<ListBean<MyAttentionBean>>() {
            @Override
            public void onSuccess(ListBean<MyAttentionBean> response) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();
                List<MyAttentionBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (page == 1) {
                    mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                    mAdapter.setList(rows);
                } else {
                    mAdapter.addData(rows);
                }
                if (rows.size() <= BaseRequestApi.PAGE_SIZE) {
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
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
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
        });
        mAdapter = new LookMeHistoryAdapter();
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mBinding.rvContent.setAdapter(mAdapter);
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            MyAttentionBean bean = mAdapter.getItem(position);
            if (view.getId() == R.id.iv_chat) {
                TUIC2CChatActivity.start(view.getContext(), bean.getId(), bean.getNickname());
            } else if (R.id.riv_header == view.getId()) {
                UserDetailsActivity.start(MyVisitorActivity.this, bean.getId(), 0);
            }
        });
    }

    @Override
    protected void onEvent() {

    }
}
