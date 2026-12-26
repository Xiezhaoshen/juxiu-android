package com.phyl.app.frame.ui.mine.activity;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.basecommon.bean.MessageEvent;
import com.benben.bean.ChatRoomListBean;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.frame.ui.home.fragment.adapter.HomeRoomAdapter;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.R;
import com.benben.room.activity.ChatRoomActivity;
import com.benben.room.activity.NewCreateRoomActivity;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.bean.RoomResultDetails;
import com.benben.room.databinding.ActivityMineRoomBinding;
import com.benben.room.pop.CloseLivePop;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.room.widget.room.RoomWindowManager;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 我的房间
 * 创建日期   2025/3/18 14:52
 *
 * @author bcai
 * @类说明
 */
public class MineRoomActivity extends BaseMVPActivity<ActivityMineRoomBinding> implements OnRefreshLoadMoreListener {

    private int pageNum = 1;
    private HomeRoomAdapter mAdapter;

    @Override
    protected void onResume() {
        super.onResume();
        queryRoom(true);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_mine_room;
    }

    @Override
    protected void onInitView() {
        initAdapter();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.addItemDecoration(new EqualSpacingItemDecoration(2, SizeUtils.dp2px(12), false));
        mBinding.rvContent.setLayoutManager(new GridLayoutManager(this, 2));
        mAdapter = new HomeRoomAdapter();
        mBinding.rvContent.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            ChatRoomListBean item = mAdapter.getItem(position);
            int directStatus = item.getDirectStatus();
            if (directStatus == 0) {
                Map<String, String> params = new HashMap<>();
                params.put("directId", item.getId());
                EventBus.getDefault().post(new MessageEvent<>(MessageEvent.GO_ROOM, params));
            } else {
                int directType = item.getDirectType();
                if (directType == 0) {
                    directRecordDetails(item.getId());
                } else {
                    AppDialogUtils.showTwoBTDialog("温馨提示", "是否重新开播？", "取消", "确定", () -> getChatRoomDetails(item.getId()));
                }
            }
        });
    }

    @Override
    protected void onEvent() {
        mBinding.bar.setOnRightClick(() -> {
            if (AccountManger.getInstance().getUserInfo().getAdolescentModel() == 1) {
                ToastUtils.showShort("青少年模式已开启，暂不能使用该功能");
                return;
            }
            RoomDetailsBean roomDetails = RoomDataManager.getInstance().getRoomDetails();
            if (ObjectUtils.isNotEmpty(roomDetails) && ObjectUtils.isNotEmpty(roomDetails.getId())) {
                int userIdentity = roomDetails.getUserIdentity();
                if (userIdentity == 0) {
                    int directType = roomDetails.getDirectType();
                    if (directType == 1) {
                        RoomWindowManager.getInstance(mActivity).hide(true);
                        openActivity(NewCreateRoomActivity.class);
                    } else {
                        AppDialogUtils.showTwoBTDialog("提示", "您已开播，是否结束当前直播间？", "取消", "确定", () -> {
                            RoomWindowManager.getInstance(mActivity).hide(true);
                            openActivity(NewCreateRoomActivity.class);
                        });
                    }
                } else {
                    RoomWindowManager.getInstance(mActivity).hide(true);
                    openActivity(NewCreateRoomActivity.class);
                }
            } else {
                openActivity(NewCreateRoomActivity.class);
            }
        });
    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        pageNum++;
        queryRoom(false);
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        pageNum = 1;
        queryRoom(false);
    }

    private void queryRoom(boolean isShowLoading) {
        ProRequest.get(this)
                .addParam("pageNum", pageNum)
                .addParam("pageSize", 10)
                .setUrl(BaseRequestApi.URL_MY_ROOM_LIST)
                .build()
                .postAsync(new ICallback<ListBean<ChatRoomListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<ChatRoomListBean> response) {
                        List<ChatRoomListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (pageNum == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            mAdapter.setNewInstance(rows);
                        } else {
                            mAdapter.addData(rows);
                        }
                        mBinding.srlRefresh.finishRefresh();
                        mBinding.srlRefresh.finishLoadMore();
                        if (rows.size() >= 10) {
                            mBinding.srlRefresh.setEnableLoadMore(true);
                        } else {
                            mBinding.srlRefresh.finishLoadMoreWithNoMoreData();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {
                        mBinding.srlRefresh.finishRefresh();
                        mBinding.srlRefresh.finishLoadMore();
                    }
                });
    }

    /**
     * 房间结算流水
     *
     * @param directSeedingId
     */
    private void directRecordDetails(String directSeedingId) {
        ProRequest.get(this).setUrl(BaseRequestApi.getUrl(BaseRequestApi.URL_CHAT_ROOM_DETAILS_RECORD))
                .addParam("directSeedingId", directSeedingId)
                .build().postAsync(new ICallback<RoomResultDetails>(true) {
                    @Override
                    public void onSuccess(RoomResultDetails response) {
                        CloseLivePop closeLivePop = new CloseLivePop(ActivityUtils.getTopActivity(), response);
                        closeLivePop.setOutSideDismiss(false);
                        closeLivePop.setRankingGiftListener(closeLivePop::dismiss);
                        closeLivePop.showPopupWindow();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }

                });
    }

    //获取房间详情
    private void getChatRoomDetails(String directSeedingId) {
        ProRequest.get(this)
                .addParam("directId", directSeedingId)
                .setUrl(BaseRequestApi.URL_REOPEN_CHAT)
                .build().postAsync(new ICallback<RoomDetailsBean>() {
                    @Override
                    public void onSuccess(RoomDetailsBean response) {
                        ChatRoomActivity.start(mActivity, response);
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
