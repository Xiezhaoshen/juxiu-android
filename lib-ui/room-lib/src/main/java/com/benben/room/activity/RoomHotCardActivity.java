package com.benben.room.activity;

import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.RoomHotCardAdapter;
import com.benben.room.bean.HotCardBean;
import com.benben.room.databinding.ActivityHotCardBinding;
import com.benben.room.pop.RoomHotCardPop;
import com.benben.room.widget.room.RoomDataManager;
import com.lxj.xpopup.XPopup;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 房间热度卡
 */
public class RoomHotCardActivity extends BaseMVPActivity<ActivityHotCardBinding> {

    private RoomHotCardAdapter roomHotCardAdapter;
    private int pageNum = 1;

    @Override
    protected void onResume() {
        super.onResume();
        getRoomHotCard();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_hot_card;
    }

    @Override
    protected void onInitView() {
        roomHotCardAdapter = new RoomHotCardAdapter();
        mBinding.recyclerView.setAdapter(roomHotCardAdapter);
        roomHotCardAdapter.setOnItemClickListener((adapter, view, position) -> {
            HotCardBean item = roomHotCardAdapter.getItem(position);
            RoomHotCardPop roomHotCardPop = new RoomHotCardPop(RoomHotCardActivity.this, item, () -> {
                pageNum = 1;
                getRoomHotCard();
            });
            new XPopup.Builder(RoomHotCardActivity.this).enableDrag(false).asCustom(roomHotCardPop).show();
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getRoomHotCard();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getRoomHotCard();
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    private void getRoomHotCard() {
        ProRequest.get(RoomHotCardActivity.this)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .setUrl(BaseRequestApi.URL_HEAT_CARD_LIST)
                .build()
                .postAsync(new ICallback<ListBean<HotCardBean>>() {
                    @Override
                    public void onSuccess(ListBean<HotCardBean> response) {
                        List<HotCardBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            roomHotCardAdapter.setList(rows);
                        } else {
                            roomHotCardAdapter.addData(rows);
                        }
                        mBinding.refreshLayout.finishLoadMore();
                        mBinding.refreshLayout.finishRefresh();
                        if (rows.size() < 10) {
                            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            mBinding.refreshLayout.setEnableLoadMore(true);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mBinding.refreshLayout.finishLoadMore();
                        mBinding.refreshLayout.finishRefresh();
                    }
                });
    }
}
