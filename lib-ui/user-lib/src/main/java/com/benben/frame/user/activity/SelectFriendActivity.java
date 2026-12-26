package com.benben.frame.user.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.bean.FriendListBean;
import com.benben.bean.GiftListBean;
import com.benben.bean.RelationListBean;
import com.benben.dialog.GiveCpGiftPop;
import com.benben.dialog.GiveFriendPop;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.bean.UserInfo;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.SelectFriendAdapter;
import com.benben.frame.user.databinding.ActivitySelectFriendBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.ProRequest;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.interfaces.SimpleCallback;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 选择好友
 */
public class SelectFriendActivity extends BaseMVPActivity<ActivitySelectFriendBinding> {
    private int page = 1;
    private int type;//1:挚友邀请，2：CP邀请
    private SelectFriendAdapter selectFriendAdapter;
    private GiveFriendPop giveFriendPop;

    public static void start(Context context, int type) {
        Intent starter = new Intent(context, SelectFriendActivity.class);
        starter.putExtra("type", type);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_select_friend;
    }

    @Override
    protected void onInitView() {
        type = getIntent().getIntExtra("type", 1);
        initAdapter();
        getFriendList(true);
    }

    private void initAdapter() {
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                page++;
                getFriendList(false);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page = 1;
                getFriendList(false);
            }
        });
        selectFriendAdapter = new SelectFriendAdapter();
        mBinding.recyclerView.setAdapter(selectFriendAdapter);
        selectFriendAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            FriendListBean item = selectFriendAdapter.getItem(position);
            if (view.getId() == R.id.tv_invite) {
                getGiftList(item);
            } else if (view.getId() == R.id.iv_avatar) {
                String id = item.getId();
                UserDetailsActivity.start(SelectFriendActivity.this, id, 0);
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 好友列表
     *
     * @param isShowLoading
     */
    private void getFriendList(boolean isShowLoading) {
        ProRequest.get(this).addParam("pageNum", page)
                .addParam("pageSize", 10)
                .setUrl(BaseRequestApi.URL_USER_MY_FRIEND_LIST)
                .build()
                .postAsync(new ICallback<ListBean<FriendListBean>>(isShowLoading) {
                    @Override
                    public void onSuccess(ListBean<FriendListBean> response) {
                        List<FriendListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (page == 1) {
                            mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                            selectFriendAdapter.setList(rows);
                        } else {
                            selectFriendAdapter.addData(rows);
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
     * 礼物列表
     */
    private void getGiftList(FriendListBean item) {
        ProRequest.get(this)
                .addParam("pageNum", 1)
                .addParam("pageSize", 99)
                .addParam("giftType", 4)
                .setUrl(BaseRequestApi.URL_ROOM_GIFT_LIST)
                .build()
                .getAsync(new ICallback<ListBean<GiftListBean>>() {
                    @Override
                    public void onSuccess(ListBean<GiftListBean> response) {
                        List<GiftListBean> rows = response.getRows();
                        if (rows == null) {
                            rows = new ArrayList<>();
                        }
                        if (type == 1) {
                            getRelationList(rows, item);
                        } else {
                            UserInfo userInfo = AccountManger.getInstance().getUserInfo();
                            GiveCpGiftPop giveCpGiftPop = new GiveCpGiftPop(userInfo.getAvatar(), userInfo.getNickname(), SelectFriendActivity.this, rows, item,
                                    giftListBean -> bestApply(null, giftListBean, 1, item.getId()));
                            new XPopup.Builder(SelectFriendActivity.this).enableDrag(false).asCustom(giveCpGiftPop).show();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 关系列表
     *
     * @param rows
     */
    private void getRelationList(List<GiftListBean> rows, FriendListBean item) {
        ProRequest.get(this)
                .addParam("type", 1)
                .setUrl(BaseRequestApi.URL_RELATION_LIST)
                .build()
                .getAsync(new ICallback<List<RelationListBean>>() {
                    @Override
                    public void onSuccess(List<RelationListBean> response) {
                        if (ObjectUtils.isNotEmpty(response)) {
                            response.get(0).setSelect(true);
                        }
                        giveFriendPop = new GiveFriendPop(SelectFriendActivity.this, rows, response, item, (relationListBean, giftListBean) -> bestApply(relationListBean, giftListBean, 2, item.getId()));
                        new XPopup.Builder(SelectFriendActivity.this).enableDrag(false).setPopupCallback(new SimpleCallback() {
                            @Override
                            public void onDismiss(BasePopupView popupView) {
                                giveFriendPop = null;
                                super.onDismiss(popupView);
                            }
                        }).asCustom(giveFriendPop).show();
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }

    /**
     * 申请关系
     *
     * @param relationListBean
     * @param giftListBean
     */
    private void bestApply(RelationListBean relationListBean, GiftListBean giftListBean, int type, String toUserId) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", giftListBean.getId());
        if (type == 2) {
            params.put("relationId", relationListBean.getId());
        }
        params.put("toUserId", toUserId);
        params.put("type", type);

        ProRequest.get(this)
                .addParams(params)
                .setUrl(BaseRequestApi.URL_BEST_FRIEND_APPLY)
                .build()
                .getAsync(new ICallback<Object>(true, true) {
                    @Override
                    public void onSuccess(Object response) {
                        ToastUtils.showShort("已发送申请");
                        if (giveFriendPop != null) {
                            giveFriendPop.dismiss();
                        }
                    }

                    @Override
                    public void onFail(String errorCode, String errorMsg) {

                    }
                });
    }
}
