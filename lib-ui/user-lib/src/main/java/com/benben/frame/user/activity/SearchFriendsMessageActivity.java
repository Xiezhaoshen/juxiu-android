package com.benben.frame.user.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.bean.FriendListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.SearchFriendAdapter;
import com.benben.frame.user.databinding.ActivitySearchFriendsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 创建日期   2024/11/13 15:23
 *
 * @author bcai
 * @类说明
 */
public class SearchFriendsMessageActivity extends BaseMVPActivity<ActivitySearchFriendsBinding> implements OnRefreshLoadMoreListener {

    private int page = 1;
    private String searchContent = "";

    private SearchFriendAdapter mAdapter;


    @Override
    protected int onLayoutId() {
        return R.layout.activity_search_friends;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        initEidt();
        getFriendList(true);
    }

    @Override
    protected void onEvent() {
        mBinding.imgBack.setOnClickListener(v -> {
            finish();
        });
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mAdapter = new SearchFriendAdapter();
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mBinding.rvContent.setAdapter(mAdapter);
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            FriendListBean item = mAdapter.getItem(position);
            if (view.getId() == R.id.iv_avatar) {
                Bundle bundle = new Bundle();
                bundle.putString("userId", item.getId());
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
            }
        });
    }


    private void initEidt() {
        mBinding.editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                page = 1;
                if (s == null) {
                    s = "";
                }
                SearchFriendsMessageActivity.this.searchContent = s.toString();
                getFriendList(false);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }

    private void setSearch(String searchContent) {
        this.searchContent = searchContent;
        if (TextUtils.isEmpty(searchContent)) {
            ToastUtils.showShort("请输入搜索内容");
            return;
        }
        getFriendList(false);
    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page + 1;
        getFriendList(false);
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        getFriendList(false);
    }

    /**
     * 好友列表
     *
     * @param isShowLoading
     */
    private void getFriendList(boolean isShowLoading) {
        ProRequest.get(this).addParam("pageNum", page)
                .addParam("pageSize", 10)
                .addParam("name", searchContent)
                .setUrl(BaseRequestApi.URL_USER_MY_FRIEND_LIST)
                .build()
                .postAsync(new ICallback<ListBean<FriendListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<FriendListBean> response) {
                        List<FriendListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (page == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            mAdapter.setList(rows);
                        } else {
                            mAdapter.addData(rows);
                        }
                        if (rows.size() >= 10) {
                            mBinding.srlRefresh.setEnableLoadMore(true);
                        } else {
                            mBinding.srlRefresh.finishLoadMoreWithNoMoreData();
                        }
                        mBinding.srlRefresh.finishRefresh();
                        mBinding.srlRefresh.finishLoadMore();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mBinding.srlRefresh.finishRefresh();
                        mBinding.srlRefresh.finishLoadMore();
                    }
                });
    }

}
