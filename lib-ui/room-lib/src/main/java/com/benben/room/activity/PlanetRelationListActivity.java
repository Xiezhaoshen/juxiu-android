package com.benben.room.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.PlanetRelationListAdapter;
import com.benben.room.bean.PlanetRelationListBean;
import com.benben.room.databinding.ActivityPlanetRelationListBinding;
import com.blankj.utilcode.util.ObjectUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 牵手关系
 */
public class PlanetRelationListActivity extends BaseMVPActivity<ActivityPlanetRelationListBinding> {
    private int pageNum=1;
    private PlanetRelationListAdapter planetRelationListAdapter;
    private String key = "";

    @Override
    protected int onLayoutId() {
        return R.layout.activity_planet_relation_list;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getPage(true);
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getPage(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getPage(false);
            }
        });
        planetRelationListAdapter = new PlanetRelationListAdapter();
        mBinding.recyclerView.setAdapter(planetRelationListAdapter);
        planetRelationListAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            PlanetRelationListBean item = planetRelationListAdapter.getItem(position);
            Bundle bundle = new Bundle();
            if (view.getId() == R.id.iv_left_avatar) {
                String userId = item.getUserId();
                bundle.putString("userId", userId);
            } else if (view.getId() == R.id.iv_right_avatar) {
                String userId = item.getToUserId();
                bundle.putString("userId", userId);
            }
            routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
        });
    }

    @Override
    protected void onEvent() {
        mBinding.edSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                key = editable.toString().trim();
                if (ObjectUtils.isEmpty(key)) {
                    key = "";
                }
                getPage(false);
            }
        });
    }

    private void getPage(boolean isShowLoading) {
        ProRequest.get(this)
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("keyword", key)
                .setUrl(BaseRequestApi.URL_RELATION_HEART_PAGE)
                .build()
                .postAsync(new ICallback<ListBean<PlanetRelationListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<PlanetRelationListBean> response) {
                        List<PlanetRelationListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.emptyLayout.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            planetRelationListAdapter.setList(rows);
                        } else {
                            planetRelationListAdapter.addData(rows);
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
