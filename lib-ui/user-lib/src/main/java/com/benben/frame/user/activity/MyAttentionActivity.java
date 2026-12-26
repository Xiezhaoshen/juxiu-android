package com.benben.frame.user.activity;

import static com.benben.frame.base.app.BaseRequestApi.URL_MY_ATTENTION;
import static com.benben.frame.base.app.BaseRequestApi.URL_MY_FANS_ATTENTION;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.benben.adapter.ListBean;
import com.benben.frame.base.RoutePathCommon;
import com.benben.frame.base.app.BaseRequestApi;
import com.benben.frame.base.manager.AccountManger;
import com.benben.frame.user.R;
import com.benben.frame.user.adapter.MyAttentionAdapter;
import com.benben.frame.user.bean.MyFansBean;
import com.benben.frame.user.databinding.ActivityMyAttentionBinding;
import com.benben.mvp.BaseMVPActivity;
import com.benben.network.noHttp.core.ICallback;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 我的关注  我的粉丝
 */
@Route(path = RoutePathCommon.ACTIVITY_MY_ATTENTION)
public class MyAttentionActivity extends BaseMVPActivity<ActivityMyAttentionBinding> {

    private MyAttentionAdapter mAdapter;
    private int type;  //	1-我关注的 2-我的粉丝
    private int page = 1;
    private String userId;

    @Override
    protected int onLayoutId() {
        return R.layout.activity_my_attention;
    }

    @Override
    protected void onInitView() {
        type = getIntent().getIntExtra("type", -1);
        userId = getIntent().getStringExtra("userId");
        if (type == 1) {
            if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                mBinding.toolbar.setTitleText("我的关注");
            } else {
                mBinding.toolbar.setTitleText("TA的关注");
            }
        } else if (type == 2) {
            if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                mBinding.toolbar.setTitleText("我的粉丝");
            } else {
                mBinding.toolbar.setTitleText("TA的粉丝");
            }
        } else {
        mBinding.toolbar.setTitleText("谁看过我");
        }
        initAdapter();
        getList();
    }

    private void getList() {
        Map<String, Object> params = new HashMap<>();
        String url = "";
        params.put("pageNum", page);
        params.put("pageSize", BaseRequestApi.PAGE_SIZE);
        if (type == 2) {
            url = URL_MY_FANS_ATTENTION;
        } else {
            url = URL_MY_ATTENTION;
        }
        params.put("toUserId", userId);
        mPresenter.addPost2(url, params, new ICallback<ListBean<MyFansBean>>() {
            @Override
            public void onSuccess(ListBean<MyFansBean> response) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();

                List<MyFansBean> list = response.getRows();
                if (list == null) {
                    list = new ArrayList<>();
                }
                if (page == 1) {
                    mBinding.noData.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
                    mAdapter.setList(list);
                } else {
                    mAdapter.addData(list);
                }
                if (list.size() >= 10) {
                    mBinding.srlRefresh.setEnableLoadMore(true);
                } else {
                    mBinding.srlRefresh.finishLoadMoreWithNoMoreData();
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {
                mBinding.srlRefresh.finishLoadMore();
                mBinding.srlRefresh.finishRefresh();
            }
        });
    }

    private void initAdapter() {
        mBinding.srlRefresh.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                page = page + 1;
                getList();
            }

            @Override
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                page = 1;
                getList();
            }
        });
        mAdapter = new MyAttentionAdapter(AccountManger.getInstance().getUserInfo().getUserId().equals(userId));
        mBinding.rvContent.setLayoutManager(new LinearLayoutManager(this));
        mBinding.rvContent.setAdapter(mAdapter);
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            MyFansBean item = mAdapter.getItem(position);
            int attentionStatus = item.getAttentionStatus();
            if (view.getId() == R.id.riv_header) {
                UserDetailsActivity.start(MyAttentionActivity.this, item.getId(), 0);
            } else if (view.getId() == R.id.tv_attention) {
                if (attentionStatus > 1) {//取消关注
                    cancelAttention(position, item);
                } else {
                    addAttention(position, item);
                }
            }
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            MyFansBean item = mAdapter.getItem(position);
            Bundle bundle1 = new Bundle();
            bundle1.putString("userId", item.getId());
            openActivity(UserDetailsActivity.class, bundle1);
        });
    }

    @Override
    protected void onEvent() {

    }

    /**
     * 关注
     *
     * @param position
     * @param item
     */
    private void addAttention(int position, MyFansBean item) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", item.getId());
        mPresenter.addPost2(BaseRequestApi.URL_ADD_ATTENTION, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object bean) {
                if (item.getAttentionStatus() == 0) {
                    item.setAttentionStatus(2);
                } else if (item.getAttentionStatus() == 1) {
                    item.setAttentionStatus(3);
                }

                mAdapter.getData().set(position, item);
                mAdapter.notifyItemChanged(position);
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }

    /**
     * 取消关注
     *
     * @param position
     * @param item
     */
    private void cancelAttention(int position, MyFansBean item) {
        Map<String, Object> params = new HashMap<>();
        params.put("followUserId", item.getId());
        mPresenter.addPost2(BaseRequestApi.URL_CANCEL_ATTENTION, params, new ICallback<Object>() {
            @Override
            public void onSuccess(Object bean) {
                if (item.getAttentionStatus() == 2) {
                    item.setAttentionStatus(0);
                } else if (item.getAttentionStatus() == 3) {
                    item.setAttentionStatus(1);
                }
                if (type == 1) {
                    if (AccountManger.getInstance().getUserInfo().getUserId().equals(userId)) {
                        mAdapter.getData().remove(position);
                        mAdapter.notifyItemRemoved(position);

                        if (mAdapter.getData().size()==0){
                            mBinding.noData.setVisibility(View.VISIBLE);
                        }else{
                            mBinding.noData.setVisibility(View.GONE);
                        }
                    }else{
                        mAdapter.getData().set(position, item);
                        mAdapter.notifyItemChanged(position);
                    }
                }else{
                    mAdapter.getData().set(position, item);
                    mAdapter.notifyItemChanged(position);
                }
            }

            @Override
            public void onFail(String errorCode, String errorMsg) {

            }
        });
    }
}
