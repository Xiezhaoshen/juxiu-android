package com.example.family_lib.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.dynamic.bean.DynamicBean;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyIncomeRecordsAdapter;
import com.example.family_lib.bean.FamilyIncomeRecordsBean;
import com.example.family_lib.databinding.FragmentFamilyIncomeRecordsBinding;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FamilyIncomeRecordsFragment extends BaseMVPFragment<FragmentFamilyIncomeRecordsBinding> implements OnRefreshLoadMoreListener {


    private int type;  //类型（1.房间收礼，2.私信收礼，3.动态收礼，4.红包收礼，5.活动收礼）
    private int page = 1;
    private int dateType = 3;  //时间类型（1.本日，2.本周，3.本月），默认与页面"本月"文案一致
    private String unionId;

    private List<FamilyIncomeRecordsBean.Rows> dataList = new ArrayList<>();
    private FamilyIncomeRecordsAdapter mAdapter;

    public static FamilyIncomeRecordsFragment newInstance(int type, String unionId) {
        FamilyIncomeRecordsFragment fragment = new FamilyIncomeRecordsFragment();
        Bundle args = new Bundle();
        args.putInt("type", type);
        args.putString("unionId", unionId);
        fragment.setArguments(args);
        return fragment;
    }

    public FamilyIncomeRecordsFragment() {
    }


    @Override
    protected int onLayoutId() {
        return R.layout.fragment_family_income_records;
    }

    @Override
    protected void onInitView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getInt("type", type);
            unionId = arguments.getString("unionId");
        }
        initAdapter();
        getList();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mAdapter = new FamilyIncomeRecordsAdapter();
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(getContext()));
        mBinding.rvContent.setAdapter(mAdapter);
    }

    private void getList() {

        Map<String, Object> params = new HashMap<>();
        params.put("unionId", unionId);
        params.put("type", type);
        params.put("dateType", dateType);
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        mPresenter.addGet2(FamilyRequestApi.URL_GUILD_INCOME_RECORD, params, new ICallback<FamilyIncomeRecordsBean>() {
            @Override
            public void onSuccess(FamilyIncomeRecordsBean bean) {
                mBinding.srlRefresh.finishRefresh();
                mBinding.srlRefresh.finishLoadMore();
                if (page == 1) {
                    dataList.clear();
                }
                List<FamilyIncomeRecordsBean.Rows> list = bean.getRows();
                if (list != null && list.size() > 0) {
                    dataList.addAll(list);
                }

                mAdapter.setList(dataList);

                if (dataList.size() > 0) {
                    mBinding.emptyView.setVisibility(View.GONE);
                } else {
                    mBinding.emptyView.setVisibility(View.VISIBLE);
                }

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    @Override
    protected void onEvent() {
    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page + 1;
        getList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        getList();
    }

    public void refreshData(int type) {
        page = 1;
        dateType = type;
        getList();
    }
}
