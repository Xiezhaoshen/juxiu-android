package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.UserApplyWheatAdapter;
import com.benben.room.bean.UserApplyWheatListBean;
import com.benben.room.databinding.PopWheatApplyListBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 申请上麦列表
 */
public class UserWheatSubmitPop extends BottomPopupView {

    private com.benben.room.databinding.PopWheatApplyListBinding mBinding;
    private int pageNum = 1;
    private UserApplyWheatAdapter userApplyWheatAdapter;

    public UserWheatSubmitPop(@NonNull Context context, OnCancelApplyListener onCancelApplyListener) {
        super(context);
        this.onCancelApplyListener = onCancelApplyListener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_wheat_apply_list;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopWheatApplyListBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.tvCancelInvite.setOnClickListener(v -> {
            if (onCancelApplyListener != null) {
                onCancelApplyListener.onCancelApply();
                dismiss();
            }
        });
        initAdapter();
        getUserWheatList(true);
    }

    private void initAdapter() {
        userApplyWheatAdapter = new UserApplyWheatAdapter();
        mBinding.rvList.setAdapter(userApplyWheatAdapter);
        userApplyWheatAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.riv_header) {
                if (onCancelApplyListener != null) {
                    onCancelApplyListener.onUserCard(userApplyWheatAdapter.getItem(position).getMackId());
                }
            }
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getUserWheatList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getUserWheatList(false);
            }
        });
    }

    public interface OnCancelApplyListener {
        void onCancelApply();

        void onUserCard(String userId);
    }

    private OnCancelApplyListener onCancelApplyListener;

    private void getUserWheatList(boolean isShowLoading) {
        String directId = RoomDataManager.getInstance().getRoomDetails().getId();
        ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", directId)
                .addParam("pageNum", pageNum)
                .setUrl(BaseRequestApi.URL_USER_WHEAT_LIST)
                .build().postAsync(new ICallback<ListBean<UserApplyWheatListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<UserApplyWheatListBean> response) {
                        List<UserApplyWheatListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            userApplyWheatAdapter.setList(rows);
                        } else {
                            userApplyWheatAdapter.addData(rows);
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
