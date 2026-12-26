package com.phyl.app.frame.ui.mine.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.frame.dialog.DressDetailsDialog;
import com.phyl.app.frame.dialog.SearchFriendDialog;
import com.phyl.app.frame.ui.mine.adapter.DressAdapter;
import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.phyl.app.R;
import com.phyl.app.databinding.ActivityDressListNewBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.bean.FriendListBean;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.lxj.xpopup.XPopup;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DressListActivity extends BaseMVPActivity<ActivityDressListNewBinding> implements DressDetailsDialog.OnGiveFriendClickListener, SearchFriendDialog.OnGiveClickListener {

    private DressAdapter mAdapter;
    private int pageNum = 1;
    private String type;
    private String dressType;
    private DressDetailsDialog dressDetailsDialog;

    public static void start(Context context, String type, String dressType, String typeName) {
        Intent starter = new Intent(context, DressListActivity.class);
        starter.putExtra("type", type);
        starter.putExtra("typeName", typeName);
        starter.putExtra("dressType", dressType);
        context.startActivity(starter);
    }

    @Override
    protected int onLayoutId() {
        return R.layout.activity_dress_list_new;
    }

    @Override
    protected void onInitView() {
        type = getIntent().getStringExtra("type");
        dressType = getIntent().getStringExtra("dressType");
        String typeName = getIntent().getStringExtra("typeName");
        mBinding.bar.setTitleText(typeName);
        initAdapter();
        getGoodsList();
    }

    private void initAdapter() {
        EqualSpacingItemDecoration equalSpacingItemDecoration = new EqualSpacingItemDecoration(3, 24, true);
        mBinding.recyclerView.addItemDecoration(equalSpacingItemDecoration);
        mAdapter = new DressAdapter(false);
        mBinding.recyclerView.setAdapter(mAdapter);
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                getGoodsList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                getGoodsList();
            }
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
//            DressListBean item = mAdapter.getItem(position);
//            dressDetailsDialog = new DressDetailsDialog(view.getContext(), item, false, null);
//            dressDetailsDialog.setOnGiveFriendClickListener(DressListActivity.this);
//            new XPopup.Builder(view.getContext()).moveUpToKeyboard(false).asCustom(dressDetailsDialog).show();
        });
    }

    @Override
    protected void onEvent() {

    }

    private void getGoodsList() {
        Map<String, Object> params = new HashMap<>();
        params.put("type", type);
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        params.put("dressType", dressType);
        mPresenter.addGet2(BaseRequestApi.URL_USER_KNAPSACK_QUERY_OUTFIT_CARD_BY_TYPE, params, new ICallback<ListBean<DressListBean>>() {
            @Override
            public void onSuccess(ListBean<DressListBean> response) {
                List<DressListBean> rows = response.getRows();
                if (rows == null) {
                    rows = new ArrayList<>();
                }
                if (pageNum == 1) {
                    mAdapter.setList(rows);
                    mBinding.noData.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
                } else {
                    mAdapter.addData(rows);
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

    @Override
    public void onGiveFriendClick(String goodsId) {
        SearchFriendDialog searchFriendDialog = new SearchFriendDialog(this, goodsId);
        searchFriendDialog.setOnGiveClickListener(this);
        new XPopup.Builder(this).moveUpToKeyboard(false).asCustom(searchFriendDialog).show();
    }

    @Override
    public void onBuyClick(String num, String goodsId, boolean isGive, String othUserIds) {
        if (isGive) {
            giveDress(num, goodsId, othUserIds);
        } else {
            buyDress(num, goodsId);
        }
    }

    private void giveDress(String priceId, String goodsId, String othUserIds) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", goodsId);
        params.put("priceId", priceId);
        params.put("toUserId", othUserIds);
        mPresenter.addGet2(BaseRequestApi.URL_GOODS_BUY_GOODS_GIVE_GIFT, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                if (dressDetailsDialog != null) {
                    dressDetailsDialog.dismiss();
                }

                AppDialogUtils.showOneBTDialog("提示", "赠送成功~", "确认", false, new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {

                    }
                });
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void buyDress(String priceId, String goodsId) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", goodsId);
        params.put("priceId", priceId);
        mPresenter.addGet2(BaseRequestApi.URL_GOODS_BUY_GOODS, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                if (dressDetailsDialog != null) {
                    dressDetailsDialog.dismiss();
                }
                AppDialogUtils.showOneBTDialog("提示", "成功兑换装扮", "确认", false, new CommonDialog.OnClickListener() {
                    @Override
                    public void leftOnClick() {

                    }

                    @Override
                    public void rightOnClick() {

                    }
                });

            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    @Override
    public void onGiveClick(FriendListBean item, String goodeId) {
        if (item == null) {
            return;
        }
        if (dressDetailsDialog != null && dressDetailsDialog.isShow()) {
            dressDetailsDialog.setFriendData(item);
        }
    }
}
