package com.benben.frame.user.fragment;

import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.UserTitleChildAdapter;
import com.benben.frame.user.bean.MyGiftListBean;
import com.benben.frame.user.databinding.FragmentUserGiftTitleBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/3/13 15:54
 *
 * @author bcai
 * @类说明
 */
public class UserGiftTitleFragment extends BaseMVPFragment<FragmentUserGiftTitleBinding> {

    private int type;//0收到的礼物 1冠名礼物
    private String userId;
    private int pageNum = 1;
    private UserTitleChildAdapter userTitleChildAdapter;

    public static UserGiftTitleFragment newInstance(int type, String userId) {
        Bundle args = new Bundle();
        args.putInt("type", type);
        args.putString("userId", userId);
        UserGiftTitleFragment fragment = new UserGiftTitleFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_user_gift_title;
    }
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && isResumed()) {
            if (ObjectUtils.isEmpty(userId)) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    userId = arguments.getString("userId");
                }
            }
            getNamingList(false);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            if (ObjectUtils.isEmpty(userId)) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    userId = arguments.getString("userId");
                }
            }
            getNamingList(false);
        }
    }
    @Override
    protected void onInitView() {
        initAdapter();
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getInt("type");
            userId = arguments.getString("userId");
        }
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getNamingList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getNamingList(false);
            }
        });
        mBinding.recyclerView.setLayoutManager(new GridLayoutManager(mActivity, 2));
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(2, 16, false));
        userTitleChildAdapter = new UserTitleChildAdapter();
        mBinding.recyclerView.setAdapter(userTitleChildAdapter);
    }

    @Override
    protected void onEvent() {

    }

    private void getNamingList(boolean isShowLoading) {
        Map<String, Object> params = new ArrayMap<>();
        params.put("toUserId", userId);
        mPresenter.addGet2(BaseRequestApi.URL_NAMING_GIFT_LIST, params, new ICallback<ListBean<MyGiftListBean>>(isShowLoading) {
            @Override
            public void onSuccess(ListBean<MyGiftListBean> response) {
                List<MyGiftListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    userTitleChildAdapter.setList(rows);
                    mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                } else {
                    userTitleChildAdapter.addData(rows);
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
