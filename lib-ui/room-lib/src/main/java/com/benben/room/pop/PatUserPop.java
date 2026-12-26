package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.PatUserListAdapter;
import com.benben.bean.PatUserBean;
import com.benben.room.databinding.PopPatUserListBinding;
import com.blankj.utilcode.util.ActivityUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

public class PatUserPop extends CenterPopupView {

    private final String patApplyId;
    private com.benben.room.databinding.PopPatUserListBinding mBinding;
    private int pageNum = 1;
    private PatUserListAdapter patUserListAdapter;

    public PatUserPop(@NonNull Context context, String patApplyId) {
        super(context);
        this.patApplyId = patApplyId;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_pat_user_list;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopPatUserListBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(view -> dismiss());
        initAdapter();
        getPatUserList();
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
            }
        });
        patUserListAdapter = new PatUserListAdapter();
        mBinding.recyclerView.setAdapter(patUserListAdapter);
    }

    private void getPatUserList() {
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("patApplyId", patApplyId)
                .setUrl(BaseRequestApi.URL_PAT_USER_LIST)
                .build()
                .postAsync(new ICallback<ListBean<PatUserBean>>() {
                    @Override
                    public void onSuccess(ListBean<PatUserBean> response) {
                        List<PatUserBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.emptyLayout.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            patUserListAdapter.setList(rows);
                        } else {
                            patUserListAdapter.addData(rows);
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

                    }
                });
    }
}
