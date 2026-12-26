package com.phyl.app.frame.ui.message;

import android.content.Intent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.adapter.ListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.phyl.app.frame.ui.message.adapter.ShareFriendAdapter;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityShareFriendBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.BuildConfig;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.bean.FriendListBean;
import com.benben.room.bean.RoomDetailsBean;
import com.benben.room.widget.room.RoomDataManager;
import com.benben.share.pop.SharePop;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.tencent.qcloud.tuicore.bean.message.ShareLiveBean;
import com.tencent.qcloud.tuikit.tuichat.bean.ChatInfo;
import com.tencent.qcloud.tuikit.tuichat.classicui.page.TUIC2CChatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 分享房间好友
 */
@Route(path = RoutePathCommon.ACTIVITY_SHARE_ACTIVITY)
public class ShareFriendActivity extends BaseMVPActivity<ActivityShareFriendBinding> {
    private int pageNum = 1;
    private ShareFriendAdapter shareFriendAdapter;
    private String message = "";
    private RoomDetailsBean roomDetails;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_share_friend;
    }

    @Override
    protected void onInitView() {
        roomDetails = (RoomDetailsBean) getIntent().getSerializableExtra("roomDetails");
        mBinding.bar.setOnRightClick(() -> {
            String inviteCode = AccountManger.getInstance().getUserInfo().getInviteCode();
            String mobile = AccountManger.getInstance().getUserInfo().getMobile();
            String url = String.format(BuildConfig.HOST + "share/h5/#/pages/register/index?code=%s&invite_code=%s", mobile, inviteCode);
            SharePop sharePop = new SharePop(ShareFriendActivity.this, url);
            sharePop.setShareConfig("分享直播间", "", "", url);
            sharePop.show();
        });
        mBinding.edSearch.setTextChangedListener(message -> {
            if (message == null) {
                message = "";
            }
            ShareFriendActivity.this.message = message;
            getFriendData(false);
        });
        initAdapter();
        getFriendData(true);
    }

    private void initAdapter() {
        mBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        shareFriendAdapter = new ShareFriendAdapter();
        mBinding.recyclerView.setAdapter(shareFriendAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getFriendData(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getFriendData(false);
            }
        });
        shareFriendAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            FriendListBean item = shareFriendAdapter.getItem(position);
            if (view.getId() == R.id.tv_share) {
                ShareLiveBean shareLiveData = getShareLiveData();
                String json = GsonUtils.toJson(shareLiveData);
                Intent intent = new Intent(ActivityUtils.getTopActivity(), TUIC2CChatActivity.class);
                intent.putExtra("chatId", item.getId());
                intent.putExtra("chatName", item.getNickname());
                intent.putExtra("chatType", ChatInfo.TYPE_C2C);
                intent.putExtra("shareType", 1);
                intent.putExtra("shareData", json);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    private void getFriendData(boolean isShowLoading) {
        Map<String, Object> params = new HashMap<>();
        params.put("keyword", message);
        params.put("pageNum", pageNum);
        params.put("pageSize", 20);
        params.put("onlineStatus", 1);
        mPresenter.addPost2(BaseRequestApi.URL_USER_MY_FRIEND_LIST, params, new ICallback<ListBean<FriendListBean>>(isShowLoading) {

            @Override
            public void onSuccess(ListBean<FriendListBean> response) {
                List<FriendListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                    shareFriendAdapter.setNewInstance(rows);
                } else {
                    shareFriendAdapter.addData(rows);
                }
                mBinding.refreshLayout.finishRefresh();
                mBinding.refreshLayout.finishLoadMore();
                if (rows.size() >= 20) {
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

    /**
     * 获取分享直播间数据
     */
    private ShareLiveBean getShareLiveData() {
        String id = RoomDataManager.getInstance().getRoomDetails().getId();
        String title = RoomDataManager.getInstance().getRoomDetails().getTitle();
        String image = RoomDataManager.getInstance().getRoomDetails().getImage();
        ShareLiveBean shareLiveBean = new ShareLiveBean();
        shareLiveBean.setLiveCover(image);
        shareLiveBean.setRoomId(id);
        shareLiveBean.setRoomName(title);
        return shareLiveBean;
    }
}
