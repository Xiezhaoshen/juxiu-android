package com.benben.room.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.RoomFlowDetailsAdapter;
import com.benben.room.bean.RoomWaterListBean;
import com.benben.room.databinding.ActivityRoomFlowDetailsBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 房间流水详情
 */
public class RoomFlowDetailsActivity extends BaseMVPActivity<ActivityRoomFlowDetailsBinding> {
    private String type;
    private int pageNum = 1;
    private RoomFlowDetailsAdapter roomFlowDetailsAdapter;

    public static void start(Context context, String type) {
        Intent starter = new Intent(context, RoomFlowDetailsActivity.class);
        starter.putExtra("type", type);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_room_flow_details;
    }

    @Override
    protected void onInitView() {
        Intent intent = getIntent();
        type = intent.getStringExtra("type");
        initAdapter();
        roomWaterList();
    }

    private void initAdapter() {
        roomFlowDetailsAdapter = new RoomFlowDetailsAdapter();
        mBinding.recyclerView.setAdapter(roomFlowDetailsAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                roomWaterList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                roomWaterList();
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    private void roomWaterList() {
        ProRequest.get(RoomFlowDetailsActivity.this)
                .addParam("directSeedingId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("type", type)
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .setUrl(BaseRequestApi.URL_ROOM_WATER_LIST)
                .build()
                .postAsync(new ICallback<ListBean<RoomWaterListBean>>(true) {
                    @Override
                    public void onSuccess(ListBean<RoomWaterListBean> response) {
                        List<RoomWaterListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.emptyLayout.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            roomFlowDetailsAdapter.setList(rows);
                        } else {
                            roomFlowDetailsAdapter.addData(rows);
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
