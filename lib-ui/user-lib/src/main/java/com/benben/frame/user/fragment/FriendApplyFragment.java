package com.benben.frame.user.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.activity.UserDetailsActivity;
import com.benben.frame.user.adapter.FriendApplyAdapter;
import com.benben.frame.user.bean.FriendApplyBean;
import com.benben.frame.user.databinding.FragmentFriendApplyBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 挚友申请
 */
public class FriendApplyFragment extends BaseMVPFragment<FragmentFriendApplyBinding> {
    private int pageNum = 1;
    private int type = 1;
    private FriendApplyAdapter friendApplyAdapter;

    public static FriendApplyFragment newInstance(int type) {
        Bundle args = new Bundle();
        args.putInt("type", type);
        FriendApplyFragment fragment = new FriendApplyFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && isResumed()) {
            pageNum = 1;
            friendApplyList(true);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            pageNum = 1;
            friendApplyList(true);
        }
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_friend_apply;
    }

    @Override
    protected void onInitView() {
        //1:收到的，2：发出的
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getInt("type");
        }
        initAdapter();
    }

    private void initAdapter() {
        friendApplyAdapter = new FriendApplyAdapter(type);
        mBinding.recyclerView.setAdapter(friendApplyAdapter);

        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onRefresh(@NonNull com.scwang.smartrefresh.layout.api.RefreshLayout refreshLayout) {
                pageNum = 1;
                friendApplyList(false);
            }

            @Override
            public void onLoadMore(@NonNull com.scwang.smartrefresh.layout.api.RefreshLayout refreshLayout) {
                pageNum++;
                friendApplyList(false);
            }
        });
        friendApplyAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_agree_apply) {
                bestAudit(position, friendApplyAdapter.getItem(position).getId(), 1);
            } else if (view.getId() == R.id.tv_refuse_apply) {
                bestAudit(position, friendApplyAdapter.getItem(position).getId(), 2);
            } else if (view.getId() == R.id.iv_avatar) {
                UserDetailsActivity.start(getContext(), type == 1 ? friendApplyAdapter.getItem(position).getUserId() : friendApplyAdapter.getItem(position).getToUserId(), 0);
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    private void friendApplyList(boolean isShowLoading) {
        ProRequest.get(getActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("type", type)
                .setUrl(BaseRequestApi.URL_FRIEND_APPLY_LIST)
                .build()
                .postAsync(new ICallback<ListBean<FriendApplyBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<FriendApplyBean> response) {
                        List<FriendApplyBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            friendApplyAdapter.setList(rows);
                        } else {
                            friendApplyAdapter.addData(rows);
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

    /**
     * 审核
     *
     * @param position
     * @param bestFriendId
     * @param status
     */
    private void bestAudit(int position, String bestFriendId, int status) {
        ProRequest.get(getActivity())
                .addParam("bestFriendId", bestFriendId)
                .addParam("status", status)
                .setUrl(BaseRequestApi.URL_BEST_FRIEND_AUDIT)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        FriendApplyBean item = friendApplyAdapter.getItem(position);
                        item.setApplyStatus(status);
                        friendApplyAdapter.notifyItemChanged(position, "applyStatus");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
