package com.benben.room.activity;

import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.SilenceListAdapter;
import com.benben.room.bean.BannedDirectListBean;
import com.benben.room.databinding.ActivityRoomBlackListBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 房间黑名单
 */
public class RoomBlackListActivity extends BaseMVPActivity<ActivityRoomBlackListBinding> {
    private String nickName = "";
    private int pageNum = 1;
    private SilenceListAdapter silenceListAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_room_black_list;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getList(true);
    }

    private void initAdapter() {
        silenceListAdapter = new SilenceListAdapter();
        mBinding.recyclerView.setAdapter(silenceListAdapter);
        silenceListAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            BannedDirectListBean item = silenceListAdapter.getItem(position);
            if (view.getId() == R.id.tv_delete) {
                cancelDirected(item);
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.search.setTextChangedListener(message -> {
            pageNum = 1;
            if (message == null) {
                message = "";
            }
            RoomBlackListActivity.this.nickName = message;
            getList(false);
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getList(false);
            }
        });
    }

    private void getList(boolean isShowLoading) {
        Map<String, Object> params = new HashMap<>();
        params.put("directId", RoomDataManager.getInstance().getRoomDetails().getId());
        params.put("pageNum", pageNum);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        params.put("nickName", nickName);
        mPresenter.addGet2(BaseRequestApi.URL_ROOM_BLACKLIST, params, new ICallback<ListBean<BannedDirectListBean>>(isShowLoading) {

            @Override
            public void onSuccess(ListBean<BannedDirectListBean> response) {
                List<BannedDirectListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                    silenceListAdapter.setList(rows);
                } else {
                    silenceListAdapter.addData(rows);
                }
                mBinding.refreshLayout.finishLoadMore();
                mBinding.refreshLayout.finishRefresh();
                if (rows.size() >= 10) {
                    mBinding.refreshLayout.setEnableLoadMore(true);
                } else {
                    mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.refreshLayout.finishLoadMore();
                mBinding.refreshLayout.finishRefresh();
            }
        });
    }

    /**
     * 解除拉黑
     *
     * @param item
     */
    private void cancelDirected(BannedDirectListBean item) {
        if (item == null) {
            return;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("directId", RoomDataManager.getInstance().getRoomDetails().getId());
        params.put("shieldingUserId", item.getUserId());
        params.put("type", 1);
        mPresenter.addPost2(BaseRequestApi.URL_CANCEL_BLACK, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                toast("解除拉黑成功");
                if (silenceListAdapter != null) {
                    silenceListAdapter.remove(item);
                    mBinding.noData.setVisibility(silenceListAdapter.getData().isEmpty() ? View.VISIBLE : View.GONE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
