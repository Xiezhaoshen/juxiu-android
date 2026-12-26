package com.phyl.app.frame.ui.mine.fragment;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;

import com.benben.adapter.ListBean;
import com.benben.dialog.CommonDialog;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.benben.room.bean.FriendListBean;
import com.benben.utils.AppDialogUtils;
import com.benben.widget.EqualSpacingItemDecoration;
import com.lxj.xpopup.XPopup;
import com.phyl.app.R;
import com.phyl.app.databinding.FragmentDressEquityCenterBinding;
import com.phyl.app.frame.dialog.DressDetailsDialog;
import com.phyl.app.frame.dialog.SearchFriendDialog;
import com.phyl.app.frame.ui.mine.adapter.DressAdapter;
import com.phyl.app.frame.ui.mine.bean.DressListBean;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DressFragment extends BaseMVPFragment<FragmentDressEquityCenterBinding> implements DressDetailsDialog.OnGiveFriendClickListener, SearchFriendDialog.OnGiveClickListener {

    private DressAdapter mAdapter;
    private int type;  //类型（1.礼物，2.座驾，3.个性装扮，4.靓号，5.铭牌，6.个人主页）
    private int dressType;  //个性装扮类型（0.无，1.头像框，2.聊天气泡，3.发言光圈）
    private int pageNum = 1;
    private DressDetailsDialog dressDetailsDialog;

    public static DressFragment newInstance(boolean isMine, int type) {
        Bundle args = new Bundle();
        DressFragment fragment = new DressFragment();
        args.putBoolean("isMine", isMine);
        args.putInt("type", type);
        fragment.setArguments(args);
        return fragment;
    }

    public static DressFragment newInstance(boolean isMine, int type, int dressType) {
        Bundle args = new Bundle();
        DressFragment fragment = new DressFragment();
        args.putBoolean("isMine", isMine);
        args.putInt("type", type);
        args.putInt("dressType", dressType);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_dress_equity_center;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        queryOutfitCardByType();
    }

    private void initAdapter() {
        Bundle arguments = getArguments();
        boolean isMine = false;
        if (arguments != null) {
            isMine = arguments.getBoolean("isMine");
            type = arguments.getInt("type");
            dressType = arguments.getInt("dressType", -1);
        }
        EqualSpacingItemDecoration equalSpacingItemDecoration = new EqualSpacingItemDecoration(3, 32, true);
        mBinding.recyclerView.addItemDecoration(equalSpacingItemDecoration);
        mAdapter = new DressAdapter(isMine, type == -1);
        mBinding.recyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
//            DressListBean item = mAdapter.getItem(position);
//            String goodsId = item.getId();
//            getOutfitCardPrice(goodsId, null);

//            dressDetailsDialog = new DressDetailsDialog(mContext, item, false, null);
//            dressDetailsDialog.setOnGiveFriendClickListener(DressFragment.this);
//            new XPopup.Builder(mContext).moveUpToKeyboard(false).asCustom(dressDetailsDialog).show();
        });
    }

    @Override
    protected void onEvent() {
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

    private void queryOutfitCardByType() {
        Map<String, Object> params = new HashMap<>();
        if (type != -1) {
            params.put("type", type);
        }
        params.put("pageNum", pageNum);
        params.put("pageSize", 10);
        if (dressType != -1) {
            params.put("dressType", dressType);
        }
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
//                    dressDetailsDialog.setOnGiveFriendClickListener(DressFragment.this);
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
        searchFriendDialog.setOnGiveClickListener(DressFragment.this);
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
        if (item == null) {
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
//                ToastUtils.showShort("购买成功,请在我的装扮中查看");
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

    private void giveDress(String priceId, String goodsId, String othUserIds) {
        Map<String, Object> params = new HashMap<>();
        params.put("goodsId", goodsId);
        params.put("priceId", priceId);
        params.put("toUserId", othUserIds);
        mPresenter.addGet2(BaseRequestApi.URL_GOODS_BUY_GOODS_GIVE_GIFT, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object response) {
//                ToastUtils.showShort("赠送成功");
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

    public void refreshData(int type) {
        if (type == this.type) {
            pageNum = 1;
            queryOutfitCardByType();
        }
    }
}
