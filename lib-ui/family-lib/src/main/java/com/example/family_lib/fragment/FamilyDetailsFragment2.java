package com.example.family_lib.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.BaseGoto;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.ConfigValueBean;
import com.benben.frame.base.commonRequest.AgreementUtils;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.wallet.adapter.WithdrawDetailsAdapter;
import com.benben.frame.wallet.bean.ShouyiBean;

import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.widget.customrecyclerview.BaseCustomRecyclerView;
import com.blankj.utilcode.util.ActivityUtils;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyShouyiDetailsAdapter;
import com.example.family_lib.bean.GonghuiShoujiBean;
import com.example.family_lib.bean.ZhuboListBean;
import com.example.family_lib.databinding.FragmentFamily2Binding;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FamilyDetailsFragment2 extends BaseMVPFragment<FragmentFamily2Binding> {

    private String                     type  = "";
    private int                        stype = 0;
    private int                        month = 0;
    private int                        year  = 0;
    private int                        page  = 0;
    private FamilyShouyiDetailsAdapter mAdapter;

    public static FamilyDetailsFragment2 getInstance(String type) {
        FamilyDetailsFragment2 fragment = new FamilyDetailsFragment2();
        Bundle args = new Bundle();
        args.putString("type", type);

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_family_2;
    }

    @Override
    protected void onInitView() {
        type = getArguments().getString("type");

        initAdapter();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                page++;
                getData(page);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page = 1;
                getData(page);
            }
        });

        mBinding.rvList.setLayoutManager(new LinearLayoutManager(mActivity));

        mAdapter = new FamilyShouyiDetailsAdapter();
        mBinding.rvList.setAdapter(mAdapter);
        getData(1);
    }

    @Override
    protected void onEvent() {
        mBinding.tvguize.setOnClickListener(view -> {
            ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CONFIG_VALUE))
                    .addParam("configGroup", "zcRelationDesc")
                    .addParam("configName", "zcRelationDesc")
                    .build().getAsync(new ICallback<ConfigValueBean>() {
                        @Override
                        public void onSuccess(ConfigValueBean response) {
                            BaseGoto.toWebView(mActivity, response.getTitle(), response.getConfigValue());
                        }

                        @Override
                        public void onFail(String errorCode, String errorMsg) {

                        }

                    });
        });
    }

    public void selectData(int year, int month) {
        try {
            this.year = year;
            this.month = month;
            getData(1);
        } catch (Exception e) {
        }
    }

    //获取内容
    public void getData(int page) {
        //
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        params.put("unionId", type);
        mPresenter.addPost2(FamilyRequestApi.getUrl(FamilyRequestApi.URL_UNION_UNIONINCOMELIST), params, new ICallback<ListBean<GonghuiShoujiBean>>() {
            @Override
            public void onSuccess(ListBean<GonghuiShoujiBean> response) {
                initData(response.getRows());
                mBinding.tvJinbi.setText(response.getTotal() + "");
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }

    private void initData(List<GonghuiShoujiBean> rows) {
        mBinding.srlRefresh.finishRefresh();
        mBinding.srlRefresh.finishLoadMore();
        if (page == 1) {
            mAdapter.setNewInstance(rows);
        } else {
            mAdapter.addData(rows);
        }
        if (rows.size() < BaseRequestApi.PAGE_SIZE) {
            mBinding.srlRefresh.finishLoadMoreWithNoMoreData();
        } else {
            mBinding.srlRefresh.setEnableLoadMore(true);
        }
        if (mAdapter.getData().size() > 0) {
            mBinding.emptyLayout.setVisibility(View.GONE);
        } else {
            mBinding.emptyLayout.setVisibility(View.VISIBLE);
        }
    }
}
