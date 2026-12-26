package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.ApplyWheatAdapter;
import com.benben.room.bean.UserApplyWheatListBean;
import com.benben.room.databinding.PopWheatApplyListAdminBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 申请上麦列表
 */
public class ApplyWheatPop extends BottomPopupView {

    private int pageNum = 1;
    private ApplyWheatAdapter applyWheatAdapter;
    private PopWheatApplyListAdminBinding mBinding;

    public ApplyWheatPop(@NonNull Context context, OnCancelApplyListener onCancelApplyListener) {
        super(context);
        this.onCancelApplyListener = onCancelApplyListener;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_wheat_apply_list_admin;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopWheatApplyListAdminBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        initAdapter();
        getUserWheatList(true);
    }

    private void initAdapter() {
        applyWheatAdapter = new ApplyWheatAdapter();
        mBinding.rvList.setAdapter(applyWheatAdapter);
        applyWheatAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            UserApplyWheatListBean item = applyWheatAdapter.getItem(position);
            String mackId = item.getMackId();
            if (view.getId() == R.id.riv_header) {
                if (onCancelApplyListener != null) {
                    onCancelApplyListener.onUserCard(item.getMackId());
                }
            } else if (view.getId() == R.id.tv_remove) {
                userSeatAudit(mackId, 3);
            } else if (view.getId() == R.id.tv_apply) {
                userSeatAudit(mackId, 1);
            } else if (view.getId() == R.id.tv_refuse) {
                userSeatAudit(mackId, 2);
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
                            applyWheatAdapter.setList(rows);
                        } else {
                            applyWheatAdapter.addData(rows);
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

    /**
     * 审核上麦
     *
     * @param auditStatus 1 通过 2 拒绝
     * @param mackId
     */
    private void userSeatAudit(String mackId, int auditStatus) {
        ProRequest.get(ActivityUtils.getTopActivity()).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_ROOM_APPLY_SEAT_AUDIT_USER))
                .addParam("auditStatus", auditStatus)
                .addParam("mackId", mackId)
                .build().postAsync(new ICallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        String msg;
                        if (auditStatus == 1) {
                            msg = "已通过申请";
                        } else if (auditStatus == 2) {
                            msg = "已拒绝申请";
                        } else {
                            msg = "已移除申请";
                        }
                        applyWheatAdapter.remove(mackId);
                        ToastUtils.showShort(msg);
                        mBinding.noData.setVisibility(applyWheatAdapter.getData().isEmpty() ? View.VISIBLE : View.GONE);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
