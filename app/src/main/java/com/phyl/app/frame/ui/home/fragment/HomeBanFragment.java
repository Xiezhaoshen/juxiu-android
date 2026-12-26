package com.phyl.app.frame.ui.home.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.adapter.HomeGameMoreAdapter;
import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.ChatRoomListBean;
import com.benben.bean.GameCategoriesBean;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.FragmentHomeBanBinding;
import com.phyl.app.frame.ui.home.activity.AllGameSearchActivity;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeRoomAdapter;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

/**
 * 首页-开黑
 */
public class HomeBanFragment extends BaseMVPFragment<FragmentHomeBanBinding> {

    private HomeGameMoreAdapter homeGameMoreAdapter;
    private HomeRoomAdapter homeRoomAdapter;
    private int pageNum = 1;
    private String selectId = "";

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && isResumed()) {

            if (ObjectUtils.isNotEmpty(selectId)) {
                pageNum = 1;
                getRoomList(false, selectId);
            }

        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {

            if (ObjectUtils.isNotEmpty(selectId)) {
                pageNum = 1;
                getRoomList(false, selectId);
            }
        }
    }

    public static HomeBanFragment newInstance() {
        Bundle args = new Bundle();
        HomeBanFragment fragment = new HomeBanFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_home_ban;
    }

    @Override
    protected void onInitView() {
        mBinding.tvMoreGame.measure(0, 0);
        mBinding.rlGame.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                outRect.left = SizeUtils.dp2px(parent.getChildAdapterPosition(view) == 0 ? 12 : 10);
                if (parent.getChildAdapterPosition(view) == parent.getAdapter().getItemCount() - 1) {
                    outRect.right = mBinding.tvMoreGame.getMeasuredWidth();
                }
            }
        });
        homeGameMoreAdapter = new HomeGameMoreAdapter();
        mBinding.rlGame.setAdapter(homeGameMoreAdapter);

        homeGameMoreAdapter.setOnItemClickListener((adapter, view, position) -> {
            GameCategoriesBean gameCategoriesBean = homeGameMoreAdapter.setSelectItem(position);
            if (gameCategoriesBean != null) {
                selectId = gameCategoriesBean.getId();
            }
            mBinding.rlGame.scrollToPosition(position);
            getRoomList(true, selectId);
        });
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    outRect.top = SizeUtils.dp2px(15);
                } else {
                    outRect.top = SizeUtils.dp2px(10);
                }
                outRect.left = SizeUtils.dp2px(15);
                outRect.right = SizeUtils.dp2px(15);
            }
        });
        homeRoomAdapter = new HomeRoomAdapter();
        mBinding.recyclerView.setAdapter(homeRoomAdapter);
        getGameList();
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getRoomList(false, selectId);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getRoomList(false, selectId);
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.tvMoreGame.setOnClickListener(v -> openActivity(AllGameSearchActivity.class));
    }

    private void getGameList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .setUrl(BaseRequestApi.URL_GAME_LIST)
                .build()
                .getAsync(new ICallback<List<GameCategoriesBean>>(true) {
                    @Override
                    public void onSuccess(List<GameCategoriesBean> response) {
                        if (response == null) {
                            response = new ArrayList<>();
                        }
                        if (ObjectUtils.isNotEmpty(response)) {
                            mBinding.tvMoreGame.setVisibility(View.VISIBLE);
                            int selectPosition = 0;
                            if (ObjectUtils.isNotEmpty(selectId)) {
                                for (int i = 0; i < response.size(); i++) {
                                    if (response.get(i).getId().equals(selectId)) {
                                        response.get(i).setSelect(true);
                                        selectPosition = i;
                                        break;
                                    }
                                }
                            } else {
                                response.get(selectPosition).setSelect(true);
                            }
                            GameCategoriesBean gameCategoriesBean = response.get(selectPosition);
                            selectId = gameCategoriesBean.getId();
                            homeGameMoreAdapter.setList(response);
                            mBinding.rlGame.scrollToPosition(selectPosition);
                            getRoomList(true, selectId);
                        } else {
                            mBinding.tvMoreGame.setVisibility(View.GONE);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 获取房间列表
     *
     * @param isShowLoading
     */
    private void getRoomList(boolean isShowLoading, String gameId) {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("gameId", gameId)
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
                            homeRoomAdapter.setList(rows);
                            mBinding.emptyLayout.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                        } else {
                            homeRoomAdapter.addData(rows);
                        }
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                        if (rows.size() < 10) {
                            mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            mBinding.refreshLayout.setEnableLoadMore(true);
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                    }
                });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void message(MessageEvent event) {
        int type = event.getType();
        if (type == MessageEvent.REFRESH_GAME_LIST) {
            selectId = (String) event.getData();
            getGameList();
        }
    }

    @Override
    public boolean isEventBus() {
        return true;
    }
}
