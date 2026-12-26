package com.benben.room.pop;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.launcher.ARouter;
import com.benben.adapter.ListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.RoomGiftRecodsAdapter;
import com.benben.room.bean.RoomGiftRecordsBean;
import com.benben.room.databinding.PopRoomGiftRecodsBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

public class RoomGiftRecodsPop extends BottomPopupView {

    private com.benben.room.databinding.PopRoomGiftRecodsBinding mBinding;
    private int pageNum = 1;
    private RoomGiftRecodsAdapter roomGiftRecodsAdapter;

    public RoomGiftRecodsPop(@NonNull Context context) {
        super(context);
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_room_gift_recods;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopRoomGiftRecodsBinding.bind(getPopupImplView());
        initAdapter();
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        getRoomGiftRecords();
    }

    private void initAdapter() {
        roomGiftRecodsAdapter = new RoomGiftRecodsAdapter();
        mBinding.rvContent.setAdapter(roomGiftRecodsAdapter);
        roomGiftRecodsAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.iv_avatar) {
                RoomGiftRecordsBean item = roomGiftRecodsAdapter.getItem(position);
                String fromUserId = item.getFromUserId();
                Bundle bundle1 = new Bundle();
                bundle1.putString("userId", fromUserId);
                ARouter.getInstance().build(RoutePathCommon.ACTIVITY_USER_DETAILS)
                        .with(bundle1)
                        .navigation();
            }
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getRoomGiftRecords();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getRoomGiftRecords();
            }
        });
    }

    private void getRoomGiftRecords() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("directSeedingId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_SEND_GIFT_RECORDS_LIST)
                .build().postAsync(new ICallback<ListBean<RoomGiftRecordsBean>>() {
                    @Override
                    public void onSuccess(ListBean<RoomGiftRecordsBean> response) {
                        List<RoomGiftRecordsBean> records = response.getRows();
                        if (records == null) {
                            records = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.emptyView.setVisibility(records.isEmpty() ? View.VISIBLE : View.GONE);
                            roomGiftRecodsAdapter.setList(records);
                        } else {
                            roomGiftRecodsAdapter.addData(records);
                        }
                        if (records.size() >= 10) {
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
