package com.phyl.app.frame.ui.mine.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.phyl.app.R;
import com.benben.frame.base.app.BaseRequestApi;
import com.phyl.app.databinding.FragmentDressEquityCenterBinding;
import com.phyl.app.frame.dialog.DressDetailsDialog;
import com.phyl.app.frame.dialog.SearchFriendDialog;
import com.benben.dialog.TipsDialog;
import com.phyl.app.frame.ui.mine.adapter.DressEquityAdapter;
import com.phyl.app.frame.ui.mine.bean.DressListBean;

import com.benben.widget.EqualSpacingItemDecoration;
import com.benben.room.bean.FriendListBean;

import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.XPopup;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DressEquityFragment extends BaseMVPFragment<FragmentDressEquityCenterBinding> implements DressDetailsDialog.OnGiveFriendClickListener, SearchFriendDialog.OnGiveClickListener {

    private DressEquityAdapter mAdapter;
    private int type;//1.权益中心，2.座驾，3.花环，4.聊天气泡，5.靓号，6.个人主页），不传默认查询全部
    private int pageNum = 1;
    private DressDetailsDialog dressDetailsDialog;

    public static DressEquityFragment newInstance(int type) {
        Bundle args = new Bundle();
        DressEquityFragment fragment = new DressEquityFragment();
        args.putInt("type", type);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_dress_equity_center;
    }

    @Override
    protected void onInitView() {
        mBinding.tvTips.setVisibility(View.VISIBLE);
        Bundle arguments = getArguments();
        if (arguments != null) {
            type = arguments.getInt("type");
        }
        initAdapter();
        queryOutfitCardByType();
    }

    private void initAdapter() {
        EqualSpacingItemDecoration equalSpacingItemDecoration = new EqualSpacingItemDecoration(3, 32, true);
        mBinding.recyclerView.addItemDecoration(equalSpacingItemDecoration);
        mAdapter = new DressEquityAdapter();
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (view.getId() == R.id.iv_dress_tips) {
                DressListBean item = mAdapter.getItem(position);
                String equitDes = "item.getEquitDes()";
                new XPopup.Builder(view.getContext()).asCustom(new TipsDialog(view.getContext(), equitDes,"特权说明")).show();
            }
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
//            DressListBean item = mAdapter.getItem(position);
//            String goodsId = item.getId();
//            getOutfitCardPrice(goodsId, null);
//            dressDetailsDialog = new DressDetailsDialog(mContext, item, false, null);
//                    dressDetailsDialog.setOnGiveFriendClickListener(DressEquityFragment.this);
//                    new XPopup.Builder(mContext).moveUpToKeyboard(false).asCustom(dressDetailsDialog).show();
        });
        mBinding.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                pageNum++;
                queryOutfitCardByType();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                pageNum = 1;
                queryOutfitCardByType();
            }
        });
    }

    @Override
    protected void onEvent() {

    }

    private void queryOutfitCardByType() {
        Map<String, Object> params = new HashMap<>();
        params.put("type", type);
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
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

            }
        });
    }

//    private void getOutfitCardPrice(String goodsId, FriendListBean item) {
//        Map<String, Object> params = new HashMap<>();
//        params.put("goodsId", goodsId);
//        mPresenter.addGet2(BaseRequestApi.URl_USER_KNAPSACK_GET_OUTFIT_CARD_PRICE, params, new ICallback<DressDetailsBean>() {
//            @Override
//            public void onSuccess(DressDetailsBean response) {
//                if (ObjectUtils.isNotEmpty(response)) {
//                    dressDetailsDialog = new DressDetailsDialog(mContext, response, item != null, item);
//                    dressDetailsDialog.setOnGiveFriendClickListener(DressEquityFragment.this);
//                    new XPopup.Builder(mContext).moveUpToKeyboard(false).asCustom(dressDetailsDialog).show();
//                }
//            }
//
//            @Override
//            public void onFail(String errorCode, String errorMsg) {
//
//            }
//        });
//    }

    @Override
    public void onGiveFriendClick(String goodsId) {
        SearchFriendDialog searchFriendDialog = new SearchFriendDialog(mContext, goodsId);
        searchFriendDialog.setOnGiveClickListener(DressEquityFragment.this);
        new XPopup.Builder(mContext).moveUpToKeyboard(false).asCustom(searchFriendDialog).show();
    }

    @Override
    public void onBuyClick(String num, String goodsId, boolean isGive, String othUserIds) {
        if (isGive) {
            giveDress(num, goodsId, othUserIds);
        } else {
            buyDress(num, goodsId);
        }

    }

    @Override
    public void onGiveClick(FriendListBean item, String goodsId) {
//        getOutfitCardPrice(goodsId, item);
        if (item == null){
            return;
        }
        if (dressDetailsDialog != null && dressDetailsDialog.isShow()) {
            dressDetailsDialog.setFriendData(item);
        }
    }

    private void buyDress(String priceId, String goodsId) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", goodsId);
        params.put("priceId", priceId);
        mPresenter.addGet2(BaseRequestApi.URL_GOODS_BUY_GOODS, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                ToastUtils.showShort("购买成功");
                if (dressDetailsDialog != null) {
                    dressDetailsDialog.dismiss();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    private void giveDress(String priceId, String goodsId, String othUserIds) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", goodsId);
        params.put("priceId", priceId);
        params.put("toUserId", othUserIds);
        mPresenter.addGet2(BaseRequestApi.URL_GOODS_BUY_GOODS_GIVE_GIFT, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
                ToastUtils.showShort("赠送成功");
                if (dressDetailsDialog != null) {
                    dressDetailsDialog.dismiss();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
    public void refreshData(int type) {
        if (type == this.type) {
            pageNum = 1;
            queryOutfitCardByType();
        }
    }
}
