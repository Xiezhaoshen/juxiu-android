package com.phyl.app.frame.ui.home.activity;

import android.content.Context;
import android.content.Intent;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.ChatRoomListBean;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.ActivityHotRoomListBinding;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeHotAdapter;
import com.benben.mvp.BaseMVPActivity;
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
 * 热门-推荐房间列表
 */
public class HotRoomListActivity extends BaseMVPActivity<ActivityHotRoomListBinding> {

    private HomeHotAdapter homeHotAdapter;
    private int pageNum = 1;
    private int type;

    public static void start(Context context, int type) {
        Intent starter = new Intent(context, HotRoomListActivity.class);
        starter.putExtra("type", type);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_hot_room_list;
    }

    @Override
    protected void onInitView() {
        type = getIntent().getIntExtra("type", 0);
        mBinding.toolbar.setTitleText(type == 3 ? "热门房间" : "人气房间");
        initRecyclerView();
        getRoomList(true, pageNum, 12, type);
    }

    private void initRecyclerView() {
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(3, 12, true));
        homeHotAdapter = new HomeHotAdapter(true);
        mBinding.recyclerView.setAdapter(homeHotAdapter);
        homeHotAdapter.setOnItemClickListener((adapter, view, position) -> {
            ChatRoomListBean item = homeHotAdapter.getItem(position);
            Map<String, String> params = new HashMap<>();
            params.put("directId", item.getId());
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getRoomList(false, pageNum, 12, type);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getRoomList(false, pageNum, 12, type);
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
    private void getRoomList(boolean isShowLoading, int pageNum, int pageSize, int type) {
        ProRequest.get(this)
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
                            homeHotAdapter.setList(rows);
                        } else {
                            homeHotAdapter.addData(rows);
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
