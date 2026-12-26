package com.benben.room.pop;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.SelectPkRoomAdapter;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.databinding.PopSelectPkRoomBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 邀请pk用户弹窗
 */
public class SelectPkRoomPop extends BottomPopupView {

    private PopSelectPkRoomBinding mBinding;
    private String searchData = "";
    private int pageNum = 1;
    private SelectPkRoomAdapter selectPkRoomAdapter;
    private onSelectPkRoomListener listener;
    private final Set<String> excludedDirectIds;
    private final Integer place;
    private final Integer requiredDirectType;

    public SelectPkRoomPop(@NonNull Context context, onSelectPkRoomListener listener) {
        this(context, listener, Collections.emptySet(), null);
    }

    public SelectPkRoomPop(@NonNull Context context, onSelectPkRoomListener listener,
                           Set<String> excludedDirectIds) {
        this(context, listener, excludedDirectIds, null);
    }

    public SelectPkRoomPop(@NonNull Context context, onSelectPkRoomListener listener,
                           Set<String> excludedDirectIds, Integer place) {
        this(context, listener, excludedDirectIds, place, null);
    }

    public SelectPkRoomPop(@NonNull Context context, onSelectPkRoomListener listener,
                           Set<String> excludedDirectIds, Integer place,
                           Integer requiredDirectType) {
        super(context);
        this.listener = listener;
        this.excludedDirectIds = excludedDirectIds == null
                ? new HashSet<>() : new HashSet<>(excludedDirectIds);
        this.place = place;
        this.requiredDirectType = requiredDirectType;
    }

    @Override
    protected int getImplLayoutId() {
        return R.layout.pop_select_pk_room;
    }

    @Override
    protected void onCreate() {
        super.onCreate();
        mBinding = PopSelectPkRoomBinding.bind(getPopupImplView());
        mBinding.ivClose.setOnClickListener(v -> dismiss());
        mBinding.search.setTextChangedListener(message -> {
            if (ObjectUtils.isEmpty(message)) {
                message = "";
            }
            pageNum = 1;
            searchData = message;
            getPkDirectList(false);
        });
        initAdapter();
        getPkDirectList(true);
    }

    private void initAdapter() {
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(getContext()));
        selectPkRoomAdapter = new SelectPkRoomAdapter();
        mBinding.rvContent.setAdapter(selectPkRoomAdapter);
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getPkDirectList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getPkDirectList(false);
            }
        });
        selectPkRoomAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.tv_invite) {
                RoomDetailsBean item = selectPkRoomAdapter.getItem(position);
                inviteRoomPk(item);
            }
        });
    }

    private void getPkDirectList(boolean isShowLoading) {
        ProRequest.RequestBuilder request = ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("searchData", searchData);
        if (requiredDirectType != null) {
            request.addParam("directType", requiredDirectType);
        }
        request.setUrl(BaseRequestApi.URL_PK_DIRECT_LIST)
                .build()
                .getAsync(new ICallback<ListBean<RoomDetailsBean>>(isShowLoading, false) {
                    @Override
                    public void onSuccess(ListBean<RoomDetailsBean> response) {
                        if (response == null) {
                            mBinding.noData.setVisibility(View.VISIBLE);
                            selectPkRoomAdapter.setList(new ArrayList<>());
                            mBinding.srlRefresh.finishRefresh();
                            mBinding.srlRefresh.finishLoadMore();
                            return;
                        }
                        List<RoomDetailsBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        int rawRowCount = rows.size();
                        rows.removeIf(room -> excludedDirectIds.contains(room.getId()));
                        if (requiredDirectType != null) {
                            rows.removeIf(room -> room.getDirectType() != requiredDirectType);
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            selectPkRoomAdapter.setList(rows);
                        } else {
                            selectPkRoomAdapter.addData(rows);
                        }
                        if (rawRowCount >= 10) {
                            mBinding.srlRefresh.setEnableLoadMore(true);
                        } else {
                            mBinding.srlRefresh.finishLoadMoreWithNoMoreData();
                        }
                        mBinding.srlRefresh.finishRefresh();
                        mBinding.srlRefresh.finishLoadMore();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mBinding.srlRefresh.finishRefresh();
                        mBinding.srlRefresh.finishLoadMore();
                        boolean requestError = "1000".equals(errorCode)
                                || "1001".equals(errorCode);
                        ToastUtils.showShort(requestError || ObjectUtils.isEmpty(errorMsg)
                                ? "房间列表加载失败，请稍后重试" : errorMsg);
                    }

                });
    }

    private void inviteRoomPk(RoomDetailsBean roomDetailsBean) {
        ProRequest.RequestBuilder request = ProRequest.get(ActivityUtils.getTopActivity())
                .addParam("directId", RoomDataManager.getInstance().getRoomDetails().getId())
                .addParam("invitedDirectId", roomDetailsBean.getId());
        if (place != null) {
            request.addParam("place", place);
        }
        request.setUrl(BaseRequestApi.URL_PK_INVITE_ROOM)
                .build()
                .getAsync(new ICallback<Object>() {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("已发送邀请,请等待对方同意");
                        if (listener != null) {
                            listener.onSelectPkRoom(roomDetailsBean);
                        }
                        dismiss();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    public interface onSelectPkRoomListener {
        void onSelectPkRoom(RoomDetailsBean roomDetailsBean);
    }
}
