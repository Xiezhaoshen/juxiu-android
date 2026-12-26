package com.benben.room.activity;

import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.adapter.RoomFlowItemAdapter;
import com.benben.room.bean.RoomFlowItemBean;
import com.benben.room.databinding.ActivityRoomFlowBinding;
import com.benben.room.widget.room.RoomDataManager;
import com.blankj.utilcode.util.SizeUtils;

/**
 * 房间流水
 */
public class RoomFlowActivity extends BaseMVPActivity<ActivityRoomFlowBinding> {

    private RoomFlowItemAdapter roomFlowItemAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_room_flow;
    }

    @Override
    protected void onInitView() {
        initAdapter();
    }

    private void initAdapter() {
        mBinding.recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                final int itemCount = state.getItemCount();
                if (childAdapterPosition < 2) {
                    outRect.top = SizeUtils.dp2px(14);
                }
                int lastRowStartIndex = itemCount - (itemCount % 2 == 0 ? 2 : itemCount % 2);
                if (childAdapterPosition >= lastRowStartIndex) {
                    outRect.bottom = SizeUtils.dp2px(14);
                }
            }
        });
        roomFlowItemAdapter = new RoomFlowItemAdapter();
        mBinding.recyclerView.setAdapter(roomFlowItemAdapter);
        roomFlowItemAdapter.setOnItemClickListener((adapter, view, position) -> {
            RoomFlowItemBean item = roomFlowItemAdapter.getItem(position);
            String id = item.getId();
            RoomFlowDetailsActivity.start(view.getContext(), id);
        });
        getRoomFlowData();
    }

    @Override
    protected void onEvent() {

    }

    private void getRoomFlowData() {
        ProRequest.get(RoomFlowActivity.this)
                .addParam("directSeedingId", RoomDataManager.getInstance().getRoomDetails().getId())
                .setUrl(BaseRequestApi.URL_ROOM_WATER_OVERVIEW)
                .build()
                .postAsync(new ICallback<RoomFlowItemBean.RoomFlowData>() {
                    @Override
                    public void onSuccess(RoomFlowItemBean.RoomFlowData response) {
                        mBinding.tvYesterdayFlow.setText(response.getYesterDiamondNum());
                        mBinding.tvTodayFlow.setText(response.getDayDiamondNum());
                        mBinding.tvLastWeekFlow.setText(response.getLastWeekDiamondNum());
                        mBinding.tvWeekFlow.setText(response.getWeekDiamondNum());
                        mBinding.tvLastMonthFlow.setText(response.getLastMonthDiamondNum());
                        mBinding.tvMothFlow.setText(response.getMonthDiamondNum());

                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }
}
