package com.example.family_lib.activity;

import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.activity.CreateRoomActivity;
import com.benben.room.bean.RoomDetailsBean;
import com.blankj.utilcode.util.ToastUtils;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyRoomAdapter;
import com.example.family_lib.bean.FamilyRoomBean;
import com.example.family_lib.databinding.ActivityRoomListNoBinding;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*没有工会的人的房间*/
public class FamilyNoRoomListActivity extends BaseMVPActivity<ActivityRoomListNoBinding> {

    private FamilyRoomAdapter mAdapter;
    private int page = 1;
    private FamilyPresenter mPresenter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_room_list_no;
    }

    @Override
    protected void onInitView() {
        setCenterTitle("我的房间");
        initAdapter();
        getFamilyRoomList();

        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {

            }

            @Override
            public void getFamilyRoomListSuccess(List<FamilyRoomBean> data, String total) {
                if (data != null && data.size() > 0) {
                    //   initData(data);
                    mAdapter.setNewInstance(data);
                    mBinding.tvRoomTitle.setText(String.format("派对房间（%s）", total));
                } else {
                    //   initData(new ArrayList<>());
                    mAdapter.setNewInstance(new ArrayList<>());
                    mBinding.tvRoomTitle.setText("派对房间（0）");
                }
            }

            @Override
            public void getRoomSuccess(RoomDetailsBean response) {
                ChatRoomActivity.start(mActivity, response);

                finish();
            }

            @Override
            public void getOpenRoomSuccess(String roomId) {
                mPresenter.getRoom(roomId);
            }

            @Override
            public void getDelRoomSuccess(int position) {
                mAdapter.remove(position);
            }
        });
    }

    private void initAdapter() {
        mAdapter = new FamilyRoomAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            FamilyRoomBean records = mAdapter.getItem(position);

            if (AccountManger.getInstance().getUserInfo() == null) {
                ToastUtils.showShort("未登录，请先登录");
                return;
            }
            Map<String, String> params = new HashMap<>();
            params.put("directId", records.getId());
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
//            if (records.getDirectStatus() == 0) {
//                Map<String, String> params = new HashMap<>();
//                params.put("directId", records.getId());
//                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM,params));
//            } else {
//                AppDialogUtils.showTwoBTDialog("是否开启房间？", () -> {
//                    mPresenter.getOpenRoom(records.getId());
//                });
//            }
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                page++;
                getFamilyRoomList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page = 1;
                getFamilyRoomList();
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.tvOpenRoom.setOnClickListener(view -> {
            openActivity(CreateRoomActivity.class);
        });
    }

    public void getFamilyRoomList() {
        Map<String, Object> params = new HashMap<>();
        params.put("userId", AccountManger.getInstance().getUserId());
        params.put("pageNum", page);
        params.put("pageSize", 10);
        ProRequest.get(mActivity).setUrl(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_LIVE_LIST)).addParams(params).build().postAsync(true, new ICallback<ListBean<FamilyRoomBean>>() {
            @Override
            public void onSuccess(ListBean<FamilyRoomBean> response) {
                int total = response.getTotal();
                mBinding.tvRoomTitle.setText("派对房间（" + total + "）");
                List<FamilyRoomBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (page == 1) {
                    mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                    mAdapter.setNewInstance(rows);
                } else {
                    mAdapter.addData(rows);
                }
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
                if (rows.size() >= 10) {
                    mBinding.refreshLayout.setEnableLoadMore(true);
                } else {
                    mBinding.refreshLayout.finishLoadMoreWithNoMoreData();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
            }
        });
    }
}
