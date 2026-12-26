package com.example.family_lib.activity;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyInviteMemberAdapter;
import com.example.family_lib.bean.FamilyInviteMemberBean;
import com.example.family_lib.databinding.ActivityFamilyInviteMemberBinding;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FamilyInviteMemberActivity extends BaseMVPActivity<ActivityFamilyInviteMemberBinding> implements OnRefreshLoadMoreListener {

    private int page = 1;
    private FamilyInviteMemberAdapter mAdapter;
    private String mFamilyId;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_family_invite_member;
    }

    @Override
    protected void onInitView() {
        mFamilyId = getIntent().getStringExtra("mFamilyId");
        initAdapter();
        getList();
    }

    private void getList() {

        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        mPresenter.addPost2(BaseRequestApi.URL_MY_FRIEND, params, new ICallback<ListBean<FamilyInviteMemberBean>>() {
            @Override
            public void onSuccess(ListBean<FamilyInviteMemberBean> response) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();

                List<FamilyInviteMemberBean> list = response.getRows();
                if (list == null) {
                    list = new ArrayList<>();
                }
                if (page == 1) {
                    mBinding.noData.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
                    mAdapter.setList(list);
                } else {
                    mAdapter.addData(list);
                }
                if (list.size() >= 10) {
                    mBinding.srlRefresh.setEnableLoadMore(true);
                } else {
                    mBinding.srlRefresh.finishLoadMoreWithNoMoreData();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();
            }
        });

    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new FamilyInviteMemberAdapter();
        mBinding.rvContent.setAdapter(mAdapter);
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (view.getId() == R.id.tv_invite){
                    setApplyFamily(mFamilyId, mAdapter.getItem(position).getId(), position);
                }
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
        page  = 1;
        getList();
    }

    public void setApplyFamily(String familyId, String userId, int position) {
        Map<String, Object> params = new HashMap<>();
        params.put("unionId", familyId);
        params.put("toUserId", userId);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_INVITE_MEMBER))
                .addParams(params)
                .build().postAsync(true, new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        ToastUtils.showShort("邀请成功");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        ToastUtils.showShort(errorMsg);
                    }
                });
    }

}