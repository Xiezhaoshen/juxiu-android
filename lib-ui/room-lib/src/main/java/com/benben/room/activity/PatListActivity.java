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
import com.benben.room.adapter.PatListAdapter;
import com.benben.room.databinding.ActivityPatListBinding;
import com.benben.room.pop.RoomPatList;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

public class PatListActivity extends BaseMVPActivity<ActivityPatListBinding> {

    private PatListAdapter patListAdapter;
    private int pageNum = 1;

    public static void start(Context context) {
        Intent starter = new Intent(context, PatListActivity.class);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_pat_list;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        patList();
    }

    private void initAdapter() {
        patListAdapter = new PatListAdapter();
        mBinding.recyclerView.setAdapter(patListAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                patList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                patList();
            }
        });
        patListAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            RoomPatList item = patListAdapter.getItem(position);
            if (view.getId() == R.id.tv_start) {
                AppDialogUtils.showTwoBTDialog("", "确认开始竞拍申请?", "取消", "确认", () -> startPat(item.getId()));
            } else if (view.getId() == R.id.tv_delete) {
                AppDialogUtils.showTwoBTDialog("", "确认删除竞拍申请?", "取消", "确认", () -> deletePat(item.getId(), position));
            }
        });
    }

    private void deletePat(String id, int position) {
        ProRequest.get(this)
                .addParam("patApplyId", id)
                .setUrl(BaseRequestApi.URL_ROOM_PAT_DELETE)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("删除成功");
                        patListAdapter.removeAt(position);
                        mBinding.emptyLayout.setVisibility(patListAdapter.getData().isEmpty() ? View.VISIBLE : View.GONE);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    private void startPat(String id) {
        ProRequest.get(this)
                .addParam("patApplyId", id)
                .setUrl(BaseRequestApi.URL_ROOM_PAT_START)
                .build()
                .postAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("开始竞拍");
                        finish();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    private void patList() {
        ProRequest.get(this)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("pageNum", pageNum)
                .setUrl(BaseRequestApi.URL_ROOM_PAT_LIST)
                .build()
                .getAsync(new ICallback<ListBean<RoomPatList>>() {
                    @Override
                    public void onSuccess(ListBean<RoomPatList> response) {
                        List<RoomPatList> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.emptyLayout.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            patListAdapter.setList(rows);
                        } else {
                            patListAdapter.addData(rows);
                        }
                        if (rows.size() >= 10) {
                            mBinding.refreshLayout.setEnableLoadMore(true);
                        } else {
                            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                        }
                        mBinding.refreshLayout.finishLoadMore();
                        mBinding.refreshLayout.finishRefresh();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mBinding.refreshLayout.finishLoadMore();
                        mBinding.refreshLayout.finishRefresh();
                    }
                });
    }

    @Override
    protected void onEvent() {

    }
}
