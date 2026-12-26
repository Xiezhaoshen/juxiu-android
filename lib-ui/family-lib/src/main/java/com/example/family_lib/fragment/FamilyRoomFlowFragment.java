package com.example.family_lib.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.family_lib.R;
import com.example.family_lib.activity.FamilyRoomFlowActivity;
import com.example.family_lib.adapter.FamilyRoomFlowAdapter;
import com.example.family_lib.bean.FamilyRoomListBean;
import com.example.family_lib.databinding.FragmentFamilyRoomFlowBinding;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 公会房间流水
 */
public class FamilyRoomFlowFragment extends BaseMVPFragment<FragmentFamilyRoomFlowBinding> {

    private String familyId;
    private FamilyRoomFlowAdapter familyRoomFlowAdapter;
    private int pageNum = 1;

    public static FamilyRoomFlowFragment newInstance(String mFamilyId) {
        Bundle args = new Bundle();
        FamilyRoomFlowFragment fragment = new FamilyRoomFlowFragment();
        args.putString("familyId", mFamilyId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_family_room_flow;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            familyId = arguments.getString("familyId");
        }
        initAdapter();
    }

    private void initAdapter() {
        familyRoomFlowAdapter = new FamilyRoomFlowAdapter();
        mBinding.recyclerView.setAdapter(familyRoomFlowAdapter);
        familyRoomFlowAdapter.setOnItemClickListener((adapter, view, position) -> {
            FamilyRoomListBean item = familyRoomFlowAdapter.getItem(position);
            FamilyRoomFlowActivity.start(getActivity(), item.getId());
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getRoomList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getRoomList();
            }
        });
        getRoomList();
    }

    @Override
    protected void onEvent() {

    }

    private void getRoomList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("unionId", familyId)
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .setUrl(BaseRequestApi.URL_UNION_ROOM_LIST)
                .build()
                .getAsync(new ICallback<ListBean<FamilyRoomListBean>>() {
                    @Override
                    public void onSuccess(ListBean<FamilyRoomListBean> response) {
                        List<FamilyRoomListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            familyRoomFlowAdapter.setList(rows);
                        } else {
                            familyRoomFlowAdapter.addData(rows);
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
