package com.benben.dome.settings;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.dome.settings.adapter.BlackListAdapter;
import com.benben.dome.settings.bean.BlackListBean;
import com.benben.dome.settings.databinding.ActivityBlackListBinding;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.pop.RelieveBlackPop;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 黑名单
 */
@Route(path = RoutePathCommon.ACTIVITY_BLACK)
public class BlackListActivity extends BaseMVPActivity<ActivityBlackListBinding> implements OnRefreshLoadMoreListener {

    private String content = "";
    private int page = 1;

    private List<BlackListBean.Records> dataList = new ArrayList<>();
    private BlackListAdapter mAdapter;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_black_list;
    }

    @Override
    protected void onInitView() {
        initAdapter();
        getList();
        initEidt();
    }

    private void initEidt() {
        mBinding.editText.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                boolean handled = false;
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    //开始搜索
                    handled = true;

                    /*隐藏软键盘*/
                    InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    if (inputMethodManager.isActive()) {
                        inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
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
        dataList.clear();
        getList();
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(this);
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new BlackListAdapter();
        mBinding.rvContent.setAdapter(mAdapter);

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                BlackListBean.Records records = mAdapter.getData().get(position);
                if (view.getId() == R.id.tv_delete) {
                    showRelievePop(records.getUserId(), position);
                }
            }
        });

        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                BlackListBean.Records records = mAdapter.getData().get(position);
                Bundle bundle1 = new Bundle();
                bundle1.putString("userId", records.getUserId());
                routeActivity(RoutePathCommon.ACTIVITY_USER_DETAILS, bundle1);
            }
        });
    }


    private void getList() {
        Map<String, Object> params = new HashMap<>();
        params.put("nickname", content);
        params.put("pageNo", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        mPresenter.addGet2(BaseRequestApi.URL_BLACKLIST, params, new ICallback<BlackListBean>() {

            @Override
            public void onSuccess(BlackListBean response) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();
                if (page == 1) {
                    dataList.clear();
                }
                List<BlackListBean.Records> list = response.getRows();
                if (list != null) {
                    dataList.addAll(list);
                }

                mAdapter.setList(dataList);
                if (!dataList.isEmpty()) {
                    mBinding.noData.setVisibility(View.GONE);
                } else {
                    mBinding.noData.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }


    private void showRelievePop(String userId, int position) {
        RelieveBlackPop relieveBlackPop = new RelieveBlackPop(BlackListActivity.this, 1);
        relieveBlackPop.showPopupWindow();
        relieveBlackPop.setRelieveBlackListener(new RelieveBlackPop.RelieveBlackListener() {
            @Override
            public void onConfirm() {
                relieveBlack(userId, position);
            }
        });
    }

    private void relieveBlack(String userId, int position) {

        Map<String, Object> params = new HashMap<>();
        params.put("shieldingUserId", userId);
        mPresenter.addPost2(BaseRequestApi.URL_REMOVE_BLACKLIST, params, new ICallback<String>() {

            @Override
            public void onSuccess(String response) {
                ToastUtils.showShort("解除拉黑成功");
                dataList.remove(position);
                mAdapter.getData().remove(position);
                mAdapter.notifyItemRemoved(position);

                if (dataList.size() > 0) {
                    mBinding.noData.setVisibility(View.GONE);
                } else {
                    mBinding.noData.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });

    }

    @Override
    protected void onEvent() {

    }

    @Override
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        page = page + 1;
        getList();
    }

    @Override
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        page = 1;
        dataList.clear();
        getList();
    }
}