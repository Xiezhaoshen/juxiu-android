package com.benben.room.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.bean.RoomSeatBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.RoomOnlineAdapter;
import com.benben.room.bean.OnlineListBean;
import com.benben.room.databinding.FragmentOnlineUserBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.widget.edittext.SearchEditText;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 在线用户
 */
public class RoomOnlineUserFragment extends BaseMVPFragment<FragmentOnlineUserBinding> {
    private int pageNum = 1;
    private RoomOnlineAdapter roomOnlineAdapter;
    private String edContent = "";

    public static RoomOnlineUserFragment newInstance(RoomSeatBean roomSeatBean) {
        Bundle args = new Bundle();
        if (ObjectUtils.isNotEmpty(roomSeatBean)) {
            args.putSerializable("roomSeat", roomSeatBean);
        }
        RoomOnlineUserFragment fragment = new RoomOnlineUserFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && isResumed()) {
            pageNum = 1;
            viewList(true);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            pageNum = 1;
            viewList(true);
        }
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_online_user;
    }

    @Override
    protected void onInitView() {
        initAdapter();
    }

    private void initAdapter() {
        RoomSeatBean roomSeat = (RoomSeatBean) getArguments().getSerializable("roomSeat");
        roomOnlineAdapter = new RoomOnlineAdapter(RoomDataManager.getInstance().getRoomDetails().getUserIdentity(),roomSeat);
        mBinding.recyclerView.setAdapter(roomOnlineAdapter);
        roomOnlineAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            OnlineListBean item = roomOnlineAdapter.getItem(position);
            if (view.getId() == R.id.tv_apply_wheat) {
                naplesSeat(item.getUserId());
            } else if (view.getId() == R.id.iv_avatar) {
                Bundle bundle = new Bundle();
                bundle.putString("userId", item.getUserId());
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
            }
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                viewList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                viewList(false);
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.edSearch.setTextChangedListener(new SearchEditText.TextChangedListener() {
            @Override
            public void afterTextChanged(String message) {
                if (message == null) {
                    edContent = "";
                }
                pageNum = 1;
                viewList(false);
            }
        });
    }

    private void viewList(boolean isShowLoading) {
        String directSeedingId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directSeedingId", directSeedingId)
                .addParam("pageNum", pageNum)
                .setUrl(BaseRequestApi.URL_ROOM_ONLINE_LIST)
                .build()
                .postAsync(new ICallback<ListBean<OnlineListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<OnlineListBean> response) {
                        List<OnlineListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            roomOnlineAdapter.setList(rows);
                        } else {
                            roomOnlineAdapter.addData(rows);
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

    private void naplesSeat(String userId) {

        Map<String, Object> params = new HashMap<>();
        String directId = RoomDataManager.getInstance().getRoomDetails().getId();
        params.put("directId", directId);
        params.put("othUserId", userId);
        RoomSeatBean roomSeat = (RoomSeatBean) getArguments().getSerializable("roomSeat");
        if (roomSeat != null) {
            params.put("barleyNum", String.valueOf(roomSeat.getBarleyNum()));
        }
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_USER_NAPLES_SEAT))
                .addParams(params)
                .build().postAsync(new ICallback<String>(true) {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("已发送邀请");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

}
