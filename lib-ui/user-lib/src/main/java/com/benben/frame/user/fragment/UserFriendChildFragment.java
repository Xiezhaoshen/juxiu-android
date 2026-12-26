package com.benben.frame.user.fragment;

import static com.benben.bean.UserFriendInfoBean.TYPE_FRIEND;
import static com.benben.bean.UserFriendInfoBean.TYPE_NORMAL;

import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;

import com.benben.basecommon.imageload.ImageLoader;
import com.benben.bean.UserFriendInfoBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.user.R;
import com.benben.frame.user.activity.SelectFriendActivity;
import com.benben.frame.user.activity.UserDetailsActivity;
import com.benben.frame.user.adapter.UserFriendListAdapter;
import com.benben.frame.user.databinding.FragmentUserFriendChildBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/3/13 18:50
 * 挚友关系
 *
 * @author bcai
 * @类说明
 */
public class UserFriendChildFragment extends BaseMVPFragment<FragmentUserFriendChildBinding> {

    private UserFriendListAdapter mAdapter;
    private String userId;
    private String cpUserId;

    public static UserFriendChildFragment newInstance(String userId) {
        Bundle args = new Bundle();
        args.putString("userId", userId);
        UserFriendChildFragment fragment = new UserFriendChildFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_user_friend_child;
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
            getBestFriendInfo();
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
            getBestFriendInfo();
        }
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
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(3, 16, false));
        mAdapter = new UserFriendListAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mBinding.refreshLayout.setEnableLoadMore(false);
        mBinding.refreshLayout.setEnableRefresh(false);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            UserFriendInfoBean.FriendListDTO item = mAdapter.getItem(position);
            int itemType = item.getItemType();
            if (itemType == TYPE_FRIEND) {
                UserDetailsActivity.start(mBinding.getRoot().getContext(), item.getUserId(), 0);
            } else if (itemType == TYPE_NORMAL) {
                SelectFriendActivity.start(mBinding.getRoot().getContext(), 1);
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.ivHeaderFriend.setOnClickListener(v -> {
            if (ObjectUtils.isEmpty(cpUserId)) {
                if (!AccountManger.getInstance().getUserId().equals(userId)) {
                    return;
                }
                SelectFriendActivity.start(mBinding.getRoot().getContext(), 2);
            } else {
                UserDetailsActivity.start(mBinding.getRoot().getContext(), cpUserId, 0);
            }
        });
    }

    private void getBestFriendInfo() {
        Map<String, Object> params = new ArrayMap<>();
        params.put("toUserId", userId);
        mPresenter.addGet2(BaseRequestApi.URL_BEST_FRIEND, params, new ICallback<UserFriendInfoBean>(false) {
            @Override
            public void onSuccess(UserFriendInfoBean response) {
                String leftUserAvatar = response.getLeftUserAvatar();
                String leftUserName = response.getLeftUserName();
                ImageLoader.loadNetImage(mBinding.ivHeader.getContext(), leftUserAvatar, R.mipmap.ava_default, mBinding.ivHeader);
                mBinding.tvName.setText(leftUserName);
                cpUserId = response.getRightUserId();
                String dayNum = "";
                String rightUserAvatar = "";
                String rightUserName = "";
                String grade = "";
                if (ObjectUtils.isNotEmpty(cpUserId)) {
                    dayNum = String.format("相伴%s天", response.getDayNum());
                    rightUserAvatar = response.getRightUserAvatar();
                    rightUserName = response.getRightUserName();
                    grade = String.format("Lv.%s CP", response.getGrade());
                    mBinding.tvFriendLevel.setVisibility(View.VISIBLE);
                } else {
                    mBinding.tvFriendLevel.setVisibility(View.GONE);
                }
                mBinding.tvFriendTime.setText(dayNum);
                if (ObjectUtils.isEmpty(rightUserAvatar)) {
                    mBinding.ivHeaderFriend.setImageResource(R.mipmap.ic_add_cp);
                    mBinding.ivHeaderFriend.setBorderWidth(0f);
                } else {
                    ImageLoader.loadNetImage(mBinding.ivHeaderFriend.getContext(), rightUserAvatar, R.mipmap.ava_default, mBinding.ivHeaderFriend);
                    mBinding.ivHeaderFriend.setBorderWidth(R.dimen.dp_0_5);
                }
                mBinding.tvNameFriend.setText(rightUserName);
                mBinding.tvFriendLevel.setText(grade);
                setFriendList(response);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void setFriendList(UserFriendInfoBean response) {
        if (response == null) {
            return;
        }
        List<UserFriendInfoBean.FriendListDTO> friendList = response.getFriendList();
        if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
            int friendNum = response.getFriendNum();
            if (friendList == null) {
                friendList = new ArrayList<>();
            }
            int size = friendList.size();
            int i = friendNum - size;
            if (i > 0) {
                for (int j = 0; j < i; j++) {
                    UserFriendInfoBean.FriendListDTO friendListDTO = new UserFriendInfoBean.FriendListDTO();
                    friendListDTO.setUserId("-1");
                    friendList.add(friendListDTO);
                }
            }
            UserFriendInfoBean.FriendListDTO friendListDTO = new UserFriendInfoBean.FriendListDTO();
            friendListDTO.setUserId("normal");
            friendList.add(friendListDTO);
            mAdapter.setNewInstance(friendList);
        } else {
            mAdapter.setNewInstance(friendList);
        }
    }
}
