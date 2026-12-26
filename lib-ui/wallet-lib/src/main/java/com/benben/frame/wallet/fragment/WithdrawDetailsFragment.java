package com.benben.frame.wallet.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.wallet.R;
import com.benben.frame.wallet.adapter.WithdrawDetailsAdapter;
import com.benben.frame.wallet.bean.ShouyiBean;
import com.benben.frame.wallet.databinding.FragmentWithdrawDetailsBinding;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WithdrawDetailsFragment extends BaseMVPFragment<FragmentWithdrawDetailsBinding> {

    int type = 0;
    int month = 0;
    int year = 0;
    private WithdrawDetailsAdapter withdrawDetailsAdapter;
    private int pageNum = 1;

    public static WithdrawDetailsFragment getInstance(int type, int year, int month) {
        WithdrawDetailsFragment fragment = new WithdrawDetailsFragment();
        Bundle args = new Bundle();
        args.putInt("type", type);
        args.putInt("month", month);
        args.putInt("year", year);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_withdraw_details;
    }

    @Override
    protected void onInitView() {
        type = getArguments().getInt("type", 0);
        month = getArguments().getInt("month", 0);
        year = getArguments().getInt("year", 0);

        initAdapter();
    }

    private void initAdapter() {

        withdrawDetailsAdapter = new WithdrawDetailsAdapter();
        mBinding.crvView.setAdapter(withdrawDetailsAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getData(pageNum);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getData(pageNum);
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    public void selectData(int year, int month) {
        try {


            this.year = year;
            this.month = month;
            pageNum = 1;
            getData(1);
        } catch (Exception e) {
        }
    }

    //获取内容
    public void getData(int page) {
        //
        Map<String, Object> params = new HashMap<>();

        params.put("month", month);
        params.put("year", year);
        params.put("pageNum", page);
        params.put("pageSize", 20);


        String url = "";

        switch (type) {
            case 1:
                url = BaseRequestApi.URL_USERACCOUNT_INCOMEBILL;
                break;
            case 2:
                url = BaseRequestApi.URL_USERACCOUNT_RECHARGEBILL;
                break;
            case 3:
                url = BaseRequestApi.URL_USERACCOUNT_CONSUMPTIONBILL;
                break;
            case 4:
                url = BaseRequestApi.URL_USERACCOUNT_WITHDRAWBILL;
                break;

        }
        mPresenter.addGet2(url, params, new ICallback<ListBean<ShouyiBean>>() {

            @Override
            public void onSuccess(ListBean<ShouyiBean> response) {
                List<ShouyiBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    mBinding.emptyView.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                    withdrawDetailsAdapter.setList(rows);
                } else {
                    withdrawDetailsAdapter.addData(rows);
                }
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }
}
