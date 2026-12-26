package com.benben.room.activity;

import android.content.Intent;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.RoomLabelAdapter;
import com.benben.bean.RoomTagBean;
import com.benben.room.databinding.ActivitySelectRoomLabelBinding;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 选择房间标签
 */
public class SelectLabelActivity extends BaseMVPActivity<ActivitySelectRoomLabelBinding> {
    private RoomTagBean label;
    private int pageNum = 1;
    private RoomLabelAdapter roomLabelAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_select_room_label;
    }

    @Override
    protected void onInitView() {
        mBinding.ivDelete.setOnClickListener(v -> {
            mBinding.tvSelectLabel.setVisibility(View.INVISIBLE);
            mBinding.ivDelete.setVisibility(View.INVISIBLE);
            label = null;
            mBinding.tvSelectNum.setText("已选择标签（0/1）");
            roomLabelAdapter.setSelected(-1);
        });
        mBinding.tvCreate.setOnClickListener(v -> {
            if (label == null) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("label", label);
            setResult(RESULT_OK, intent);
            finish();
        });
        initAdapter();
        getRoomTagList(true);
    }

    private void initAdapter() {
        roomLabelAdapter = new RoomLabelAdapter();
        mBinding.rvLabel.setAdapter(roomLabelAdapter);
        roomLabelAdapter.setOnItemClickListener((adapter, view, position) -> {
            label = roomLabelAdapter.getItem(position);
            mBinding.tvSelectLabel.setText(label.getTagsTitle());
            roomLabelAdapter.setSelected(position);
            if (mBinding.tvSelectLabel.getVisibility() != View.VISIBLE) {
                mBinding.tvSelectLabel.setVisibility(View.VISIBLE);
                mBinding.ivDelete.setVisibility(View.VISIBLE);
                mBinding.tvSelectNum.setText("已选择标签（1/1）");
            }
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getRoomTagList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getRoomTagList(false);
            }
        });
        mBinding.refreshLayout.setEnableLoadMore(false);
        mBinding.refreshLayout.setEnableRefresh(false);
    }

    @Override
    protected void onEvent() {

    }

    private void getRoomTagList(boolean isShowLoading) {
        ProRequest.get(this).setUrl(BaseRequestApi.URL_ROOM_TAG_LIST).addParam("pageNum", pageNum).addParam("pageSize", 99).build().getAsync(new ICallback<List<RoomTagBean>>(isShowLoading) {
            @Override
            public void onSuccess(List<RoomTagBean> rows) {
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    roomLabelAdapter.setNewInstance(rows);
                } else {
                    roomLabelAdapter.addData(rows);
                }
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
                if (rows.size() >= 10) {
                    mBinding.refreshLayout.setEnableLoadMore(true);
                } else {
                    mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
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
