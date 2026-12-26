package com.benben.dome.settings;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.dome.settings.adapter.CertListAdapter;
import com.benben.dome.settings.bean.CertListBean;
import com.benben.dome.settings.databinding.ActivityCertListBinding;
import com.benben.frame.base.BaseGoto;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CertListActivity extends BaseMVPActivity<ActivityCertListBinding> {


    private int pageNum = 1;
    private CertListAdapter certListAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_cert_list;
    }

    @Override
    protected void onInitView() {

        certListAdapter = new CertListAdapter();
        mBinding.recyclerView.setAdapter(certListAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                initData();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                initData();
            }
        });
        certListAdapter.setOnItemClickListener((adapter, view, position) -> {
            CertListBean item = certListAdapter.getItem(position);
            String content = item.getContent();
            BaseGoto.toWebView(CertListActivity.this, item.getName(), content);
        });
        initData();
    }

    private void initData() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        mPresenter.addGet2(BaseRequestApi.URL_QUALIFICATION, params, new ICallback<ListBean<CertListBean>>() {

            @Override
            public void onSuccess(ListBean<CertListBean> response) {
                List<CertListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    certListAdapter.setList(rows);
                } else {
                    certListAdapter.addData(rows);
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

    @Override
    protected void onEvent() {

    }

}