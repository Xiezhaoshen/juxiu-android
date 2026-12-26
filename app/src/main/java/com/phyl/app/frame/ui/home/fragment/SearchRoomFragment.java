package com.phyl.app.frame.ui.home.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.ChatRoomListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.dynamic.bean.DynamicBean;
import com.benben.frame.user.activity.UserDetailsActivity;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentSearchListBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.phyl.app.frame.bean.FriendBean;
import com.phyl.app.frame.ui.home.fragment.adapter.FriendAdapter;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeRoomAdapter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SearchRoomFragment extends BaseMVPFragment<FragmentSearchListBinding> {
    private int pageNum = 1;
    private int type;
    private HomeRoomAdapter searchRoomAdapter;
    private String keywords;
    private FriendAdapter friendAdapter;

    public static SearchRoomFragment newInstance(int type) {
        Bundle args = new Bundle();
        args.putInt("type", type);
        SearchRoomFragment fragment = new SearchRoomFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_search_list;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getInt("type");
        }
        initAdapter();
    }

    private void initAdapter() {
        if (type == 1) {
            mBinding.recyclerView.setPadding(SizeUtils.dp2px(12), 0, SizeUtils.dp2px(12), 0);
            mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(2, SizeUtils.dp2px(12), false));
            searchRoomAdapter = new HomeRoomAdapter();
            mBinding.recyclerView.setLayoutManager(new GridLayoutManager(mActivity, 2));
            mBinding.recyclerView.setAdapter(searchRoomAdapter);
            searchRoomAdapter.setOnItemClickListener((adapter, view, position) -> {
                ChatRoomListBean item = searchRoomAdapter.getItem(position);
                String id = item.getId();
                Map<String, String> params = new HashMap<>();
                params.put("directId", id);
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
            });
            getChatRoomList(true);
        } else {
            friendAdapter = new FriendAdapter();
            mBinding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            friendAdapter.setOnItemChildClickListener((adapter, view, position) -> {
                if (view.getId() == R.id.iv_avatar) {
                    UserDetailsActivity.start(getContext(), friendAdapter.getItem(position).getId(), 0);
                } else if (view.getId() == R.id.tv_flow_status) {
                    //关注方法
                    if (friendAdapter.getItem(position).getAttentionStatus() <= 1) {
                        addAttention(friendAdapter.getItem(position).getId());
                    } else {
                        cancelAttention(friendAdapter.getItem(position).getId());
                    }
                }
//                else if (view.getId() == R.id.ll_go_room) {
//                    Map<String, String> params = new HashMap<>();
//                    if (!AccountManger.getInstance().getUserInfo().getUserId().equals(friendAdapter.getItem(position).getId())) {
//                        params.put("userId", friendAdapter.getItem(position).getId());
//                    }
//                    params.put("directId", friendAdapter.getItem(position).getDirectId());
//                    EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
//                }
            });
            mBinding.recyclerView.setAdapter(friendAdapter);
            getFriendList(true);
        }
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                if (type == 1) {
                    getChatRoomList(false);
                } else {
                    getFriendList(false);
                }
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                if (type == 1) {
                    getChatRoomList(false);
                } else {
                    getFriendList(false);
                }
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 获取房间列表
     *
     * @param isShowLoading
     */
    private void getChatRoomList(boolean isShowLoading) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("keywords", keywords)
                .setUrl(BaseRequestApi.URL_CHAT_LIST)
                .build()
                .postAsync(new ICallback<ListBean<ChatRoomListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<ChatRoomListBean> response) {
                        List<ChatRoomListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            searchRoomAdapter.setList(rows);
                        } else {
                            searchRoomAdapter.addData(rows);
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

    /**
     * 获取房间列表
     *
     * @param isShowLoading
     */
    private void getFriendList(boolean isShowLoading) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("keywords", keywords)
                .setUrl(BaseRequestApi.URL_USER_LIST)
                .build()
                .getAsync(new ICallback<ListBean<FriendBean>>(isShowLoading) {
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

    public void setSearchHint(String keyWords) {
        this.keywords = keyWords;
        pageNum = 1;
        if (type == 1) {
            getChatRoomList(false);
        } else {
            getFriendList(false);
        }
    }

    private void cancelAttention(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_CANCEL_ATTENTION, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                pageNum = 1;
                getFriendList(false);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void addAttention(String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_ADD_ATTENTION, params, new ICallback<DynamicBean>() {
            @Override
            public void onSuccess(DynamicBean bean) {
                pageNum = 1;
                getFriendList(false);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }
}
