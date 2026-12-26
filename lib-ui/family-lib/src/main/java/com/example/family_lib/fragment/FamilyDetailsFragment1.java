package com.example.family_lib.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.benben.adapter.ListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.mvp.BaseMVPFragment;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.family_lib.FamilyRequestApi;
import com.example.family_lib.R;
import com.example.family_lib.adapter.FamilyDetailsAdapter;
import com.example.family_lib.bean.ZhuboListBean;
import com.example.family_lib.databinding.FragmentFamilyRefreshListBinding;
import com.example.family_lib.pop.FamilySendCoinsPop;
import com.example.family_lib.pop.SetFamilyManagerPop;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FamilyDetailsFragment1 extends BaseMVPFragment<FragmentFamilyRefreshListBinding> {

    private String mFamilyId = "";
    private int stype = 0;
    private int month = 0;
    private int year = 0;
    private int page = 0;
    private FamilyDetailsAdapter mAdapter;

    private String content = "";

    public static FamilyDetailsFragment1 getInstance(String type) {
        FamilyDetailsFragment1 fragment = new FamilyDetailsFragment1();
        Bundle args = new Bundle();
        args.putString("type", type);

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    protected int onLayoutId() {
        return R.layout.fragment_family_refresh_list;
    }

    @Override
    protected void onInitView() {
        mFamilyId = getArguments().getString("type");
        initAdapter();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                page++;
                getData(page);
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page = 1;
                getData(page);
            }
        });

        mBinding.rvList.setLayoutManager(new LinearLayoutManager(mActivity));
        mAdapter = new FamilyDetailsAdapter(AccountManger.getInstance().getUserInfo().getUnionType());
        mBinding.rvList.setAdapter(mAdapter);
        getData(1);

        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            ZhuboListBean bean = mAdapter.getData().get(position);
            if (view.getId() == R.id.iv_more) {
                ImageView ivMore = (ImageView) adapter.getViewByPosition(position, R.id.iv_more);
                SetFamilyManagerPop setFamilyManagerPop = new SetFamilyManagerPop(mContext, bean.getIdentity());
                setFamilyManagerPop.showPopupWindow(ivMore);
                setFamilyManagerPop.onSetFamilyManagerListener(new SetFamilyManagerPop.SetFamilyManagerListener() {
                    @Override
                    public void setManagerType() {
                        if (bean.getIdentity() == 3) {
                            setManager(mFamilyId, bean.getId(), position);
                        } else {
                            cancelManager(mFamilyId, bean.getId(), position);
                        }
                    }

                    @Override
                    public void sendGold() {
                        FamilySendCoinsPop sendCoinsPop = new FamilySendCoinsPop(mActivity);
                        sendCoinsPop.showPopupWindow();
                        sendCoinsPop.setOnListener((input) -> {
                            SendCoins(mAdapter.getData().get(position).getId(), input);
                            sendCoinsPop.dismiss();
                        });
                    }
                });
            }
        });


        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                ZhuboListBean bean = mAdapter.getData().get(position);
                Bundle bundle = new Bundle();
                bundle.putString("userId", bean.getId());
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle);
            }
        });
        initEdit();
    }

    private void initEdit() {
        mBinding.etContent.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                boolean handled = false;
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    //开始搜索
                    handled = true;

                    /*隐藏软键盘*/
                    InputMethodManager inputMethodManager = (InputMethodManager) ActivityUtils.getTopActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
                    if (inputMethodManager.isActive()) {
                        inputMethodManager.hideSoftInputFromWindow(ActivityUtils.getTopActivity().getCurrentFocus().getWindowToken(), 0);
                    }
                    String searchContent = v.getText().toString().trim();
                    setSearch(searchContent);
                }
                return handled;
            }
        });
    }

    private void setSearch(String searchContent) {
        content = searchContent;
        page = 1;
        getData(page);
    }

    @Override
    protected void onEvent() {

    }

    public void selectData(int year, int month) {
        try {
            this.year = year;
            this.month = month;
            getData(1);
        } catch (Exception e) {
        }
    }

    //获取内容
    public void getData(int page) {
        //
        Map<String, Object> params = new HashMap<>();
        //         params.put("monthDay",year+ month);
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        params.put("unionId", mFamilyId);
        params.put("name", content);
        mPresenter.addPost2(FamilyRequestApi.getUrl(FamilyRequestApi.URL_UNION_UNIONANCHORLIST), params, new ICallback<ListBean<ZhuboListBean>>() {

            @Override
            public void onSuccess(ListBean<ZhuboListBean> response) {
                initData(response.getRows());
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }

    private void initData(List<ZhuboListBean> rows) {
        mBinding.srlRefresh.finishRefresh();
        mBinding.srlRefresh.finishLoadMore();
        if (page == 1) {
            mAdapter.setNewInstance(rows);
        } else {
            mAdapter.addData(rows);
        }
        if (rows.size() < BaseRequestApi.PAGE_SIZE) {
            mBinding.srlRefresh.finishLoadMoreWithNoMoreData();
        } else {
            mBinding.srlRefresh.setEnableLoadMore(true);
        }
        if (mAdapter.getData().size() > 0) {
            mBinding.emptyLayout.setVisibility(View.GONE);
        } else {
            mBinding.emptyLayout.setVisibility(View.VISIBLE);
        }
    }

    public void SendCoins(String userId, String num) {
        Map<String, Object> params = new HashMap<>();
        params.put("num", num);
        params.put("toUserId", userId);
        params.put("unionId", mFamilyId);
        mPresenter.addGet2(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_GIVE_COIN), params, new ICallback<String>() {
            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort("已赠送");
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }


    public void setManager(String unionId, String toUserId, int position) {
        Map<String, Object> params = new HashMap<>();
        //         params.put("monthDay",year+ month);
        params.put("unionId", unionId);
        params.put("toUserId", toUserId);
        mPresenter.addPost2(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_SET_MANAGER), params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                mAdapter.getData().get(position).setIdentity(2);
                mAdapter.notifyItemChanged(position);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }

    public void cancelManager(String unionId, String toUserId, int position) {
        Map<String, Object> params = new HashMap<>();
        //         params.put("monthDay",year+ month);
        params.put("unionId", unionId);
        params.put("toUserId", toUserId);
        mPresenter.addPost2(FamilyRequestApi.getUrl(FamilyRequestApi.URL_FAMILY_CANCEL_MANAGER), params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                mAdapter.getData().get(position).setIdentity(3);
                mAdapter.notifyItemChanged(position);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {


            }
        });
    }

}
