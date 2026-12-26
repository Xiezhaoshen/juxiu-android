package com.benben.room.activity;

import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.SilenceListAdapter;
import com.benben.room.bean.BannedDirectListBean;
import com.benben.room.databinding.ActivitySilenceListBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 禁言列表
 */
public class SilenceListActivity extends BaseMVPActivity<ActivitySilenceListBinding> {
    private String nickName = "";
    private int pageNum = 1;
    private SilenceListAdapter silenceListAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_silence_list;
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
                bannedDirect(item.getUserId(), position, item);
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
            SilenceListActivity.this.nickName = message;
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
        String directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId();
        Map<String, Object> params = new HashMap<>();
        params.put("directSeedingId", directSeedingId);
        params.put("pageNum", pageNum);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        params.put("nickName", nickName);
        mPresenter.addPost2(BaseRequestApi.URL_ROOM_DIRECT_LIST, params, new ICallback<ListBean<BannedDirectListBean>>(isShowLoading) {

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
     * 禁言
     *
     * @param userId
     */
    private void bannedDirect(String userId, int position, BannedDirectListBean item) {
        String directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USER_BANNED_DIRECT))
                .addParam("outUserId", userId)
                .addParam("type", 1)
                .addParam("directSeedingId", directSeedingId)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        silenceListAdapter.remove(item);
                        mBinding.noData.setVisibility(silenceListAdapter.getData().isEmpty() ? View.VISIBLE : View.GONE);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

}
