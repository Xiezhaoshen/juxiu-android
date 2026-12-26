package com.benben.frame.user.fragment;

import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.activity.UserDetailsActivity;
import com.benben.frame.user.adapter.UserFriendChildLineAdapter;
import com.benben.frame.user.adapter.UserFriendPatAdapter;
import com.benben.frame.user.bean.UserHandListBean;
import com.benben.bean.UserPatListBean;
import com.benben.frame.user.databinding.FragmentUserFriendPatBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/3/13 18:50
 * 拍拍关系
 *
 * @author bcai
 * @类说明
 */
public class UserFriendPatFragment extends BaseMVPFragment<FragmentUserFriendPatBinding> {

    private UserFriendPatAdapter mAdapter;
    private String userId;
    private int pageNum = 1;
    private UserFriendChildLineAdapter userFriendChildLineAdapter;

    public static UserFriendPatFragment newInstance(String userId) {
        Bundle args = new Bundle();
        args.putString("userId", userId);
        UserFriendPatFragment fragment = new UserFriendPatFragment();
        fragment.setArguments(args);
        return fragment;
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
            getPatList();
            getHandList();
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
            getPatList();
            getHandList();
        }
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_user_friend_pat;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        Bundle arguments = getArguments();
        if (arguments != null) {
            userId = arguments.getString("userId");
        }
    }

    private void initAdapter() {
        mBinding.recyclerViewPat.addItemDecoration(new EqualSpacingItemDecoration(3, 8, false));
        mAdapter = new UserFriendPatAdapter();
        userFriendChildLineAdapter = new UserFriendChildLineAdapter();
        mBinding.recyclerViewPat.setAdapter(mAdapter);
        mBinding.recyclerViewHand.setAdapter(userFriendChildLineAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            UserPatListBean item = mAdapter.getItem(position);
            String toUserId = item.getToUserId();
            UserDetailsActivity.start(getActivity(), toUserId, 0);
        });
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 拍拍关系
     */
    private void getPatList() {
        Map<String, Object> params = new ArrayMap<>();
        params.put("toUserId", userId);
        mPresenter.addGet2(BaseRequestApi.URL_PAT_LIST, params, new ICallback<ListBean<UserPatListBean>>(false) {
            @Override
            public void onSuccess(ListBean<UserPatListBean> response) {
                List<UserPatListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                mAdapter.setNewInstance(rows);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
            }
        });
    }

    private void getHandList() {
        Map<String, Object> params = new ArrayMap<>();
        params.put("toUserId", userId);
        mPresenter.addGet2(BaseRequestApi.URl_HAND_LIST, params, new ICallback<ListBean<UserHandListBean>>(false) {
            @Override
            public void onSuccess(ListBean<UserHandListBean> response) {
                List<UserHandListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                userFriendChildLineAdapter.setNewInstance(rows);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
            }
        });
    }
}
