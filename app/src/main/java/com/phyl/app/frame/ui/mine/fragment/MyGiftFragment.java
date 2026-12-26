package com.phyl.app.frame.ui.mine.fragment;

import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.adapter.ListBean;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.FragmentMyGiftBinding;
import com.phyl.app.frame.ui.mine.adapter.MyGiftAdapter;

import com.benben.widget.EqualSpacingItemDecoration;
import com.benben.frame.user.bean.MyGiftListBean;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Route(path = RoutePathCommon.ACTIVITY_MYGIFTFRAGMENT)

public class MyGiftFragment extends BaseMVPFragment<FragmentMyGiftBinding> {

    private MyGiftAdapter mAdapter;
    private int type;
    private int pageNum = 1;

    public static MyGiftFragment newInstance(int type) {
        Bundle args = new Bundle();
        args.putInt("type", type);
        MyGiftFragment fragment = new MyGiftFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_my_gift;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getInt("type");
            getDonateList();
        }
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getDonateList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getDonateList();
            }
        });
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(5, 16, true));
        mAdapter = new MyGiftAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
    }

    @Override
    protected void onEvent() {

    }

    private void getDonateList() {
        Map<String, Object> params = new ArrayMap<>();
        params.put("type", type);
        params.put("pageSize", 30);
        params.put("pageNum", pageNum);
        mPresenter.addGet2(BaseRequestApi.URL_DONATE_LIST, params, new ICallback<ListBean<MyGiftListBean>>() {
            @Override
            public void onSuccess(ListBean<MyGiftListBean> response) {
                List<MyGiftListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    mAdapter.setList(rows);
                    mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                    mBinding.recyclerView.setVisibility(rows.isEmpty() ? View.GONE : View.VISIBLE);
                } else {
                    mAdapter.addData(rows);
                }
                if (rows.size() >= 10) {
                    mBinding.refreshLayout.setEnableLoadMore(true);
                } else {
                    mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                }
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
            }
        });
    }
}
