package com.benben.room.activity;

import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.ControlListAdapter;
import com.benben.room.bean.ControlListBean;
import com.benben.room.databinding.ActivityRoomManagerBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 设置管理员
 */
public class AdminManagerActivity extends BaseMVPActivity<ActivityRoomManagerBinding> {


    private int pageNum = 1;
    private ControlListAdapter controlListAdapter;
    private String roomId;

    @Override
    protected void onResume() {
        super.onResume();
        pageNum = 1;
        getControlList();
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_room_manager;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        roomId = RoomDataManager.getInstance().getRoomDetails().getId();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getControlList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getControlList();
            }
        });
        controlListAdapter = new ControlListAdapter();
        mBinding.rvContent.setAdapter(controlListAdapter);
        controlListAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_add_manager) {
                ControlListBean item = controlListAdapter.getItem(position);
                cancelManager(item);
            }
        });

    }

    @Override
    protected void onEvent() {

    }

    private void getControlList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        params.put("keywords", "");
        if (ObjectUtils.isNotEmpty(roomId)) {
            params.put("directId", roomId);
        }
        mPresenter.addPost2(BaseRequestApi.URL_ADMIN_LIST, params, new ICallback<ListBean<ControlListBean>>() {
            @Override
            public void onSuccess(ListBean<ControlListBean> response) {
                List<ControlListBean> rows = response.getRows();
                int total = response.getTotal();
                mBinding.tvTotalNum.setText(String.format("%d/100", total));
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                    controlListAdapter.setNewInstance(rows);
                } else {
                    controlListAdapter.addData(rows);
                }
                mBinding.srlRefresh.finishRefresh();
                mBinding.srlRefresh.finishLoadMore();
                if (rows.size() >= 10) {
                    mBinding.srlRefresh.setEnableLoadMore(true);
                } else {
                    mBinding.srlRefresh.finishLoadMoreWithNoMoreData();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.srlRefresh.finishRefresh();
                mBinding.srlRefresh.finishLoadMore();
            }
        });
    }

    //取消管理员
    public void cancelManager(ControlListBean item) {
        Map<String, Object> params = new HashMap<>();
        params.put("othUserId", item.getId());
        params.put("isEmcee", 0);
        if (ObjectUtils.isNotEmpty(roomId)) {
            params.put("directId", roomId);
        }
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USE_ADMIN))
                .addParams(params)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        if (controlListAdapter != null) {
                            toast("移除成功");
                            controlListAdapter.remove(item);
                            List<ControlListBean> data = controlListAdapter.getData();
                            mBinding.tvTotalNum.setText(String.format("%d/100", data.size()));
                            mBinding.noData.setVisibility(data.isEmpty() ? View.VISIBLE : View.GONE);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }

    public void setManager(ControlListBean item, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("othUserId", item.getId());
        if (ObjectUtils.isNotEmpty(roomId)) {
            params.put("directId", roomId);
        }
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_SET_MANAGER))
                .addParams(params)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        toast("添加成功");
                        controlListAdapter.notifyItemChanged(position, "1");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });

    }
}