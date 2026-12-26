package com.example.family_lib.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyManagerAdapter;
import com.example.family_lib.bean.FamilyManagerBean;
import com.example.family_lib.bean.ZhuboListBean;
import com.example.family_lib.databinding.ActivityFamilyManagerBinding;
import com.example.family_lib.pop.SetFamilyManagerPop;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FamilyManagerActivity extends BaseMVPActivity<ActivityFamilyManagerBinding> implements OnRefreshListener, OnRefreshLoadMoreListener {


    private String mFamilyId;
    private int page = 1;
    private FamilyManagerAdapter mAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_manager;
    }

    @Override
    protected void onInitView() {
        mFamilyId = getIntent().getStringExtra("mFamilyId");
        initAdapter();
        getData();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new FamilyManagerAdapter();
        mBinding.rvContent.setAdapter(mAdapter);

        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            ZhuboListBean bean = mAdapter.getData().get(position);
            if (view.getId() == R.id.tv_cancel) {
                AppDialogUtils.showTwoBTDialog("提示", "确定移除该管理员？", "取消", "确定", () -> {
                    cancelManager(mFamilyId, bean.getId(), position);
                });
            }
        });


        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                ZhuboListBean bean = mAdapter.getData().get(position);
                Bundle bundle = new Bundle();
                bundle.putString("userId", bean.getId());
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    //获取内容
    public void getData() {
        //
        Map<String, Object> params = new HashMap<>();
        //         params.put("monthDay",year+ month);
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        params.put("unionId", mFamilyId);
        mPresenter.addPost2(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_MANAGER_LIST), params, new ICallback<FamilyManagerBean>() {

            @Override
            public void onSuccess(FamilyManagerBean response) {
                List<ZhuboListBean> list = response.getRows();
                initData(list);
                mBinding.tvAllNum.setText("("+response.getTotal()+")");
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }

    private void initData(List<ZhuboListBean> rows) {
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
            mBinding.emptyView.setVisibility(View.GONE);
        } else {
            mBinding.emptyView.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        getData();
    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page + 1;
        getData();
    }

    public void setManager(String unionId, String toUserId, int position) {
        Map<String, Object> params = new HashMap<>();
        //         params.put("monthDay",year+ month);
        params.put("unionId", unionId);
        params.put("toUserId", toUserId);
        mPresenter.addPost2(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_SET_MANAGER), params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                mAdapter.getData().get(position).setIdentity(2);
                mAdapter.notifyItemChanged(position);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }

    public void cancelManager(String unionId, String toUserId, int position) {
        Map<String, Object> params = new HashMap<>();
        //         params.put("monthDay",year+ month);
        params.put("unionId", unionId);
        params.put("toUserId", toUserId);
        mPresenter.addPost2(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_CANCEL_MANAGER), params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                mAdapter.getData().remove(position);
                mAdapter.notifyItemChanged(position);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }

}