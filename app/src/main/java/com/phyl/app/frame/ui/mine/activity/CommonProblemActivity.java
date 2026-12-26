package com.phyl.app.frame.ui.mine.activity;

import android.content.Intent;
import android.view.View;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.phyl.app.R;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.WebViewActivity;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.ActivityCommonProblemBinding;
import com.phyl.app.frame.ui.mine.adapter.CommonProblemAdapter;
import com.phyl.app.frame.ui.mine.bean.HelperListBean;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Route(path = RoutePathCommon.ACTIVITY_COMMON_PROBLEM)
public class CommonProblemActivity extends BaseMVPActivity<ActivityCommonProblemBinding> {
    private int pageNum;
    private CommonProblemAdapter commonProblemAdapter;
    private String type="1";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_common_problem;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("常见问题");
        type = getIntent().getStringExtra("type");
        initAdapter();
        queryHelpList();
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                queryHelpList();
            }
        });
        commonProblemAdapter = new CommonProblemAdapter();
        mBinding.recyclerView.setAdapter(commonProblemAdapter);
        commonProblemAdapter.setOnItemClickListener((adapter, view, position) -> {
            String content = commonProblemAdapter.getItem(position).getContent();
            String title = commonProblemAdapter.getItem(position).getTitle();
            Intent intent = new Intent(CommonProblemActivity.this, WebViewActivity.class);
            intent.putExtra("title", title);
            intent.putExtra("url", content);
            startActivity(intent);
        });
    }

    @Override
    protected void onEvent() {

    }

    private void queryHelpList() {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        mPresenter.addGet2(BaseRequestApi.URL_QUERY_HELP_LIST, params, new ICallback<List<HelperListBean>>() {
            @Override
            public void onSuccess(List<HelperListBean> list) {
                if (list == null){
                    return;
                }

                commonProblemAdapter.setList(list);
                mBinding.noData.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
                mBinding.recyclerView.setVisibility(list.isEmpty() ? View.GONE : View.VISIBLE);

                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
//                if (pageNum == 1) {
//
//                } else {
//                    commonProblemAdapter.addData(list);
//                }
//                if (list.size() >= 10) {
//                    mBinding.refreshLayout.setEnableLoadMore(true);
//                } else {
//                    mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
//                }

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
            }
        });
    }
}
