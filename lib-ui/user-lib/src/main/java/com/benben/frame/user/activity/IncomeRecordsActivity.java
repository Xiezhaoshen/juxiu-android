package com.benben.frame.user.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Bundle;
import android.view.View;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.IncomeRecordsAdapter;
import com.benben.frame.user.bean.IncomeRecordsBean;
import com.benben.frame.user.databinding.ActivityIncomeRecordsBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 收支记录
 */
public class IncomeRecordsActivity extends BaseMVPActivity<ActivityIncomeRecordsBinding> {


    private IncomeRecordsAdapter adapter;

    private int page = 1;

    private List<IncomeRecordsBean.Records> dataList = new ArrayList<>();

    @Override
    protected int onLayoutId() {
        return R.layout.activity_income_records;
    }

    @Override
    protected void onInitView() {
        initAdapter();
    }

    private void initAdapter() {
        centerTitle.setText("收支记录");
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        adapter = new IncomeRecordsAdapter();
        mBinding.rvContent.setAdapter(adapter);

        getList();
    }

    private void getList() {

        Map<String, Object> params = new HashMap<>();
        params.put("pageNo", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        mPresenter.addPost2(BaseRequestApi.URL_GOLD_LIST, params,new ICallback<IncomeRecordsBean >() {
            @Override
            public void onSuccess(IncomeRecordsBean bean) {
                mBinding.srlRefresh.finishRefresh();
                mBinding.srlRefresh.finishLoadMore();
                if (page == 1){
                    dataList.clear();
                }
                List<IncomeRecordsBean.Records> list = bean.getRecords();
                if (list.size()>0){
                    dataList.addAll(list);
                }

                adapter.setList(dataList);

                if (dataList.size()>0){
                    mBinding.noData.setVisibility(View.GONE);
                }else{
                    mBinding.noData.setVisibility(View.VISIBLE);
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
}