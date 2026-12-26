package com.phyl.app.frame.ui.home.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;

import com.arasthel.spannedgridlayoutmanager.SpanSize;
import com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager;
import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.ChatRoomListBean;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.FragmentHomeHotBinding;
import com.phyl.app.frame.ui.home.activity.HotRoomListActivity;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeHotAdapter;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 首页-热门
 */
public class HomeHotFragment extends BaseMVPFragment<FragmentHomeHotBinding> {

    private HomeHotAdapter hotAdapter;
    private int pageNum = 1;
    private HomeHotAdapter homeHotAdapter2;

    public static HomeHotFragment newInstance() {
        Bundle args = new Bundle();
        HomeHotFragment fragment = new HomeHotFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_home_hot;
    }

    @Override
    protected void onInitView() {
        initRecyclerView();
        getChatRoomList(false, 1, 13, 3);
        getRoomList(true, pageNum, 12, 4);
        mBinding.layoutTitle2.tvHotTitle.setText("人气房间");
        mBinding.layoutTitle2.clContent.setOnClickListener(v -> HotRoomListActivity.start(v.getContext(),4));
        mBinding.layoutTitle1.clContent.setOnClickListener(v -> HotRoomListActivity.start(v.getContext(),3));
    }

    private void initRecyclerView() {
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(4, 8, true));
        SpannedGridLayoutManager spannedGridLayoutManager = new SpannedGridLayoutManager(SpannedGridLayoutManager.Orientation.VERTICAL, 4);
        spannedGridLayoutManager.setSpanSizeLookup(new SpannedGridLayoutManager.SpanSizeLookup(position -> {
            if (position == 0) {
                return new SpanSize(2, 2);
            }
            return new SpanSize(1, 1);
        }));
        mBinding.recyclerView.setLayoutManager(spannedGridLayoutManager);
        hotAdapter = new HomeHotAdapter(false);
        mBinding.recyclerView.setAdapter(hotAdapter);
        hotAdapter.setOnItemClickListener((adapter, view, position) -> {
            ChatRoomListBean item = hotAdapter.getItem(position);
            Map<String, String> params = new HashMap<>();
            params.put("directId", item.getId());
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
        });
        homeHotAdapter2 = new HomeHotAdapter(true);
        mBinding.recyclerView2.setAdapter(homeHotAdapter2);
        mBinding.recyclerView2.addItemDecoration(new EqualSpacingItemDecoration(4, 8, true));
        homeHotAdapter2.setOnItemClickListener((adapter, view, position) -> {
            ChatRoomListBean item = homeHotAdapter2.getItem(position);
            Map<String, String> params = new HashMap<>();
            params.put("directId", item.getId());
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM,params));
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getRoomList(false, pageNum, 10, 4);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getRoomList(false, pageNum, 10, 4);
                getChatRoomList(false, 1, 13, 3);
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 获取房间列表
     *
     * @param isShowLoading
     */
    private void getChatRoomList(boolean isShowLoading, int pageNum, int pageSize, int type) {
        ProRequest.get(getActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", pageSize)
                .addParam("type", type)
                .setUrl(BaseRequestApi.URL_CHAT_LIST)
                .build()
                .postAsync(new ICallback<ListBean<ChatRoomListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<ChatRoomListBean> response) {
                        List<ChatRoomListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        hotAdapter.setList(rows);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 获取房间列表
     *
     * @param isShowLoading
     */
    private void getRoomList(boolean isShowLoading, int pageNum, int pageSize, int type) {
        ProRequest.get(getActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", pageSize)
                .addParam("type", type)
                .setUrl(BaseRequestApi.URL_CHAT_LIST)
                .build()
                .postAsync(new ICallback<ListBean<ChatRoomListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<ChatRoomListBean> response) {
                        List<ChatRoomListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            homeHotAdapter2.setList(rows);
                        } else {
                            homeHotAdapter2.addData(rows);
                        }
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                        if (rows.size() < pageSize) {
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
