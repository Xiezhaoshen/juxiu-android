package com.example.family_lib.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.utils.AppDialogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyApplyAdapterNew;
import com.example.family_lib.bean.GonghuiShenqingBean;
import com.example.family_lib.databinding.FragmentFamilyApplyJoinBinding;
import com.example.family_lib.databinding.FragmentFamilyRefreshListBinding;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 创建日期   2025/2/19 15:12
 *
 * @author bcai
 * @类说明
 */
public class FamilyApplyExitFragment extends BaseMVPFragment<FragmentFamilyApplyJoinBinding> {

    private String                mFamilyId = "";
    private FamilyApplyAdapterNew mAdapter;
    private int                   page      = 1;
    private String content = "";

    public static FamilyApplyExitFragment getInstance(String type) {
        FamilyApplyExitFragment fragment = new FamilyApplyExitFragment();
        Bundle args = new Bundle();
        args.putString("type", type);

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected void onEvent() {

    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_family_apply_join;
    }

    @Override
    protected void onInitView() {
        mFamilyId = getArguments().getString("type");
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
        mAdapter = new FamilyApplyAdapterNew(mActivity, 1);
        mBinding.rvList.setAdapter(mAdapter);
        getData(1);

        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_submit) {
                setApplyAgree(mFamilyId, mAdapter.getData().get(position).getApplyId(), position);
            } else if (view.getId() == R.id.tv_refuse) {
                AppDialogUtils.showInputTwoDialog("拒绝原因", "请输入拒绝原因","", "取消", "确定", content -> {
                    setApplyRefuse(mFamilyId, mAdapter.getData().get(position).getApplyId(), position);
                });
            }
        });
    }

    public void setApplyAgree(String familyId, String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        params.put("status", 1);  //	状态（1.同意，2.拒绝）
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO_EXIT))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                mAdapter.getData().get(position).setApplyStatus("1");
                mAdapter.notifyItemChanged(position);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                ToastUtils.showShort(errorMsg);
            }
        });
    }

    public void setApplyRefuse(String familyId, String id, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        params.put("status", 2);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INFO_EXIT))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                mAdapter.getData().get(position).setApplyStatus("2");
                mAdapter.notifyItemChanged(position);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                ToastUtils.showShort(errorMsg);
            }
        });
    }

    public void getData(int page) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", 20);
        params.put("unionId", mFamilyId);
        params.put("name",content);

        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILYJOINUSERLIST_EXIT))
                .addParams(params).build()
                .postAsync(new ICallback<ListBean<GonghuiShenqingBean>>() {
                    @Override
                    public void onSuccess(ListBean<GonghuiShenqingBean> response) {
                        initData(response.getRows());
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                    }
                });
    }

    private void initData(List<GonghuiShenqingBean> rows) {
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

    public void refreshData(String content){
        this.content = content;
        page = 1;
        getData(page);
    }
}
