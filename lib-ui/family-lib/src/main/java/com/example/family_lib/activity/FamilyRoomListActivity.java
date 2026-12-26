package com.example.family_lib.activity;

import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.SizeUtils;
import com.example.family_lib.FamilyPresenter;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyRoomAdapter;
import com.example.family_lib.bean.FamilyRoomBean;
import com.example.family_lib.databinding.ActivityRoomListBinding;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FamilyRoomListActivity extends BaseMVPActivity<ActivityRoomListBinding> {

    private FamilyRoomAdapter mAdapter;
    private int page = 1;
    private FamilyPresenter mPresenter;
    private String mFamilyId;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_room_list;
    }

    @Override
    protected void onInitView() {
        mFamilyId = getIntent().getStringExtra("mFamilyId");
        setCenterTitle("派对房间");
        initAdapter();
        getFamilyRoomList();

        mPresenter = new FamilyPresenter(mActivity, new FamilyPresenter.PresenterView() {
            @Override
            public void onFail(String errorMsg) {

            }

            @Override
            public void getFamilyRoomListSuccess(List<FamilyRoomBean> data, String total) {
                if (data != null && data.size() > 0) {
                    mAdapter.setNewInstance(data);
                    mBinding.tvRoomTitle.setText(String.format("派对房间（%s）", total));
                } else {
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
        mBinding.recyclerView.addItemDecoration(new EqualSpacingItemDecoration(2, SizeUtils.dp2px(12), false));
        mAdapter = new FamilyRoomAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            FamilyRoomBean records = mAdapter.getItem(position);
            Map<String, String> params = new HashMap<>();
            params.put("directId", records.getId());
            EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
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

    }

    private List<FamilyRoomBean> dataList = new ArrayList<>();

    public void getFamilyRoomList() {
        ProRequest.get(FamilyRoomListActivity.this)
                .addParam("pageNum", page)
                .addParam("pageSize", BaseRequestApi.PAGE_SIZE)
                .addParam("unionId", mFamilyId)
                .setUrl(BaseRequestApi.URL_CHAT_LIST)
                .build()
                .postAsync(new ICallback<ListBean<FamilyRoomBean>>(false) {
                    @Override
                    public void onSuccess(ListBean<FamilyRoomBean> response) {
                        mBinding.refreshLayout.finishRefresh();
                        mBinding.refreshLayout.finishLoadMore();
                        if (page == 1) {
                            dataList.clear();
                        }
                        List<FamilyRoomBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        dataList.addAll(rows);
                        mAdapter.setList(dataList);
                        if (dataList.size() > 0) {
                            mBinding.noData.setVisibility(View.GONE);
                        } else {
                            mBinding.noData.setVisibility(View.VISIBLE);
                        }
                        mBinding.tvNum.setText("(" + response.getTotal() + ")");
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
