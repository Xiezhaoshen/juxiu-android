package com.phyl.app.frame.ui.home.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.frame.bean.FriendBean;
import com.phyl.app.frame.ui.home.fragment.adapter.FriendAdapter;
import com.benben.frame.user.activity.UserDetailsActivity;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentHomeContactsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 联系人
 */
public class ContactsActivity extends BaseMVPActivity<FragmentHomeContactsBinding> {
    private int pageNum = 1;
    private FriendAdapter friendAdapter;

    public static void start(Context context) {
        Intent starter = new Intent(context, ContactsActivity.class);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_home_contacts;
    }

    @Override
    protected void onInitView() {
        initRecycleView();
        getFriendList(true);
    }

    @Override
    protected void onEvent() {

    }

    private void initRecycleView() {
        friendAdapter = new FriendAdapter();
        mBinding.recyclerView.setAdapter(friendAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getFriendList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getFriendList(false);
            }
        });
        friendAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.iv_avatar) {
                UserDetailsActivity.start(view.getContext(), friendAdapter.getItem(position).getId(), 0);
            } else if (view.getId() == R.id.tv_flow_status) {
                //关注方法
//                if (friendAdapter.getItem(position).getAttentionStatus() > 1) {
//                    cancelAttention(position, friendAdapter.getItem(position));
//                } else {
//                    attention(position, friendAdapter.getItem(position));
//                }
            }

//            else if (view.getId() == R.id.ll_go_room) {
//                Map<String, String> params = new HashMap<>();
//                if (!AccountManger.getInstance().getUserInfo().getUserId().equals(id)) {
//                    params.put("userId", id);
//                }
//                params.put("directId", directId);
//                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
//            }
        });
    }

    /**
     * @param isShowLoading
     */
    private void getFriendList(boolean isShowLoading) {
        ProRequest.get(this)
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("type", 0)
                .setUrl(BaseRequestApi.URL_MY_FRIEND)
                .build()
                .postAsync(new ICallback<ListBean<FriendBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<FriendBean> response) {
                        List<FriendBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            friendAdapter.setList(rows);
                        } else {
                            friendAdapter.addData(rows);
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
