package com.benben.frame.user.activity;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.MyInviteAdapter;
import com.benben.frame.user.bean.InviteFriendsBean;
import com.benben.frame.user.bean.MyInviteBean;
import com.benben.frame.user.databinding.ActivityMyInviteFrientsBinding;
import com.benben.frame.wallet.bean.WithdrawRecordsBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyInviteFriendsActivity extends BaseMVPActivity<ActivityMyInviteFrientsBinding> implements OnRefreshLoadMoreListener {


    private MyInviteAdapter myInviteAdapter;
    private String keyWord = "";
    private int page = 1;

    private List<MyInviteBean.Records> dataList = new ArrayList<>();
    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_invite_frients;
    }

    @Override
    protected void onInitView() {
        centerTitle.setText("我的邀请");
        getInviteInfo();
        getList();
        initAdapter();
    }

    private void initAdapter() {
        mBinding.srf.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        myInviteAdapter = new MyInviteAdapter();
        mBinding.rvContent.setAdapter(myInviteAdapter);
        myInviteAdapter.setOnItemClickListener((adapter, view, position) -> {
            Bundle bundle = new Bundle();
            bundle.putString("userId", dataList.get(position).getUserId());
            routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS,bundle);
        });
    }

    private void getList() {

        Map<String, Object> params = new HashMap<>();
        params.put("inviteIdNum", keyWord);
        params.put("pageNo",page);
        params.put("pageSize",BaseRequestApi.PAGE_SIZE);
        mPresenter.addPost2(BaseRequestApi.URL_INVITE_LIST,params, new ICallback<MyInviteBean>() {

            @Override
            public void onSuccess(MyInviteBean response) {
                mBinding.srf.finishRefresh();
                mBinding.srf.finishLoadMore();

                List<MyInviteBean.Records> list = response.getRecords();
                if (list != null){
                    dataList.addAll(list);
                }
                myInviteAdapter.setList(dataList);

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    @Override
    protected void onEvent() {

        mBinding.tvSearch.setOnClickListener(v -> {
            keyWord = mBinding.etSearch.getText().toString();
            page = 1;
            dataList.clear();
            getList();
        });
    }

    private void getInviteInfo() {

        Map<String, Object> params = new HashMap<>();
        mPresenter.addPost2(BaseRequestApi.URL_INVITE_DETAILS,params, new ICallback<InviteFriendsBean>() {

            @Override
            public void onSuccess(InviteFriendsBean response) {
                mBinding.tvInviteNumDay.setText(response.getTodayInvitNum());
                mBinding.tvInviteProfitDay.setText(response.getTodayProfit());

                mBinding.tvInviteNumWeek.setText(response.getWeekInvitNum());
                mBinding.tvInviteProfitWeek.setText(response.getWeekProfit());

                mBinding.tvInviteNumAll.setText(response.getAllInvitNum());
                mBinding.tvInviteProfitAll.setText(response.getAllProfit());

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page+1;
        getList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        dataList.clear();
        getList();
    }
}