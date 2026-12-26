package com.benben.room.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.EventAvatarAdapter;
import com.benben.room.bean.EventGiftBean;
import com.benben.room.databinding.FragmentEventGiftBinding;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

public class EventGiftFragment extends BaseMVPFragment<FragmentEventGiftBinding> {

    private int type;
    private int pageNum = 1;
    private EventAvatarAdapter eventAvatarAdapter;

    public static EventGiftFragment newInstance(int type) {
        Bundle args = new Bundle();
        args.putInt("type", type);
        EventGiftFragment fragment = new EventGiftFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_event_gift;
    }

    @Override
    protected void onInitView() {
        type = getArguments().getInt("type");
        eventAvatarAdapter = new EventAvatarAdapter();
        mBinding.recyclerView.setAdapter(eventAvatarAdapter);
        getEventGiftList();
    }

    @Override
    protected void onEvent() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getEventGiftList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getEventGiftList();
            }
        });
    }

    private void getEventGiftList() {
        ProRequest.get(getActivity())
                .addParam("gainType", type)
                .addParam("pageSize", 10)
                .addParam("pageNum", pageNum)
                .setUrl(BaseRequestApi.URL_GOODS_WEAL_LIST)
                .build()
                .getAsync(new ICallback<ListBean<EventGiftBean>>() {
                    @Override
                    public void onSuccess(ListBean<EventGiftBean> response) {
                        List<EventGiftBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            eventAvatarAdapter.setList(rows);
                        } else {
                            eventAvatarAdapter.addData(rows);
                        }
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                        if (rows.size() < 10) {
                            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            mBinding.refreshLayout.setEnableLoadMore(true);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                    }
                });
    }
}
